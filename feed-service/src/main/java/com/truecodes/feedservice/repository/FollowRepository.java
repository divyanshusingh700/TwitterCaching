package com.truecodes.feedservice.repository;
import com.truecodes.feedservice.model.Follow;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface FollowRepository extends JpaRepository<Follow, Long> {
    List<Follow> findByFolloweeId(Long followeeId);
    List<Follow> findByFollowerId(Long followerId);
}
