package com.truecodes.feedservice.listener;
//import com.truecodes.common.RabbitConstants;
import com.truecodes.feedservice.model.Follow;
import com.truecodes.feedservice.model.Tweet;
import com.truecodes.feedservice.repository.FollowRepository;
import com.truecodes.feedservice.repository.TweetRepository;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Component;
import java.util.List;

@Component
public class FeedWorker {
    private final TweetRepository tweetRepository;
    private final FollowRepository followRepository;
    private final RedisTemplate<String, Object> redisTemplate;

    public FeedWorker(TweetRepository tweetRepository, FollowRepository followRepository, RedisTemplate<String, Object> redisTemplate) {
        this.tweetRepository = tweetRepository;
        this.followRepository = followRepository;
        this.redisTemplate = redisTemplate;
    }

    @RabbitListener(queues = "tweet.posted")
    public void handleNewTweet(Long tweetDbId) {
        Tweet t = tweetRepository.findById(tweetDbId).orElse(null);
        if (t == null) return;
        String myKey = "timeline:" + t.getUserId();
        redisTemplate.opsForList().leftPush(myKey, t.getTweetId());
        redisTemplate.opsForList().trim(myKey, 0, 199);

        List<Follow> followers = followRepository.findByFolloweeId(t.getUserId());

        for (Follow f : followers) {
            String key = "timeline:" + f.getFollowerId();
            redisTemplate.opsForList().leftPush(key, t.getTweetId());
            redisTemplate.opsForList().trim(key, 0, 199);
        }
    }
}
