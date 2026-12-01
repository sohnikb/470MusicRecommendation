This app is intended to help users find new music based on a described mood or by regular searching for a song or artist.

Setup:
1. Cloning the repository
git clone <repository-url>
cd musicRecommender

2. Installing Ruby dependencies
bundle install

3. Compiling the Java recommendation engine
Navigate to the Java source directory:
cd java-collector/src/main/java
javac Song.java MoodScorer.java BM25Scorer.java MusicRecommendationEngine.java
cd ../../../../

4. Launch the server:
rails server

Open the application in your browser at:
http://localhost:3000

Deployed app: https://music-recommender-62b1b0904d2d.herokuapp.com/
