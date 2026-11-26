# CSA 3.3 – DogArrays

**Notebook:** An array stores multiple values of the same type. The values can be either primitive values or object references.

| Step | Answer |
|---|---|
| 19 | Printing either array won't compile: "variable might not have been initialized." |
| 20 | `myDogs` uses an initializer list (names known); `neighborsDogs = new Dog[2]` (names unknown). Each element of `neighborsDogs` is `null`. |
| 21 | Call `getName()` on each element, e.g. `myDogs[0].getName()`. |
| 22 | `neighborsDogs[i] = new Dog();` then `setName(...)`; declaration unchanged. |
| 23 | Error: incompatible types: String cannot be converted to Dog. An array holds one type only. |
| 24 | Change `new String("Tramp")` to `new Dog("Tramp")`; it compiles and runs. |
