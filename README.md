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
