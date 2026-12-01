
import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.List;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import java.util.Locale;

public class MusicRecommendationEngine {

    public static void main(String[] args) {

        // User's vibe description passed from command line
        String description = args.length > 0
                ? args[0]
                : "I want happy upbeat rock music";

        // Optional dataset path (defaults to music_dataset.csv)
        String datasetPath = args.length > 1
                ? args[1]
                : "music_dataset.csv";

        recommendHybrid(description, datasetPath);
    }

    // Load songs from CSV
    public static List<Song> loadSongs(String filename) {

        List<Song> songs = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(
                new FileReader(filename))) {

            reader.readLine(); // Skip CSV header

            String line;

            while ((line = reader.readLine()) != null) {

                String[] data = line.split(
                    ",(?=(?:[^\"]*\"[^\"]*\")*[^\"]*$)"
                );

                if (data.length < 6) {
                    continue;
                }

                String mbid = data[0].replace("\"", "").trim();
                String title = data[1].replace("\"", "").trim();
                String artist = data[2].replace("\"", "").trim();
                long length = Long.parseLong(data[3].replace("\"", "").trim());
                String releaseDate = data[4].replace("\"", "").trim();
                String category = data[5].replace("\"", "").trim();

                Song song = new Song(
                    mbid, title, artist, length, releaseDate, category
                );

                songs.add(song);
            }

        } catch (Exception e) {
            // Send errors to stderr so they don't corrupt JSON output
            System.err.println("Error loading songs: " + e.getMessage());
        }

        return songs;
    }

    // Hybrid recommendation method with JSON output
    public static void recommendHybrid(
            String description, String datasetPath) {

        List<Song> songs = loadSongs(datasetPath);

        if (songs.isEmpty()) {
            System.out.println("[]");
            return;
        }

        Map<String, Integer> moods =
                MoodScorer.analyzeMood(description);

        Map<Song, Double> bm25Scores =
                BM25Scorer.rank(description, songs);

        // Find maximum BM25 score for normalization
        double maxBM25 = 0.0;

        for (double score : bm25Scores.values()) {
            maxBM25 = Math.max(maxBM25, score);
        }

        Map<Song, Double> finalScores = new HashMap<>();

        for (Song song : songs) {

            double bm25 = bm25Scores.getOrDefault(song, 0.0);

            // Normalize BM25 to 0-1
            double normalizedBM25 = maxBM25 > 0
                    ? bm25 / maxBM25
                    : 0.0;

            // Mood/genre score
            double moodScore =
                    MoodScorer.scoreSong(song, moods, description);

            // Normalize mood score approximately to 0-1
            double normalizedMood = Math.min(moodScore / 10.0, 1.0);

            // 65% BM25 + 35% mood/genre
            double combined =
                    (0.65 * normalizedBM25)
                    + (0.35 * normalizedMood);

            finalScores.put(song, combined);
        }

        // Sort by hybrid score, highest first.
        // Break ties by genre and title so ties don't always
        // preserve the original dataset order (which may be rock-heavy).
        songs.sort(
            Comparator
                .comparingDouble(
                    (Song song) -> finalScores.get(song)
                )
                .reversed()
                .thenComparing(
                    song -> song.getCategory().toLowerCase()
                )
                .thenComparing(
                    song -> song.getTitle().toLowerCase()
                )
        );

        // Output JSON array containing top 5 recommendations
        int limit = Math.min(10, songs.size());

        System.out.println("[");

        for (int i = 0; i < limit; i++) {

            Song song = songs.get(i);

            double bm25 = bm25Scores.getOrDefault(song, 0.0);
            double finalScore = finalScores.get(song);
            int moodScore = MoodScorer.scoreSong(song, moods, description);

            System.out.print("  {");
            System.out.print("\"title\":\"" + jsonEscape(song.getTitle()) + "\",");
            System.out.print("\"artist\":\"" + jsonEscape(song.getArtist()) + "\",");
            System.out.print("\"genre\":\"" + jsonEscape(song.getCategory()) + "\",");
            System.out.print("\"mbid\":\"" + jsonEscape(song.getMbid()) + "\",");
            System.out.print("\"bm25\":" + jsonNumber(bm25) + ",");
            System.out.print("\"moodScore\":" + moodScore + ",");
            System.out.print("\"score\":" + jsonNumber(finalScore));
            System.out.print("}");

            if (i < limit - 1) {
                System.out.print(",");
            }

            System.out.println();
        }

        System.out.println("]");
    }

    // Escape characters so song text is valid JSON
    private static String jsonEscape(String value) {

        if (value == null) {
            return "";
        }

        return value
                .replace("\\", "\\\\")
                .replace("\"", "\\\"")
                .replace("\n", "\\n")
                .replace("\r", "\\r")
                .replace("\t", "\\t");
    }

    // Ensure JSON numbers use decimal points, not locale commas
    private static String jsonNumber(double value) {
        return String.format(Locale.US, "%.6f", value);
    }
}
