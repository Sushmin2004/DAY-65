import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class Main {
    public static void main(String[] args) {
        List<Integer> num = Arrays.asList(4, 98, 21, 1, 90, 6);
        System.out.println(num);
        num.forEach(n -> System.out.println(n + " "));

        Stream<Integer> s1 = num.stream();
        Stream<Integer> s2 = s1.filter(n -> n % 2 == 0);
        Stream<Integer> s3 = s2.map(n -> n * 2);
        int result = s3.reduce(0,(c,e) -> c+e);

        int result1 = num.stream()
            .filter(n -> n % 2 == 0)
            .map(n -> n * 2)
            .reduce(0,(c,e) -> c+e);

        Stream <Integer> sort = num.stream()
            .filter(n -> n % 2 == 0)
            .sorted();

        // s1.forEach(n -> System.out.println(n + " "));
        // s2.forEach(n -> System.out.print(n + " "));
        // s3.forEach(n -> System.out.print(n + " "));
        // System.out.println(result);
        // System.out.println(result1);
        sort.forEach(n -> System.out.println(n));


    }
}
