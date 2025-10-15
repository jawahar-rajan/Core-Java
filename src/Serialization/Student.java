package Serialization;

import java.io.Serializable;

public class Student implements Serializable {
    private int sId;
    private String sName;
    transient int tempValue;
    public static String address;

    public void display(){
        System.out.println("Hi");
    }
    public Student(int sId, String sName){
        this.sId=sId;
        this.sName=sName;
    }

    @Override
    public String toString() {
        return "Student{" +
                "sId=" + sId +
                ", sName='" + sName + '\'' +
                ", tempValue=" + tempValue + " , address: " + address +
                '}';
    }
}
