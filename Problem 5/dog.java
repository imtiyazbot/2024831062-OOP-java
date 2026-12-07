class Dog {

    String name;
    int age;
    String breed;

    Dog(String name, int age, String breed) {
        this.name = name;
        this.age = age;
        this.breed = breed;
    }

    void bark() {
        System.out.println(name + " is barking");
    }

    void spin() {
        System.out.println(name + " is spinning");
    }

    void run() {
        System.out.println(name + " is running");
    }

    void displayInfo() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Breed: " + breed);
    }
}

public class dog {
    public static void main(String[] args) {

        Dog dog1 = new Dog("Tommy", 3, "German Shepherd");

        dog1.displayInfo();

        dog1.bark();
        dog1.spin();
        dog1.run();
    }
}