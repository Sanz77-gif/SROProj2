abstract class Employee {
    String name;
    double salary;
    Employee(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }
    abstract void work();
    abstract void introduce();
}
class Developer extends Employee {
    String programmingLanguage;

    Developer(String name, double salary, String programmingLanguage) {
        super(name, salary);
        this.programmingLanguage = programmingLanguage;
    }
    void work() {
        System.out.println(name + " пишет код на " + programmingLanguage);
    }
    void introduce() {
        System.out.println("Программист " + name + ", зарплата " + salary);
    }
}
class Manager extends Employee {
    int teamSize;
    Manager(String name, double salary, int teamSize) {
        super(name, salary);
        this.teamSize = teamSize;
    }
    void work() {
        System.out.println(name + " руководит " + teamSize + " людьми");
    }
    void introduce() {
        System.out.println("Менеджер " + name + ", зарплата " + salary);
    }
}
public class Main {
    public static void main(String[] args) {
        Employee e1 = new Developer("Санжар", 100000, "Java");
        Employee e2 = new Developer("Алина", 90000, "Python");
        Employee e3 = new Manager("Ержан", 150000, 4);
        Employee[] arr = {e1, e2, e3};
        for (int i = 0; i < arr.length; i++) {
            arr[i].introduce();
            arr[i].work();
            System.out.println();
        }
    }
}
