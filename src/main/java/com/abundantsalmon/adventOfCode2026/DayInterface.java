package com.abundantsalmon.adventOfCode2026;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.List;

public interface DayInterface {
  String getPart1Filename();

  default InputStream getPart1InputStream() {
    InputStream input = getClass().getClassLoader().getResourceAsStream(getPart1Filename());
    return input;
  }

  default List<String> getPart1Lines() {
    InputStream input = getPart1InputStream();
    try (BufferedReader reader = new BufferedReader(new InputStreamReader(input, StandardCharsets.UTF_8))) {
      List<String> lines = reader.lines().toList();
      return lines;
    } catch (IOException e) {
      System.err.println("Failed to read: %s".formatted(getPart1Filename()));
      throw new IllegalStateException("Failed to read file");
    }
  }

  void run();
}
