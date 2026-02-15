public class Person {
    String fullName;
    double age;

    public Person() {
        // Пустой конструктор
    }

    public Person(String fullName, double age){
        this.fullName = fullName;
        this.age = age;
    }

    public void move(){
        System.out.println(fullName + " идет");
    }
    public void talk() {
        System.out.println(fullName + " говорит");
    }
}
