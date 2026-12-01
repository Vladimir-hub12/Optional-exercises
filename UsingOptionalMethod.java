import java.util.List;
import java.util.Optional;

public class UsingOptionalMethod {
    public static void main(String[] args) {
        List<Integer> numbers = List.of(10, 50, 150, 200);

        findNumber(numbers);
    }
    public static Optional<Integer> findNumber(List<Integer> numbers){

        return numbers.stream()
                .filter(n->n>100)
                .findFirst();
    }
}
