package Serialization;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;

public class SerializationClass {
    //Converting object to byte stream
    //ObjectOutputStream class contains writeObject method for serializing an object
    //To make a class serializable in Java, it must: Implement the java.io.Serializable interface
    //(It’s a marker interface — no methods inside, it just tells the JVM that the object can be serialized.)
    //use the object whenever we want
    //Fields marked as transient are not serialized.
    //Static fields are not serialized (they belong to the class, not the instance).
    //If a superclass is not Serializable, its fields won’t be serialized automatically.
    static void main() {
        Student s1 = new Student(1,"Jawahar");
        s1.tempValue=2;
        Student.address ="Bangalore";
        String fileName= "C:\\Jawahar\\learning materials\\Files\\Serialization.txt";
        try {
            FileOutputStream fileOut = new FileOutputStream(fileName);
            ObjectOutputStream out = new ObjectOutputStream(fileOut);
            out.writeObject(s1);
            out.close();
            fileOut.close();
            System.out.println("Object has been serialized");
        } catch (IOException e) {
            e.printStackTrace();
        }

    }
}
