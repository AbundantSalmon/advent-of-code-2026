package com.abundantsalmon.adventOfCode2026;

import com.abundantsalmon.adventOfCode2026.day01.Day01;
import com.abundantsalmon.adventOfCode2026.day02.Day02;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Optional;
import java.util.function.Supplier;

class DaySelector {
  Map<Integer, Supplier<DayInterface>> IMPLEMENTED_DAYS =
      Map.of(
          1, Day01::new,
          2, Day02::new);

  public void runDay(int day) {
    System.out.println("Running Day %d".formatted(day));

    var dayInstanceOptional = Optional.ofNullable(IMPLEMENTED_DAYS.get(day));

    try {
      var dayInstance = dayInstanceOptional.get().get();
      dayInstance.run();

    } catch (NoSuchElementException e) {
      System.out.println("Day not implemented yet");
    }
  }
}
