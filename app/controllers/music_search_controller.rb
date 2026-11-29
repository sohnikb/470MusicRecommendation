
require "open3"
require "json"

class MusicSearchController < ApplicationController

  def index
    @query = params[:q].to_s.strip
    @recommendations = []
    @error = nil

    return if @query.blank?

    # Locate Java files and dataset relative to the Rails project root
    java_dir = Rails.root.join(
      "java-collector",
      "src",
      "main",
      "java"
    ).to_s

    dataset_path = Rails.root.join(
      "java-collector",
      "music_dataset.csv"
    ).to_s

    # Run the Java recommendation engine
    begin
      stdout, stderr, status = Open3.capture3(
        "java",
        "-cp",
        java_dir,
        "MusicRecommendationEngine",
        @query,
        dataset_path
      )
      Rails.logger.info("JAVA STDOUT: #{stdout}")
      Rails.logger.info("JAVA STDERR: #{stderr}")

      if status.success?
        @recommendations = JSON.parse(stdout)
      else
        @error = "Recommendation engine error: #{stderr}"
        Rails.logger.error(stderr)
      end

    rescue Errno::ENOENT
      @error = "Java was not found. Make sure Java is installed."
    rescue JSON::ParserError => e
      @error = "Could not parse recommendations: #{e.message}"
      Rails.logger.error(stdout)
    end
  end

end
