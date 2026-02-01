package com.YouTubeTools.Service;

import com.YouTubeTools.dto.*;
import com.YouTubeTools.Model.SearchVideo;
import com.YouTubeTools.Model.Video;
import com.YouTubeTools.Model.VideoDetails;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Service
public class YouTubeService {

    private final WebClient.Builder webClientBuilder;

    public YouTubeService(WebClient.Builder webClientBuilder) {
        this.webClientBuilder = webClientBuilder;
    }

    @Value("${youtube.api.key}")
    private String apikey;

    @Value("${youtube.api.base.url}")
    private String baseUrl;

    @Value("${youtube.api.max.related.videos}")
    private int maxRelatedVideos;

    public SearchVideo searchVideo(String videoTitle) {
        List<String> videoIds = searchForVideoIds(videoTitle);

        if (videoIds.isEmpty()){
            return SearchVideo.builder()
                    .primaryVideo(null)
                    .relatedVideos(Collections.emptyList())
                    .build();
        }

        String primaryVideoId = videoIds.get(0);
        List<String> relatedVideoIds = videoIds.subList(1, Math.min(videoIds.size(), maxRelatedVideos + 1));

        Video primaryVideo = getVideoById(primaryVideoId);
        List<Video> relatedVideos = new ArrayList<>();
        for (String id : relatedVideoIds) {
            Video video = getVideoById(id);
            if (video != null) {
                relatedVideos.add(video);
            }
        }
        return SearchVideo.builder()
                .primaryVideo(primaryVideo)
                .relatedVideos(relatedVideos)
                .build();
    }

    private List<String> searchForVideoIds(String videoTitle){
        SearchApiResponse response = webClientBuilder.baseUrl(baseUrl).build()
                .get()
                .uri(uriBuilder -> uriBuilder
                        .path("/search")
                        .queryParam("part", "snippet")
                        .queryParam("q", videoTitle)
                        .queryParam("type", "video")
                        .queryParam("maxResults", maxRelatedVideos)
                        .queryParam("key", apikey)
                        .build())
                .retrieve()
                .bodyToMono(SearchApiResponse.class)
                .block();

        if (response == null || response.getItems() == null) {
            return Collections.emptyList();
        }

        List<String> videoIds = new ArrayList<>();
        for (SearchItem item : response.getItems()) {
            videoIds.add(item.getId().getVideoId());
        }

        return videoIds;
    }

    public VideoDetails getVideoDetails(String videoId) {
        VideoApiResponse response = webClientBuilder.baseUrl(baseUrl).build()
                .get()
                .uri(uriBuilder -> uriBuilder
                        .path("/videos")
                        .queryParam("part", "snippet")
                        .queryParam("id", videoId)
                        .queryParam("key", apikey)
                        .build())
                .retrieve()
                .bodyToMono(VideoApiResponse.class)
                .block();

        if (response == null || response.getItems() == null || response.getItems().isEmpty()) {
            return null;
        }

        Snippet snippet = response.getItems().get(0).getSnippet();
        String thumbnailUrl = snippet.getThumbnails().getBestThumbnailUrl();

        return VideoDetails.builder()
                .id(videoId)
                .title(snippet.getTitle())
                .description(snippet.getDescription())
                .tags(snippet.getTags() == null ? Collections.emptyList() : snippet.getTags())
                .thumbnailUrl(thumbnailUrl)
                .channelTitle(snippet.getChannelTitle())
                .publishedAt(snippet.getPublishedAt())
                .build();
    }

    private Video getVideoById(String videoId) {
        VideoApiResponse response = webClientBuilder.baseUrl(baseUrl).build()
                .get()
                .uri(uriBuilder -> uriBuilder
                        .path("/videos")
                        .queryParam("part", "snippet")
                        .queryParam("id", videoId)
                        .queryParam("key", apikey)
                        .build())
                .retrieve()
                .bodyToMono(VideoApiResponse.class)
                .block();

        if (response == null || response.getItems() == null || response.getItems().isEmpty()) {
            return null;
        }

        Snippet snippet = response.getItems().get(0).getSnippet();

        return Video.builder()
                .id(videoId)
                .channelTitle(snippet.getChannelTitle())
                .title(snippet.getTitle())
                .tags(snippet.getTags() == null ? Collections.emptyList() : snippet.getTags())
                .build();
    }

    public String extractVideoId(String videoUrlOrId) {
        if (videoUrlOrId == null || videoUrlOrId.trim().isEmpty()) {
            return null;
        }
        
        // If it's already a video ID (11 characters)
        if (videoUrlOrId.matches("[a-zA-Z0-9_-]{11}")) {
            return videoUrlOrId;
        }
        
        // Extract from YouTube URL
        if (videoUrlOrId.contains("youtube.com/watch?v=")) {
            return videoUrlOrId.split("v=")[1].split("&")[0];
        }
        
        if (videoUrlOrId.contains("youtu.be/")) {
            return videoUrlOrId.split("youtu.be/")[1].split("\\?")[0];
        }
        
        return null;
    }
}