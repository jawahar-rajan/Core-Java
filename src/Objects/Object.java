package Objects;

import java.util.ArrayList;
import java.util.List;

public class Object {
    static void main() {
        //Types of Object
        //1. Class-Based Objects - created from user defined or built in classes
        String name = new String("Java");
        Student s = new Student();

        //2. Immutable Objects = Objects whose state cannot be changed after creation.
        String str = "Hello";

        //3. Mutable Objects = whose state can be changed
        StringBuilder sb = new StringBuilder("Hello");
        sb.append(" World");

        //4. Anonymous Objects = object without reference variable
        new Student().display();

        //5. Wrapper Objects
        int i=10;
        Integer num = Integer.valueOf(i);

        //6. Collection Objects
        List<String> list = new ArrayList<>();

        //7. Array Objects
        int[] num1 = new int[6];

        //8. Serializable Objects
    }
}

