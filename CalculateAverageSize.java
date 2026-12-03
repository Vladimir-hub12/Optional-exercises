import java.util.List;
import java.util.OptionalDouble;

public class CalculateAverageSize {
    public static void main(String[] args) {
        List<Long> sizes = List.of(120L, 450L, 80L, 900L, 250L,205L,225L,640L);
        OptionalDouble result=calculateAverageSize(sizes);

        if(result.isPresent()){
            System.out.println("Prumer velikosti souboru je: "+result.getAsDouble());
        }else{
            System.out.println("V adresari nejsou zadne soubory");
        }

    }
    public static OptionalDouble calculateAverageSize(List<Long> sizes){
        return sizes.stream()
                .mapToLong(n->n)
                .average();

    }
}
