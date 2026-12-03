import java.util.List;
import java.util.Optional;

public class SizeFinder {
    public static void main(String[] args) {
        List<Long> sizes = List.of(120L, 450L, 80L, 900L, 250L);
        long line=1000;

        Optional<Long> result=findFirstSize(sizes,line);

        if(result.isPresent()){
            long size= result.get();
            System.out.println("Prvni hodnota seznamu vetsi nez zadana hranice je: "+size);
        }else{
            System.out.println("Zadna hodnota neni vetsi nez zadana hranice.");
        }

    }
    public static Optional<Long> findFirstSize(List<Long> sizes,long line){
        return sizes.stream()
                .filter(n->n>line)
                .findFirst();

    }
}
