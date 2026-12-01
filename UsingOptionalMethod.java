import java.util.List;
import java.util.Optional;
import java.util.OptionalInt;
import java.util.stream.IntStream;

public class UsingOptionalMethod {
    public static void main(String[] args) {
        List<Integer> numbers = List.of(10, 50, 150, 200);

        Optional<Integer> result=findNumber(numbers);

        if(result.isPresent()){
            int num= result.get();
            System.out.println(num);
        }else{
            System.out.println("Číslo nenalezeno");
        }
    }
    public static Optional<Integer> findNumber(List<Integer> numbers){

        return numbers.stream()
                .filter(n->n>100)
                .findFirst();
    }
}
