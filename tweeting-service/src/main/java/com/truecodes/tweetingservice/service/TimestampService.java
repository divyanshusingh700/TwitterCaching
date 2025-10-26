package com.truecodes.tweetingservice.service;
import org.springframework.stereotype.Component;
import java.util.concurrent.atomic.AtomicLong;

@Component
public class TimestampService {
  private final AtomicLong counter = new AtomicLong(0);

  public long nextTimestamp(){
      return counter.incrementAndGet();
  }

  void reset(){
      counter.set(0);
  }

}
