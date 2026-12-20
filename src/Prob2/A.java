package Prob2;

public class A {
    public int compare(Employee e1, Employee e2) {
        int nameComp = e1.getName().compareTo(e2.getName());
        if (nameComp != 0) {
            return nameComp;
        }
        return Integer.compare(e1.getSalary(), e2.getSalary());
    }
}
