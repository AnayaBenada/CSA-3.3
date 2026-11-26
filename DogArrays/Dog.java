/**
 * Dog class from lesson 1.2, updated for lesson 3.3:
 * - adds a no-arg constructor
 * - adds setName(String n)
 */
public class Dog {
    private String name;

    // no-arg constructor
    public Dog() {
        name = "unknown";
    }

    public Dog(String n) {
        name = n;
    }

    public void setName(String n) {
        name = n;
    }

    public String getName() {
        return name;
    }

    public void sit(int seconds) {
        System.out.println(name + " sits for " + seconds + " seconds.");
    }

    public void bark() {
        System.out.println(name + " says Woof!");
    }
}
