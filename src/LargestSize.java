import java.util.List;
import java.util.OptionalLong;

public class LargestSize {
    public static void main(String[] args) {
        List<Long> sizes = List.of(120L, 450L, 80L, 900L);

        OptionalLong max=sizes.stream()
                .mapToLong(n-> n)
                .max();

        long result= max.orElse(-1);
        System.out.println(result);
    }
}
