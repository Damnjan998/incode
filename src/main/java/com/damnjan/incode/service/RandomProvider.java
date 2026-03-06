package com.damnjan.incode.service;

import java.util.concurrent.ThreadLocalRandom;
import org.springframework.stereotype.Component;

@Component
public class RandomProvider {

  public double nextDouble() {
    return ThreadLocalRandom.current().nextDouble();
  }
}
