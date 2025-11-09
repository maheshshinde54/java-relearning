import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class StreamQuestions
{
    //    public static ArrayList<Integer> fillArrayList(int arr[])
    //    {
    //        // Your code here
    //        return Arrays.stream(arr).boxed().collect(Collectors.toCollection(ArrayList::new));
    //    }
    //
    //    public int getSecondLargest(int[] arr)
    //    {
    //        int[] array = Arrays.stream(arr).sorted().toArray();
    //        return array[array.length-2];
    //    }

    public static void main(String[] args)
    {
        //        List<String> Student = new ArrayList<>();
        //        Student.add("Mahesh");
        //        Student.add("Shinde");
        //        Student.add("Gaurav");
        //        Student.add("Pooja");
        //        System.out.println(Student);
        //        Student.stream().sorted().forEach(s1 -> System.out.print(s1 + " "));
        //        System.out.println(Student.stream().count());
        //        Set<String> aset = new HashSet<>();
        //        aset.add("Mahesh");
        //        aset.add("Shinde");
        //        aset.add("Gaurav");
        //        aset.add("Pooja");
        //        System.out.println(aset);
        //        HashSet<String> bset = new HashSet<>();
        //        bset.add("Mahesh");
        //        bset.add("Shinde");
        //        bset.add("Gaurav");
        //        bset.add("Pooja");
        //        System.out.println(bset);
        //        Map<Integer, String> std= new HashMap<>();
        //        std.put(1,"mahesh");
        //        std.put(2,"gaurav");
        //        std.put(3,"Pooja");
        //        std.forEach((key,value) ->
        //        {
        //            System.out.println(key +" " +value);
        //        });
        //        Scanner scn = new Scanner(System.in);
        //        int n = scn.nextInt();
        //        scn.nextLine();
        //        String str = scn.nextLine();
        //        System.out.println("n: " + n);
        //        System.out.println("str: " + str);
        //        scn.close();
        //===================================================================================================================================//
        String stringlist = " is this good,yes it is good. isn't it";
        Map<String, Long> collect = Arrays.stream(stringlist.split(" "))
                                          .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
        //System.out.println(collect);
        //===================================================================================================================================//
        //infinite string generation
        Stream.iterate(0, n -> n + 2)
              .limit(10)
              .collect(Collectors.toList());

        //.forEach(System.out::println);
        //===================================================================================================================================//
        //Check if element are greater
        List<Integer> integerList = Arrays.asList(1, 2, 3, 5, 6, 4, 8, 2);
        boolean b = integerList.stream()
                               .allMatch(n -> n > 0);
        //System.out.println(b);
        //===================================================================================================================================//
        //avaage
        List<Integer> intList = Arrays.asList(1, 2, 3, 5, 6, 4, 8, 2);
        double v = intList.stream()
                          .mapToInt(Integer::intValue)
                          .average()
                          .orElse(00.00);
        //System.out.println(v);
        //===================================================================================================================================//
        //longest word in statement

        //===================================================================================================================================//


    }
}


