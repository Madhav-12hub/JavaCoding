package demoeclipse;


class Employee {

    String name = "Madhav";

}

public class OutofScopeGC {

    static void display() {

        Employee e1 = new Employee();

        System.out.println(e1.name);

    }

    public static void main(String[] args) {

        display();

    }
}
