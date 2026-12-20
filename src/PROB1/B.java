package PROB1;

import java.util.function.Supplier;

public class B {
    Supplier<Double> randomSupplier =
            () -> Math.random();

    static void main() {


         class MethodRefDemo {
            public static void main(String[] args) {
                Supplier<Double> randomSupplier =
                        () -> Math.random();
                System.out.println(randomSupplier.get());
            }
        }
    }
}
