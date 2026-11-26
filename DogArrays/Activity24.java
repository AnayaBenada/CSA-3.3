/**
 * 3.3 Activity 24
 * Fixed: changed new String("Tramp") to new Dog("Tramp").
 *
 * Note: printing a Dog object directly shows something like Dog@1b6d3586
 * because Dog has no toString() method. Calling getName() prints the names.
 */
public class Activity24 {
    public static void main(String[] args) {
        Dog[] friendsDogs = {new Dog("Lady"), new Dog("Tramp")};
        System.out.println(friendsDogs[0] + " and " + friendsDogs[1]);
        System.out.println(friendsDogs[0].getName() + " and " + friendsDogs[1].getName());
    }
}
