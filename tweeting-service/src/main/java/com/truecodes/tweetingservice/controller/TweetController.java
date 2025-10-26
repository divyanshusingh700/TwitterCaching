package com.truecodes.tweetingservice.controller;
import com.truecodes.tweetingservice.service.TweetService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api/tweets")
public class TweetController {
  private final TweetService tweetService;

  public TweetController(TweetService tweetService){
      this.tweetService=tweetService;
  }

  @PostMapping
  public ResponseEntity<?> post(@RequestBody Map<String,Object> payload){
    Long userId = Long.valueOf(payload.get("userId").toString());
    Integer tweetId = Integer.valueOf(payload.get("tweetId").toString());
    String body = (String) payload.getOrDefault("body", "");
    tweetService.postTweet(userId, tweetId, body);
    return ResponseEntity.ok().build();
  }
}
