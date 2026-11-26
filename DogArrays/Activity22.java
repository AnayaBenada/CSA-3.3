/**
 * 3.3 Activity 22
 * Now I know my neighbor's dogs' names. The array declaration
 * (new Dog[2]) stays the same; I create each Dog with the no-arg
 * constructor, then give it a name with setName.
 */
public class Activity22 {
    public static void main(String[] args) {
        Dog[] myDogs = {new Dog("Bella"), new Dog("Max"), new Dog("Luna")};
        Dog[] neighborsDogs = new Dog[2];

        System.out.println("My dogs:");
        System.out.println(myDogs[0].getName());
        System.out.println(myDogs[1].getName());
        System.out.println(myDogs[2].getName());

        neighborsDogs[0] = new Dog();
        neighborsDogs[0].setName("Rocky");
        neighborsDogs[1] = new Dog();
        neighborsDogs[1].setName("Daisy");

        System.out.println("Neighbor's dogs:");
        System.out.println(neighborsDogs[0].getName());
        System.out.println(neighborsDogs[1].getName());
    }
}
