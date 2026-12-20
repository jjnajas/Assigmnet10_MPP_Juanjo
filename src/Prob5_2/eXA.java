package Prob5_2;

public class eXA {

    public void evaluator() {


        Employee emp1 = new Employee("Juan");
        System.out.println("A: " + a2.apply(emp1));



        b2.accept(emp1, "Carlos");
        System.out.println("B: " + a2.apply(emp1));



        System.out.println("C: " + c2.compare("Apple", "Banana"));



        System.out.println("D: " + d2.apply(2, 3));



        Apple apple = new Apple(150.0);
        System.out.println("E: " + e2.apply(apple));



        System.out.println("F: " + f2.apply("123"));



        Employee emp2 = new Employee("Maria");
        System.out.println("G: " + g2.compare(emp1, emp2));
    }

}
