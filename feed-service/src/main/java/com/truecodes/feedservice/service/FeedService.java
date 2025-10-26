package com.truecodes.feedservice.service;
import com.truecodes.feedservice.model.Tweet;
import com.truecodes.feedservice.repository.FollowRepository;
import com.truecodes.feedservice.repository.TweetRepository;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;
import java.util.*;

@Service
public class FeedService {
    private final RedisTemplate<String, Object> redisTemplate;
    private final TweetRepository tweetRepository;
    private final FollowRepository followRepository;

    public FeedService(RedisTemplate<String, Object> redisTemplate, TweetRepository tweetRepository, FollowRepository followRepository) {
        this.redisTemplate = redisTemplate;
        this.tweetRepository = tweetRepository;
        this.followRepository = followRepository;
    }

    public List<Integer> getNewsFeed(Long userId) {
        String key = "timeline:" + userId;
        List<Object> cached = redisTemplate.opsForList().range(key, 0, 9);
        if (cached != null && !cached.isEmpty()) {
            List<Integer> res = new ArrayList<>();
            for (Object o : cached) res.add((Integer) o);
            return res;
        }

        List<Long> followees = new ArrayList<>();
        followRepository.findByFollowerId(userId).forEach(f -> followees.add(f.getFolloweeId()));
        followees.add(userId);
        List<List<Tweet>> lists = new ArrayList<>();

        for (Long fid : followees) {
            List<Tweet> tlist = tweetRepository.findTop200ByUserIdOrderByCreatedAtDesc(fid);
            if (tlist != null && !tlist.isEmpty()) lists.add(tlist);
        }

        PriorityQueue<int[]> heap = new PriorityQueue<>((a,b)-> Long.compare(lists.get(b[0]).get(b[1]).getCreatedAt(), lists.get(a[0]).get(a[1]).getCreatedAt()));
        for (int i = 0; i < lists.size(); i++) heap.offer(new int[]{i,0});
        List<Integer> result = new ArrayList<>();

        while (!heap.isEmpty() && result.size() < 10) {
            int[] top = heap.poll();
            Tweet tw = lists.get(top[0]).get(top[1]);
            result.add(tw.getTweetId());
            int nextIndex = top[1] + 1;
            if (nextIndex < lists.get(top[0]).size()) heap.offer(new int[]{top[0], nextIndex});
        }

        if (!result.isEmpty()) redisTemplate.opsForList().rightPushAll(key, result);

        return result;
    }
}
