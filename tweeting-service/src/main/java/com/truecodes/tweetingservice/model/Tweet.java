package com.truecodes.tweetingservice.model;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "tweets")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Tweet {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  private Long userId;

  private Integer tweetId;

  private Long createdAt;

  private String body;
    public Tweet(Long userId, Integer tweetId, Long createdAt, String body) {
        this.userId = userId;
        this.tweetId = tweetId;
        this.createdAt = createdAt;
        this.body = body;
    }
}
