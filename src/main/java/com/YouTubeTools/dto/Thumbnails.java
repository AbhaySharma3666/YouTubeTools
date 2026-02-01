package com.YouTubeTools.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class Thumbnails {
    private Thumbnail maxres;
    private Thumbnail high;
    private Thumbnail medium;
    
    @JsonProperty("default")
    private Thumbnail defaultThumbnail;

    public String getBestThumbnailUrl() {
        if (maxres != null) return maxres.getUrl();
        if (high != null) return high.getUrl();
        if (medium != null) return medium.getUrl();
        return defaultThumbnail != null ? defaultThumbnail.getUrl() : "";
    }
}