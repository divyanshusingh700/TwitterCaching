package com.truecodes.userservice.service;
import com.truecodes.userservice.dto.UserRequestDto;
import com.truecodes.userservice.dto.UserResponseDto;
import com.truecodes.userservice.model.Follow;
import com.truecodes.userservice.model.User;
import com.truecodes.userservice.repository.FollowRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class UserService {

    @Autowired
    private FollowRepository followRepository;

    @Autowired
    private UserRepository userRepository;

    @Transactional
    public UserResponseDto createUser(UserRequestDto req) {
        if (userRepository.existsByUsername(req.getUsername())) {
            throw new IllegalArgumentException("Username already exists: " + req.getUsername());
        }

        User user = User
                .builder()
                .userName(req.getUsername())
                .email(req.getEmail())
                .phoneNumber(req.getPhoneNumber())
                .dob(req.getDob())
                .firstName(req.getFirstName())
                .lastName(req.getLastName())
                .address(req.getAddress())
                .build();

        user = userRepository.save(user);
        return new UserResponseDto(user.getId(), user.getUserName());
    }

    @Transactional(readOnly = true)
    public UserResponseDto getUser(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("User not found with id: " + id));
        return new UserResponseDto(user.getId(), user.getUserName());
    }

  public UserService(FollowRepository followRepository){
      this.followRepository = followRepository;
  }

  public void follow(Long follower, Long followee){
    if(!followRepository.existsByFollowerIdAndFolloweeId(follower, followee))
      followRepository.save(new Follow(follower, followee));
  }

  public void unfollow(Long follower, Long followee){
    followRepository.findByFollowerId(follower)
            .stream()
            .filter(f->f
                        .getFolloweeId().equals(followee))
                        .findFirst()
                        .ifPresent(followRepository::delete);
  }

  public List<Long> getFollowees(Long follower){
      return followRepository
              .findByFollowerId(follower)
              .stream()
              .map(Follow::getFolloweeId)
              .toList();
  }
}
