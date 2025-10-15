package Serialization;
import java.io.*;
public class DeserializationClass {
    //convert byteStream to object.
    //object input stream class contains readObject method for deserializing an object
    static void main() {
        String fileName= "C:\\Jawahar\\learning materials\\Files\\Serialization.txt";
        try {
            FileInputStream fileIn = new FileInputStream(fileName);
            ObjectInputStream in = new ObjectInputStream(fileIn);
            Student s = (Student) in.readObject();
            in.close();
            fileIn.close();

            System.out.println("Object has been deserialized");
            System.out.println(s);
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
        }
    }
}
