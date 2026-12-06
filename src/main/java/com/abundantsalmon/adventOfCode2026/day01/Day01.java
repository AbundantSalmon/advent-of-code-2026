package com.abundantsalmon.adventOfCode2026.day01;

import com.abundantsalmon.adventOfCode2026.DayInterface;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;

public class Day01 implements DayInterface {
  @Override
  public void run() {
    List<String> lines = getPart1Lines();

    Map<String, Integer> counts = new HashMap<String, Integer>();

    for (var line : lines) {
      if (line.isBlank()) {
        continue;
      }

      var value = line.trim();

      counts.merge(value, 1, Integer::sum);
    }

    PriorityQueue<IdCountRecord> queue =
        new PriorityQueue<IdCountRecord>((a, b) -> Integer.compare(b.count(), a.count()));

    for (var entry : counts.entrySet()) {
      queue.add(new IdCountRecord(entry.getKey(), entry.getValue()));
    }

    int value = 1;
    for (int i = 0; i < 3; i++) {
      value *= Integer.parseInt(queue.poll().id());
    }

    System.out.println(value);
  }

  @Override
  public String getPart1Filename() {
    return "day01_1.txt";
  }
}
