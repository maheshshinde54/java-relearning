import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class WordCounter
{
    public static void main(String[] args)
    {
        Path path = Paths.get("C:\\Users\\m06s9\\IdeaProjects\\Core-Java\\src\\practise\\Collection\\sample.txt");

        try
        {
            Files.lines(path)
                 .flatMap(line -> Arrays.stream(line.toLowerCase()
                                                    .split(" ")))
                 .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
                 .entrySet()
                 .stream()
                 .sorted(Map.Entry.<String, Long>comparingByValue(Comparator.reverseOrder()))
                 .limit(5)
                 .forEach(System.out::println);

        } catch (IOException e)
        {
            throw new RuntimeException(e);
        }
    }
}
