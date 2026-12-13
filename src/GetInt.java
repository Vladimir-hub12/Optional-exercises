import java.util.List;
import java.util.Optional;

public class GetInt {
    public static void main(String[] args) {

        List<Integer> numbers=List.of(5,12,18,25);

        Optional<Integer> result=numbers.stream()
                .filter(n->n>20)
                .findFirst();

        int firstMoreThan=result.orElse(0);

        if(firstMoreThan>0){
            System.out.println("Prvni cislo vetsi nez 20 je: "+firstMoreThan);
        }else {
            System.out.println("Zadne cosli neni vetsi nez 20 a vracim: "+firstMoreThan);
            }
        }
    }
