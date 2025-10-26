package com.truecodes.feedservice.controller;
import com.truecodes.feedservice.service.FeedService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/feed")
public class FeedController {
    private final FeedService feedService;

    public FeedController(FeedService feedService){
        this.feedService=feedService;
    }

    @GetMapping("/{userId}")
    public ResponseEntity<List<Integer>> get(@PathVariable Long userId){
        return ResponseEntity.ok(feedService.getNewsFeed(userId));
    }
}
