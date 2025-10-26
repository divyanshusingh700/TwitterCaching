package com.truecodes.userservice.repository;
import com.truecodes.userservice.model.Follow;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface FollowRepository extends JpaRepository<Follow, Long> {
  List<Follow> findByFollowerId(Long followerId);
  List<Follow> findByFolloweeId(Long followeeId);
  boolean existsByFollowerIdAndFolloweeId(Long followerId, Long followeeId);
}
