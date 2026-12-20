package Prob5_1;

import java.util.function.*;
import java.util.Comparator;

public class Examples {

    public static <Apple> void main(String[] args) {


        Function<Employee, String> a1 = e -> e.getName();
        Function<Employee, String> a2 = Employee::getName;

         BiConsumer<Employee, String> b1 = (e, s) -> e.setName(s);
        BiConsumer<Employee, String> b2 = Employee::setName;


        Comparator<String> c1 = (s1, s2) -> s1.compareTo(s2);
        Comparator<String> c2 = String::compareTo;



        BiFunction<Integer, Integer, Double> d1 = (x, y) -> Math.pow(x, y);
        BiFunction<Integer, Integer, Double> d2 = Math::pow;




        Function<Apple, Double> e1 = a -> a.getWeight();
        Function<Apple, Double> e2 = Apple::getWeight;




        Function<String, Integer> f1 = x -> Integer.parseInt(x);
        Function<String, Integer> f2 = Integer::parseInt;




        EmployeeNameComparator comp = new EmployeeNameComparator();

        Comparator<Employee> g1 = (e1, e2) -> comp.compare(e1, e2);
        Comparator<Employee> g2 = comp::compare;

    }
}
