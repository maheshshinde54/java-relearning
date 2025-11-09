import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

//https://medium.com/@asishpanda444/stream-api-coding-qna-8df8682b7e2a
public class MediumDotCom
{
    static List<Integer> intlist = Arrays.asList(1, 3, 4, 56, 2, 3, 6, 9, 42, 23, 0);
    static List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5);
    static List<String> names = Arrays.asList("Alice", "Bob", "Annie", "Alex", "Charlie");
    static List<String> palindrome = Arrays.asList("radar", "level", "world", "java");
    static List<String> words = Arrays.asList("Java", "Stream", "API");
    static Map<String, Integer> map = Map.of("A", 5, "B", 15, "C", 10, "D", 20);
    static String string = "abracadabra";
    static String sentence = "Java Stream API is very powerful";

    static String str = "geeks for geeks";

    public static void main(String[] args)
    {
        //Question: Given a list of integers, filter the even numbers.
        List<Integer> result1 = intlist.stream()
                                       .filter(n -> n % 2 == 0)
                                       .toList();
        //System.out.println(result1);

        //Question: Find the maximum number from a list of integers.
        Integer result2 = intlist.stream()
                                 .max(Integer::compare)
                                 .orElseThrow();
        //System.out.println(result2);

        //Question: Sort a list of integers in descending order.
        List<Integer> result3 = intlist.stream()
                                       .sorted(Comparator.reverseOrder())
                                       .toList();
        //System.out.println(result3);

        //Question: Count strings starting with a specific prefix, e.g., “A”.
        List<String> result4 = names.stream()
                                    .filter(s -> s.startsWith("A"))
                                    .toList();
        //System.out.println(result4);

        //Question: Find the first non-repeated character in a string.
        Character result5 = str.chars()
                               .mapToObj(c -> (char) c)
                               .filter(c -> str.indexOf(c) == str.lastIndexOf(c))
                               .findFirst()
                               .orElseThrow();
        //System.out.println(result5);

        //Question: Convert all strings in a list to uppercase.
        List<String> result6 = names.stream()
                                    .map(String::toUpperCase)
                                    .toList();
        //System.out.println(result6);

        //Question: Calculate the sum of all numbers in a list.
        Integer result7 = intlist.stream()
                                 .reduce(0, Integer::sum);
        //System.out.println(result7);

        //Question: Check if any string in a list contains “NIE”.
        boolean result8 = names.stream()
                               .anyMatch(s -> s.contains("nie"));
        //System.out.println(result8);

        //Question: Identify duplicate elements in a list.
        Set<Integer> dummyset = new HashSet<>();
        List<Integer> result9 = numbers.stream()
                                       .filter(n -> !dummyset.add(n))
                                       .distinct()
                                       .toList();
        //System.out.println(result9);

        //Question: Group a list of strings based on their length.
        Map<Integer, List<String>> result10 = names.stream()
                                                   .collect(Collectors.groupingBy(String::length));
        // System.out.println(result10);

        //Question: Given a list of lists, flatten it into a single list.
        List<List<Integer>> listList = Arrays.asList(Arrays.asList(1, 2, 3), Arrays.asList(4, 5), Arrays.asList(6, 7, 8, 9));
        List<Integer> result11 = listList.stream()
                                         .flatMap(Collection::stream)
                                         .toList();
        //System.out.println(result11);

        //Question: Concatenate all strings in a list into a single string.
        String result12 = names.stream()
                               .collect(Collectors.joining(" "));
        //System.out.println(result12);

        //Question: Find the longest string in a list.
        String result13 = names.stream()
                               .max(Comparator.comparingInt(String::length))
                               .orElseThrow();
        //System.out.println(result13);

        //Question 14: Count the frequency of each character in a string.
        Long result14 = str.chars()
                           .count();
        //System.out.println(result14);

        //Question: Use parallel streams to compute the sum of numbers.
        Integer result15 = intlist.parallelStream()
                                  .reduce(0, Integer::sum);
        //System.out.println(result15);
        int sum = intlist.parallelStream()
                         .mapToInt(Integer::intValue)
                         .sum();

        //System.out.println(sum);

        //Question: Create a custom collector to join strings with a delimiter.
        List<String> words = Arrays.asList("Java", "Stream", "API");
        String result16 = words.stream()
                               .collect(Collectors.joining(","));
        //System.out.println(result16);

        //Question: Remove null values from a list using filter.
        List<String> word = Arrays.asList("Java", null, "Stream", null, "API");
        List<String> result17 = word.stream()
                                    .filter(Objects::nonNull)
                                    .toList();
        //System.out.println(result17);

        //Question: Calculate the average of a list of integers.
        double result18 = intlist.stream()
                                 .mapToInt(Integer::intValue)
                                 .average()
                                 .orElse(0.0);
        //System.out.println(result18);

        //Question: Convert a list of strings into a map with the string as the key and its length as the value.
        Map<String, Integer> result19 = names.stream()
                                             .collect(Collectors.toMap(s -> s, s -> s.length()));
        //System.out.println(result19);

        //Question: Partition a list of numbers into even and odd.
        Map<Boolean, List<Integer>> result20 = numbers.stream()
                                                      .collect(Collectors.partitioningBy(n -> n % 2 == 0));
        //System.out.println(result20);

        //Question: Find the 3rd largest element in a list.
        Integer result21 = intlist.stream()
                                  .sorted(Comparator.reverseOrder())
                                  .skip(2)
                                  .findFirst()
                                  .orElseThrow();
        //System.out.println(result21);
        //Question: Find all strings that are palindromes in a list.
        List<String> result22 = palindrome.stream()
                                          .filter(s -> s.equals(new StringBuffer(s).reverse()
                                                                                   .toString()))
                                          .toList();
        //System.out.println(result22);
        //Question: Reverse each string in a list.
        List<StringBuffer> result23 = words.stream()
                                           .map(s -> new StringBuffer(s).reverse())
                                           .toList();
        //System.out.println(result23);

        //=======================================================================================================//
        //Question: Given a map, filter entries with values greater than 10 and collect keys into a list.
        List<String> result24 = map.entrySet()
                                   .stream()
                                   .filter(aa -> aa.getValue() > 10)
                                   .map(Map.Entry::getKey)
                                   .toList();
        //System.out.println(result24);

        //=======================================================================================================//
        //Question: Remove duplicates from a list using distinct().
        List<Integer> result25 = numbers.stream()
                                        .distinct()
                                        .toList();
        //System.out.println(result25);

        //=======================================================================================================//

        //Question: Find the most frequent character in a string.
        //Hard
        Character result26 = string.chars()
                                   .mapToObj(ca -> (char) ca)
                                   .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
                                   .entrySet()
                                   .stream()
                                   .max(Map.Entry.comparingByValue())
                                   .map(Map.Entry::getKey)
                                   .orElseThrow();
        //System.out.println(result26);
        //=======================================================================================================//
        //Question: Find common elements between two lists.
        List<Integer> list1 = Arrays.asList(1, 2, 3, 4, 5);
        List<Integer> list2 = Arrays.asList(3, 4, 5, 6, 7);
        List<Integer> result27 = list1.stream()
                                      .filter(list2::contains)
                                      .toList();
        //System.out.println(result27);
        //=======================================================================================================//
        //Question: Calculate the sum of squares of all even numbers in a list.
        int result28 = intlist.stream()
                              .filter(nn -> nn % 2 == 0)
                              .mapToInt(aa -> aa * aa)
                              .sum();
        //System.out.println(result28);
        //=======================================================================================================//
        //Question: Partition strings into palindromes and non-palindromes.
        Map<Boolean, List<String>> result29 = palindrome.stream()
                                                        .collect(Collectors.partitioningBy(ss -> (ss.equals(new StringBuffer(ss).reverse()
                                                                                                                                .toString()))));
        //System.out.println(result29);
        //=======================================================================================================//
        //Question: Skip the first 3 elements and limit the result to the next 2.
        List<Integer> result30 = numbers.stream()
                                        .skip(3)
                                        .limit(2)
                                        .toList();
        //System.out.println(result30);
        //=======================================================================================================//
        //Question: Find the longest word in a sentence using Streams.
        String result31 = Arrays.stream(sentence.split(" "))
                                .max(Comparator.comparing(String::length))
                                .orElse(null);
        //System.out.println(result31);
        //=======================================================================================================//
        //Question: Compute the Cartesian product of two lists of integers.
        //Hard
        List<String> result32 = list1.stream()
                                     .flatMap(ii -> list2.stream()
                                                         .map(j -> "(" + ii + "," + j + ")"))
                                     .toList();
        //System.out.println(result32);
        //=======================================================================================================//
        //Question: From a list of Employee, find the top 3 by sal.
        List<Employee> Employables = Arrays.asList(new Employee("a", 10), new Employee("b", 40), new Employee("c", 100), new Employee("d", 50), new Employee("e", 10));
        List<String> result33 = Employables.stream()
                                           .sorted(Comparator.comparingDouble((Employee ei) -> ei.salary)
                                                             .reversed())
                                           .limit(3)
                                           .map(s -> s.name)
                                           .toList();
        //System.out.println(result33);
        //=======================================================================================================//
        //Question: Group a list of strings by their first character.
        Map<Character, List<String>> result34 = names.stream()
                                                     .collect(Collectors.groupingBy(d -> d.charAt(0)));
        //System.out.println(result34);

        //=======================================================================================================//

        //Question: Concatenate strings in reverse order using reduce.
        String result35 = words.stream()
                               .reduce((w1, w2) -> w2 + " " + w1)
                               .orElseThrow();
        //System.out.println(words);
        //System.out.println(result35);


        //=======================================================================================================//
        //Question: Group employees by id and then by sal.
        //Hard
        List<Employee> abc = Arrays.asList(new Employee(1, "aa", 10), new Employee(2, "bb", 20), new Employee(2, "cc", 10), new Employee(1, "dd", 30), new Employee(1, "dd", 20));
        Map<Integer, Map<Double, List<Employee>>> result36 = abc.stream()
                                                                .collect(Collectors.groupingBy(q -> q.id, Collectors.groupingBy(q -> q.salary, Collectors.toList())));
        //System.out.println(result37);
        //=======================================================================================================//
        //Question: Find the word with the most vowels in a list.
        //Hard
        String result39 = names.stream()
                               .max(Comparator.comparingInt(aa -> (int) aa.chars()
                                                                          .filter(ab -> "aeiou".indexOf(ab) != 1)
                                                                          .count()))
                               .orElse(null);
        //System.out.println(result39);
        //=======================================================================================================//
        //Question: Compute the running sum of a list of integers.
        int[] result40 = numbers.stream()
                                .limit(numbers.size() - 1)
                                .mapToInt(i -> numbers.subList(0, i + 1)
                                                      .stream()
                                                      .mapToInt(Integer::intValue)
                                                      .sum())
                                .toArray();
        System.out.println(Arrays.toString(result40));
        List<Integer> runningSum = IntStream.range(0, numbers.size())
                                            .mapToObj(i -> numbers.subList(0, i + 1)
                                                                  .stream()
                                                                  .mapToInt(Integer::intValue)
                                                                  .sum())
                                            .collect(Collectors.toList());
        System.out.println(runningSum);


    }
}
