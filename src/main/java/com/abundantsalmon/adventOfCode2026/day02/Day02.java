package com.abundantsalmon.adventOfCode2026.day02;

import com.abundantsalmon.adventOfCode2026.DayInterface;
import com.google.common.primitives.Chars;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Day02 implements DayInterface {
  @Override
  public void run() {
    List<String> lines = getLines();
    String line = lines.get(0);
    Map<Pair, Integer> distancePairs = getMapOfDistances();
    System.out.println(distancePairs);
    char currentChar = 'r';
    int distanceTravelled = 0;
    for (char nextChar : Chars.asList(line.toCharArray())) {
      distanceTravelled += distancePairs.get(new Pair(String.valueOf(currentChar), String.valueOf(nextChar)));
      currentChar = nextChar;
    }
    System.out.println(distanceTravelled);
  }

  @Override
  public String getFilename() {
    return "day02.txt";
  }

  private Map<Pair, Integer> getMapOfDistances() {
    String base = "roygbv";

    Map<String, Integer> index = new HashMap<>();

    List<Character> arrayOfChar = Chars.asList(base.toCharArray());

    for (int i = 0; i < arrayOfChar.size(); i++) {
      index.put(String.valueOf(arrayOfChar.get(i)), i);
    }

    Map<Pair, Integer> mapping = new HashMap<>();

    for (var fromLetter : base.toCharArray()) {
      for (var toLetter : base.toCharArray()) {
        Pair pair = new Pair(String.valueOf(fromLetter), String.valueOf(toLetter));
        int pairToIndex = index.get(pair.to());
        int pairFromIndex = index.get(pair.from());
        if (pairToIndex == pairFromIndex) {
          mapping.put(pair, 6);
        } else if (pairToIndex > pairFromIndex) {
          mapping.put(pair, pairToIndex - pairFromIndex);
        } else if (pairFromIndex > pairToIndex) {
          mapping.put(pair, (6 - pairFromIndex) + pairToIndex);
        } else {
          throw new IllegalStateException("Unknown state");
        }
      }
    }

    return mapping;
  }
}
