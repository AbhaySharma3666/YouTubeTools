package com.YouTubeTools.Controller;

import com.YouTubeTools.Model.VideoDetails;
import com.YouTubeTools.Service.ThumbnailService;
import com.YouTubeTools.Service.YouTubeService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequiredArgsConstructor
public class YouTubeVideoController {

    private final YouTubeService youTubeVideoService;
    private final ThumbnailService service;

    @GetMapping("/youtube/video-details")
    public String showVideoDetails(){
        return "video-details";
    }

    @PostMapping("/youtube/video-details")
    public String fetchVideoDetails(@RequestParam String videoUrlOrId, Model model){
        String videoId = service.extractVideoId(videoUrlOrId);

        if (videoId == null){
            model.addAttribute("error","Invalid YouTube URL or Video ID");
            return "video-details";
        }

        VideoDetails details = youTubeVideoService.getVideoDetails(videoId);
        if(details == null){
            model.addAttribute("error", "Failed to fetch video details");
            return "video-details";
        } else {
            model.addAttribute("videoDetails", details);
        }
        model.addAttribute("videoUrlOrId", videoUrlOrId);
        return "video-details";
    }
}
