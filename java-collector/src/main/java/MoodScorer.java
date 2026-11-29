import java.util.HashMap;
import java.util.Map;
import java.util.Arrays;
import java.util.List;
import java.util.ArrayList;
import java.util.regex.Pattern;

public class MoodScorer {

    private static final Map<String, List<String>> MOOD_KEYWORDS =
            new HashMap<>();

    private static final Map<String, List<String>> MOOD_GENRES =
            new HashMap<>();

    // Genre names and common ways users describe them
    private static final Map<String, List<String>> GENRE_ALIASES =
            new HashMap<>();

    static {

        // =========================
        // MOOD KEYWORDS
        // =========================

        MOOD_KEYWORDS.put("happy", Arrays.asList(
                "happy", "cheerful", "joyful", "positive",
                "uplifting", "feel good", "feel-good",
                "fun", "smiling", "bright", "optimistic",
                "good mood", "happiness", "sunny",
                "celebration", "cheery", "joy"
        ));

        MOOD_KEYWORDS.put("sad", Arrays.asList(
                "sad", "lonely", "heartbroken", "melancholy",
                "depressed", "grief", "crying", "tears",
                "emotional", "down", "blue", "devastated",
                "breakup", "break up", "heartbreak",
                "loss", "miserable", "somber"
        ));

        MOOD_KEYWORDS.put("relaxed", Arrays.asList(
                "calm", "peaceful", "mellow", "relaxing",
                "chill", "tranquil", "laid back", "laid-back",
                "soothing", "easygoing", "easy going",
                "quiet", "soft", "gentle", "slow",
                "stress free", "unwind", "rest", "sleep",
                "meditation", "peace", "serene"
        ));

        MOOD_KEYWORDS.put("energetic", Arrays.asList(
                "energetic", "upbeat", "intense", "hype",
                "powerful", "excited", "high energy",
                "high-energy", "pumped", "motivating",
                "motivation", "workout", "gym", "running",
                "exercise", "fast paced", "fast-paced",
                "adrenaline", "active", "action", "sports"
        ));

        MOOD_KEYWORDS.put("romantic", Arrays.asList(
                "love", "romantic", "intimate", "affection",
                "date night", "romance", "passion",
                "lover", "relationship", "sweet",
                "couple", "in love", "slow dance"
        ));

        MOOD_KEYWORDS.put("angry", Arrays.asList(
                "angry", "aggressive", "mad", "rage",
                "frustrated", "furious", "rebellious",
                "revenge", "fight", "hardcore",
                "violent", "annoyed"
        ));

        MOOD_KEYWORDS.put("focused", Arrays.asList(
                "studying", "concentration", "focus",
                "working", "study", "homework",
                "productive", "productivity", "reading",
                "coding", "deep work", "background music",
                "instrumental", "no lyrics"
        ));

        MOOD_KEYWORDS.put("nostalgic", Arrays.asList(
                "nostalgic", "nostalgia", "memories",
                "memory", "throwback", "retro",
                "old school", "old-school", "classic",
                "childhood", "past", "reminisce"
        ));

        MOOD_KEYWORDS.put("dreamy", Arrays.asList(
                "dreamy", "dream", "dreamlike",
                "ethereal", "floating", "spacey",
                "space", "magical", "fantasy",
                "atmospheric", "wonder", "otherworldly"
        ));

        MOOD_KEYWORDS.put("party", Arrays.asList(
                "party", "dance", "dancing", "club",
                "nightlife", "celebrate", "celebration",
                "club music", "dancefloor", "dance floor",
                "festive", "turn up"
        ));

        MOOD_KEYWORDS.put("dark", Arrays.asList(
                "dark", "eerie", "spooky", "mysterious",
                "creepy", "gothic", " haunting",
                "ominous", "sinister", "shadowy"
        ));

        MOOD_KEYWORDS.put("adventurous", Arrays.asList(
                "adventure", "adventurous", "exploring",
                "travel", "road trip", "roadtrip",
                "freedom", "wild", "outdoors",
                "journey"
        ));

        MOOD_KEYWORDS.put("summer", Arrays.asList(
                "summer", "beach", "vacation",
                "sunshine", "warm weather", "pool",
                "tropical", "island", "ocean"
        ));

        // =========================
        // MOOD -> GENRE ASSOCIATIONS
        // =========================

        MOOD_GENRES.put("happy", Arrays.asList(
                "pop", "folk", "dance", "disco",
                "funk", "reggae"
        ));

        MOOD_GENRES.put("sad", Arrays.asList(
                "jazz", "classical", "blues",
                "folk", "soul", "indie"
        ));

        MOOD_GENRES.put("relaxed", Arrays.asList(
                "jazz", "classical", "folk",
                "ambient", "acoustic", "lo-fi",
                "lofi", "reggae"
        ));

        MOOD_GENRES.put("energetic", Arrays.asList(
                "rock", "electronic", "hip-hop",
                "metal", "punk", "dance", "pop"
        ));

        MOOD_GENRES.put("romantic", Arrays.asList(
                "pop", "jazz", "folk",
                "r&b", "soul", "acoustic"
        ));

        MOOD_GENRES.put("angry", Arrays.asList(
                "rock", "hip-hop", "metal",
                "punk"
        ));

        MOOD_GENRES.put("focused", Arrays.asList(
                "classical", "electronic", "jazz",
                "ambient", "lo-fi", "instrumental"
        ));

        MOOD_GENRES.put("nostalgic", Arrays.asList(
                "classic rock", "pop", "folk",
                "disco", "soul", "country"
        ));

        MOOD_GENRES.put("dreamy", Arrays.asList(
                "ambient", "indie", "electronic",
                "dream pop", "shoegaze", "classical"
        ));

        MOOD_GENRES.put("party", Arrays.asList(
                "pop", "dance", "electronic",
                "hip-hop", "disco", "funk"
        ));

        MOOD_GENRES.put("dark", Arrays.asList(
                "metal", "rock", "electronic",
                "gothic", "punk"
        ));

        MOOD_GENRES.put("adventurous", Arrays.asList(
                "rock", "folk", "country",
                "reggae", "world"
        ));

        MOOD_GENRES.put("summer", Arrays.asList(
                "pop", "reggae", "dance",
                "folk", "indie", "tropical"
        ));

        // =========================
        // GENRE ALIASES
        // =========================

        GENRE_ALIASES.put("rock", Arrays.asList(
                "rock", "rock music", "classic rock",
                "alternative rock"
        ));

        GENRE_ALIASES.put("pop", Arrays.asList(
                "pop", "pop music", "pop songs"
        ));

        GENRE_ALIASES.put("hip-hop", Arrays.asList(
                "hip-hop", "hip hop", "hiphop",
                "rap", "rap music"
        ));

        GENRE_ALIASES.put("jazz", Arrays.asList(
                "jazz"
        ));

        GENRE_ALIASES.put("electronic", Arrays.asList(
                "electronic", "edm", "techno",
                "house", "electronica"
        ));

        GENRE_ALIASES.put("classical", Arrays.asList(
                "classical", "orchestra", "orchestral"
        ));

        GENRE_ALIASES.put("folk", Arrays.asList(
                "folk", "folk music"
        ));

        GENRE_ALIASES.put("country", Arrays.asList(
                "country", "country music"
        ));

        GENRE_ALIASES.put("reggae", Arrays.asList(
                "reggae"
        ));

        GENRE_ALIASES.put("metal", Arrays.asList(
                "metal", "heavy metal"
        ));

        GENRE_ALIASES.put("punk", Arrays.asList(
                "punk", "punk rock"
        ));

        GENRE_ALIASES.put("blues", Arrays.asList(
                "blues"
        ));

        GENRE_ALIASES.put("r&b", Arrays.asList(
                "r&b", "rnb", "rhythm and blues"
        ));

        GENRE_ALIASES.put("soul", Arrays.asList(
                "soul", "soul music"
        ));

        GENRE_ALIASES.put("disco", Arrays.asList(
                "disco"
        ));

        GENRE_ALIASES.put("funk", Arrays.asList(
                "funk"
        ));

        GENRE_ALIASES.put("indie", Arrays.asList(
                "indie", "independent music"
        ));

        GENRE_ALIASES.put("alternative", Arrays.asList(
                "alternative", "alt rock", "alternative music"
        ));

        GENRE_ALIASES.put("ambient", Arrays.asList(
                "ambient", "ambient music"
        ));

        GENRE_ALIASES.put("acoustic", Arrays.asList(
                "acoustic", "unplugged"
        ));

        GENRE_ALIASES.put("lo-fi", Arrays.asList(
                "lo-fi", "lofi", "low-fi"
        ));

        GENRE_ALIASES.put("latin", Arrays.asList(
                "latin", "latin music"
        ));

        GENRE_ALIASES.put("dance", Arrays.asList(
                "dance", "dance music"
        ));

        GENRE_ALIASES.put("instrumental", Arrays.asList(
                "instrumental", "instrumentals"
        ));

        GENRE_ALIASES.put("gospel", Arrays.asList(
                "gospel"
        ));

        GENRE_ALIASES.put("world", Arrays.asList(
                "world music"
        ));

        GENRE_ALIASES.put("soundtrack", Arrays.asList(
                "soundtrack", "film score", "movie music"
        ));
    }

    // =========================
    // DETECT USER MOODS
    // =========================

    public static Map<String, Integer> analyzeMood(
            String description) {

        Map<String, Integer> moodScores = new HashMap<>();

        String text = description.toLowerCase();

        for (String mood : MOOD_KEYWORDS.keySet()) {

            moodScores.put(mood, 0);

            for (String keyword : MOOD_KEYWORDS.get(mood)) {

                if (containsWord(keyword, text)) {
                    moodScores.put(mood, 1);
                    break;
                }
            }
        }

        return moodScores;
    }

    // =========================
    // SCORE A SONG
    // =========================

    public static int scoreSong(
            Song song, Map<String, Integer> moods) {

        int score = 0;

        String genre = song.getCategory().toLowerCase();

        // Normalize genre formatting
        genre = genre.replace("_", " ")
                     .replace("-", " ")
                     .trim();

        // Reward a genre ONLY if the user asked for it
        String description = "";

        // Check direct genre requests through detected text
        // using the mood map is not sufficient, so genre
        // requests are checked in analyzeMoodWithGenre below.

        // Reward genres associated with detected moods
        for (String mood : moods.keySet()) {

            if (moods.get(mood) == 1) {

                List<String> matchingGenres =
                        MOOD_GENRES.get(mood);

                if (matchingGenres != null) {

                    for (String matchingGenre : matchingGenres) {

                        if (containsWord(
                                matchingGenre,
                                genre)) {

                            score += 2;
                            break;
                        }
                    }
                }
            }
        }

        return score;
    }

    // =========================
    // DIRECT GENRE REQUESTS
    // =========================

    public static int scoreRequestedGenre(
            Song song, String description) {

        int score = 0;

        String requestedText = description.toLowerCase();
        String songGenre = song.getCategory().toLowerCase();

        for (Map.Entry<String, List<String>> entry
                : GENRE_ALIASES.entrySet()) {

            String genreName = entry.getKey();

            boolean userRequested = false;

            for (String alias : entry.getValue()) {

                if (containsWord(alias, requestedText)) {
                    userRequested = true;
                    break;
                }
            }

            if (userRequested
                    && containsWord(genreName, songGenre)) {

                score += 5;
            }
        }

        return score;
    }

    // =========================
    // TOTAL MOOD + GENRE SCORE
    // =========================

    public static int scoreSong(
            Song song,
            Map<String, Integer> moods,
            String description) {

        return scoreSong(song, moods)
                + scoreRequestedGenre(song, description);
    }

    // =========================
    // WORD / PHRASE MATCHING
    // =========================

    private static boolean containsWord(
            String word, String text) {

        String normalizedWord = word.toLowerCase()
                .replace("-", " ")
                .trim();

        String normalizedText = text.toLowerCase()
                .replace("-", " ")
                .replace("_", " ")
                .trim();

        String regex = "(^|\\s)"
                + Pattern.quote(normalizedWord)
                + "(\\s|$)";

        return Pattern.compile(regex)
                .matcher(normalizedText)
                .find();
    }

    // =========================
    // TEST
    // =========================

    public static void main(String[] args) {

        String[] testQueries = {
                "happy upbeat music",
                "sad lonely songs",
                "chill relaxing music",
                "workout hype songs",
                "romantic love songs",
                "angry heavy metal",
                "music for studying",
                "nostalgic throwback music",
                "dreamy atmospheric music",
                "party dance music",
                "summer beach songs",
                "jazz music",
                "country music",
                "something completely unknown"
        };

        for (String description : testQueries) {

            Map<String, Integer> moods =
                    analyzeMood(description);

            System.out.println("\nQuery: " + description);
            System.out.println("Detected moods:");

            boolean found = false;

            for (Map.Entry<String, Integer> entry
                    : moods.entrySet()) {

                if (entry.getValue() == 1) {
                    System.out.println(" - " + entry.getKey());
                    found = true;
                }
            }

            if (!found) {
                System.out.println(" - None (neutral query)");
            }
        }
    }
}
