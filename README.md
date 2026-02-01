# YouTube Tools

A Spring Boot web application that provides various YouTube utilities including video details extraction, thumbnail generation, and tag analysis.

![YouTube Tools Screenshot](Screenshorts/1.png)

## Features

- **Video Details Extraction**: Get comprehensive information about YouTube videos including title, description, views, likes, and more
- **Thumbnail Generator**: Extract high-quality thumbnails from YouTube videos
- **Tag Analysis**: Analyze and extract tags from YouTube videos
- **User-friendly Web Interface**: Clean and intuitive web interface built with Thymeleaf

## Screenshots

| Home Page | Video Details | Thumbnails |
|-----------|---------------|------------|
| ![Home](Screenshorts/1.png) | ![Video Details](Screenshorts/2.png) | ![Thumbnails](Screenshorts/3.png) |

## Technology Stack

- **Backend**: Spring Boot 4.0.2
- **Frontend**: Thymeleaf, HTML, CSS
- **Build Tool**: Maven
- **Java Version**: 21
- **Dependencies**:
  - Spring WebFlux (for reactive programming)
  - Spring WebMVC
  - Lombok (for reducing boilerplate code)
  - Jackson (for JSON processing)
  - Dotenv (for environment variable management)

## Prerequisites

- Java 21 or higher
- Maven 3.6+
- YouTube Data API key

## Setup Instructions

1. **Clone the repository**
   ```bash
   git clone <repository-url>
   cd YouTubeTools
   ```

2. **Configure Environment Variables**
   - Create a `.env` file in the root directory
   - Add your YouTube API key:
     ```
     YOUTUBE_API_KEY=your_youtube_api_key_here
     ```

3. **Build the project**
   ```bash
   mvn clean install
   ```

4. **Run the application**
   ```bash
   mvn spring-boot:run
   ```

5. **Access the application**
   - Open your browser and navigate to `http://localhost:8080`

## Usage

### Video Details
1. Navigate to the Video Details page
2. Enter a YouTube video URL or video ID
3. Click "Get Details" to fetch comprehensive video information

### Thumbnail Extraction
1. Go to the Thumbnails page
2. Enter a YouTube video URL or video ID
3. Click "Get Thumbnail" to generate and display the video thumbnail

### Tag Analysis
1. Access the Tags page
2. Enter a YouTube video URL or video ID
3. View extracted tags and metadata

## API Endpoints

- `GET /` - Home page
- `GET /youtube/video-details` - Video details page
- `POST /youtube/video-details` - Fetch video details
- `GET /thumbnail` - Thumbnail page
- `POST /get-thumbnail` - Generate thumbnail

## Project Structure

```
src/
├── main/
│   ├── java/com/YouTubeTools/
│   │   ├── Config/          # Configuration classes
│   │   ├── Controller/      # REST controllers
│   │   ├── dto/            # Data Transfer Objects
│   │   ├── Model/          # Entity models
│   │   ├── Service/        # Business logic
│   │   └── YouTubeToolsApplication.java
│   └── resources/
│       ├── templates/      # Thymeleaf templates
│       └── application.yaml
└── test/                   # Test classes
```

## Contributing

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/new-feature`)
3. Commit your changes (`git commit -am 'Add new feature'`)
4. Push to the branch (`git push origin feature/new-feature`)
5. Create a Pull Request

## License

This project is open source and available under the [MIT License](LICENSE).

## Support

If you encounter any issues or have questions, please create an issue in the repository.