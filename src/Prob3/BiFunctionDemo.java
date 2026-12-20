package Prob3;
import java.util.ArrayList;
import java.util.List;
import java.util.function.BiFunction;

public class BiFunctionDemo {
    public static void main(String[] args) {
        BiFunction<Double, Double, List> bif =
                (x, y) -> {
                    List list = new ArrayList<>();
                    list.add(Math.pow(x, y));
                    list.add(x * y);
                    return list;
                };

        List result = bif.apply(2.0, 3.0);


        System.out.println(result);
    }
}