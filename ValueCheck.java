import java.util.List;
import java.util.Optional;

public class ValueCheck {
    public static void main(String[] args) {
        List<Integer> numbers = List.of(5, 12, 18, 25,125);

        Optional<Integer> result=numbers.stream()
                .filter(n->n>100)
                .findFirst();
        int num;
        if(result.isPresent()){
            num=result.get();
            System.out.println(num);
        }else{
            System.out.println("Cislo nebylo nalezeno");
        }
    }
}
