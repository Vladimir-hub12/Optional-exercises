import java.util.List;
import java.util.Optional;

public class GetInt {
    public static void main(String[] args) {

        List<Integer> numbers=List.of(5,12,18,25);

        Optional<Integer> result=numbers.stream()
                .filter(n->n>20)
                .findFirst();

        int firstMoreThan;
        if(result.isPresent()){
            firstMoreThan= result.orElse(0);
            System.out.println("Prvni cislo v seznamu vetsi nez 20 je: "+firstMoreThan);
        }
    }
}
