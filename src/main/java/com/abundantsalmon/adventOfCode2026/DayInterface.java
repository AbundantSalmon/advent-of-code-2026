package com.abundantsalmon.adventOfCode2026;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.List;

public interface DayInterface {
  String getFilename();

  default InputStream getFileInputStream() {
    InputStream input = getClass().getClassLoader().getResourceAsStream(getFilename());
    return input;
  }

  default List<String> getLines() {
    InputStream input = getFileInputStream();
    try (BufferedReader reader = new BufferedReader(new InputStreamReader(input, StandardCharsets.UTF_8))) {
      List<String> lines = reader.lines().toList();
      return lines;
    } catch (IOException e) {
      System.err.println("Failed to read: %s".formatted(getFilename()));
      throw new IllegalStateException("Failed to read file");
    }
  }

  void run();
}
