package com.truecodes.tweetingservice.service;
//import com.truecodes.common.RabbitConstants;
import com.truecodes.tweetingservice.model.Tweet;
import com.truecodes.tweetingservice.repository.TweetRepository;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;

@Service
public class TweetService {
  private final TweetRepository repo;
  private final RabbitTemplate rabbit;
  private final TimestampService ts;

  public TweetService(TweetRepository repo, RabbitTemplate rabbit, TimestampService ts){
    this.repo = repo;
    this.rabbit = rabbit;
    this.ts = ts;
  }

  public Tweet postTweet(Long userId, Integer tweetId, String body) {
    long created = ts.nextTimestamp();
    Tweet t = new Tweet(userId, tweetId, created, body);
    Tweet saved = repo.save(t);
    rabbit.convertAndSend("tweet.posted", saved.getId());
    return saved;
  }
}
