package com.truecodes.feedservice.model;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "tweets")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Data
public class Tweet {
  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  private Long userId;
  private Integer tweetId;
  private Long createdAt;
  private String body;
}
