package com.truecodes.feedservice.repository;
import com.truecodes.feedservice.model.Tweet;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface TweetRepository extends JpaRepository<Tweet, Long> {
    List<Tweet> findTop200ByUserIdOrderByCreatedAtDesc(Long userId);
}
