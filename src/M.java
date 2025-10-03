abstract class Employee2 {
    String name;
    double salary;
    Employee2(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }
    abstract void work();
    abstract void introduce();
}
interface Reportable2 {
    void generateReport();
}
interface Trainable2 {
    void attendTraining();
}
class Developer2 extends Employee2 implements Trainable2 {
    String programmingLanguage;
    Developer2(String name, double salary, String programmingLanguage) {
        super(name, salary);
        this.programmingLanguage = programmingLanguage;
    }
    void work() {
        System.out.println(name + " пишет код на " + programmingLanguage);
    }
    void introduce() {
        System.out.println("Программист " + name + ", зарплата " + salary);
    }
    public void attendTraining() {
        System.out.println(name + " проходит обучение по " + programmingLanguage);
    }
}
class Manager2 extends Employee2 implements Reportable2 {
    int teamSize;
    Manager2(String name, double salary, int teamSize) {
        super(name, salary);
        this.teamSize = teamSize;
    }
    void work() {
        System.out.println(name + " руководит " + teamSize + " людьми");
    }
    void introduce() {
        System.out.println("Менеджер " + name + ", зарплата " + salary);
    }
    public void generateReport() {
        System.out.println(name + " составляет отчёт по работе команды");
    }
}
public class M {
    public static void main(String[] args) {
        Developer2 d1 = new Developer2("Санжар", 100000, "Java");
        Manager2 m1 = new Manager2("Айгүл", 150000, 5);
        d1.introduce();
        d1.work();
        d1.attendTraining();

        System.out.println();

        m1.introduce();
        m1.work();
        m1.generateReport();
    }
}
