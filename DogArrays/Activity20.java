/**
 * 3.3 Activity 20
 * I know my three dogs' names -> initializer list.
 * I don't know my neighbor's two dogs' names -> new Dog[2].
 *
 * Q: What value is in each element of neighborsDogs?
 * A: null. A new array of objects fills every element with null,
 *    because no Dog objects have been created yet.
 */
public class Activity20 {
    public static void main(String[] args) {
        Dog[] myDogs = {new Dog("Bella"), new Dog("Max"), new Dog("Luna")};
        Dog[] neighborsDogs = new Dog[2];

        System.out.println("neighborsDogs[0] = " + neighborsDogs[0]);
        System.out.println("neighborsDogs[1] = " + neighborsDogs[1]);
    }
}
