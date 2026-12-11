
package jdbcpracticals;

import java.util.*;
import java.util.stream.Collectors;

public class Practical52_55 {

    public static void main(String[] args) {

        List<Integer> numbers =
                Arrays.asList(5, 2, 8, 3, 2, 10, 5, 7);

        System.out.println("Original List: " + numbers);

        System.out.println("Filter: " +
            numbers.stream()
                .filter(n -> n % 2 == 0)
                .collect(Collectors.toList()));

        System.out.println("Map (Squares): " +
            numbers.stream()
                .map(n -> n * n)
                .collect(Collectors.toList()));

        System.out.println("Sorted: " +
            numbers.stream()
                .sorted()
                .collect(Collectors.toList()));

        System.out.println("Distinct: " +
            numbers.stream()
                .distinct()
                .collect(Collectors.toList()));

        System.out.println("Limit: " +
            numbers.stream()
                .limit(3)
                .collect(Collectors.toList()));

        System.out.println("Skip: " +
            numbers.stream()
                .skip(3)
                .collect(Collectors.toList()));

        System.out.println("Count: " +
            numbers.stream().count());

        System.out.println("Minimum: " +
            numbers.stream()
                .min(Integer::compareTo).get());

        System.out.println("Maximum: " +
            numbers.stream()
                .max(Integer::compareTo).get());

        System.out.println("First Element: " +
            numbers.stream().findFirst().get());

        System.out.println("Any Number Above 8: " +
            numbers.stream().anyMatch(n -> n > 8));

        int streamSum = numbers.stream()
                .reduce(0, Integer::sum);

        System.out.println("Sum using Reduce: " + streamSum);

        // Conventional Loop

        int loopSum = 0;

        for (int n : numbers) {
            loopSum += n;
        }

        System.out.println("Sum using Loop: " + loopSum);
    }
}
