import java.util.*;
import java.util.regex.Pattern;

public class BM25Scorer {

    private static final double K1 = 1.5;
    private static final double B = 0.75;

    private static final Set<String> STOP_WORDS = new HashSet<>(
        Arrays.asList(
            "i", "want", "a", "an", "the", "to",
            "for", "and", "or", "of", "in", "on",
            "with", "me", "my", "some", "music",
            "please", "would", "like", "similar",
            "find", "give", "show", "looking", "make"
        )
    );

    private static List<String> tokenize(String text) {
        String cleaned = text.toLowerCase()
                .replaceAll("[^a-z0-9]+", " ")
                .trim();

        if (cleaned.isEmpty()) {
            return new ArrayList<>();
        }

        List<String> words = Arrays.asList(
                cleaned.split("\\s+"));

        List<String> filtered = new ArrayList<>();

        for (String word : words) {
            if (!STOP_WORDS.contains(word)) {
                filtered.add(word);
            }
        }

        return filtered;
    }

    public static String createDocument(Song song) {
        return song.getTitle() + " "
                + song.getArtist() + " "
                + song.getCategory();
    }

    // BM25 ranking for a complete song collection
    public static Map<Song, Double> rank(
            String query, List<Song> songs) {

        Map<Song, Double> scores = new HashMap<>();

        if (songs.isEmpty()) {
            return scores;
        }

        List<String> queryTerms = tokenize(query);

        // Tokenize every song document once
        List<List<String>> documents = new ArrayList<>();

        // Document frequency for each unique word
        Map<String, Integer> documentFrequency =
                new HashMap<>();

        int totalLength = 0;

        for (Song song : songs) {
            List<String> terms = tokenize(createDocument(song));

            documents.add(terms);
            totalLength += terms.size();

            Set<String> uniqueTerms = new HashSet<>(terms);

            for (String term : uniqueTerms) {
                documentFrequency.put(
                        term,
                        documentFrequency.getOrDefault(term, 0) + 1
                );
            }
        }

        double averageLength =
                (double) totalLength / documents.size();

        if (averageLength == 0) {
            for (Song song : songs) {
                scores.put(song, 0.0);
            }
            return scores;
        }

        int totalDocuments = documents.size();

        // Score each song
        for (int i = 0; i < songs.size(); i++) {
            List<String> documentTerms = documents.get(i);

            Map<String, Integer> termFrequency =
                    new HashMap<>();

            for (String term : documentTerms) {
                termFrequency.put(
                        term,
                        termFrequency.getOrDefault(term, 0) + 1
                );
            }

            int documentLength = documentTerms.size();
            double score = 0.0;

            for (String term : queryTerms) {
                int tf = termFrequency.getOrDefault(term, 0);

                if (tf == 0) {
                    continue;
                }

                int df = documentFrequency.getOrDefault(term, 0);

                double idf = Math.log(
                    1.0 + (totalDocuments - df + 0.5)
                    / (df + 0.5)
                );

                double numerator = tf * (K1 + 1);

                double denominator = tf + K1 * (
                    1 - B + B * documentLength / averageLength
                );

                score += idf * numerator / denominator;
            }

            scores.put(songs.get(i), score);
        }

        return scores;
    }
}