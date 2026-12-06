package com.abundantsalmon.adventOfCode2026;

/** Hello world! */
public class App {
  public static void main(String[] args) {

    int numberOfArguments = args.length;

    if (numberOfArguments != 1) {
      System.out.println("invalid number of arguments");
      System.exit(1);
    }

    String firstArgument = args[0];

    try {
      int day = Integer.parseInt(firstArgument);
      DaySelector daySelector = new DaySelector();
      daySelector.runDay(day);
    } catch (NumberFormatException e) {
      System.out.println("Invalid day number");
      System.exit(1);
    }
  }
}
