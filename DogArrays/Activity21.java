/**
 * 3.3 Activity 21
 * Display the names of all my dogs using a Dog method (getName),
 * called on each array element with dot notation.
 */
public class Activity21 {
    public static void main(String[] args) {
        Dog[] myDogs = {new Dog("Bella"), new Dog("Max"), new Dog("Luna")};
        Dog[] neighborsDogs = new Dog[2];

        System.out.println("My dogs:");
        System.out.println(myDogs[0].getName());
        System.out.println(myDogs[1].getName());
        System.out.println(myDogs[2].getName());
    }
}
