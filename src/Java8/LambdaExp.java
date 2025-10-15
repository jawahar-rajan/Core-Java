package Java8;

import org.w3c.dom.ls.LSOutput;

public class LambdaExp {
    //Anonymous function with no name no return type no access modifiers
    //used to implement functional interface
    static void main() {
        Thread t1 = new Thread(new Task());
        Thread t2 = new Thread(()->{
            System.out.println("runnable");
        });
        MathOperation sum = (a,b) -> a+b;
        MathOperation subtract = (a,b)->a-b;
        System.out.println(sum.operate(1,2));
        System.out.println(subtract.operate(3,1));
    }
    static class Task implements Runnable{
        public void run(){
            System.out.println("runnable");
        }
    }
    interface MathOperation{
        int operate(int a, int b);
    }
}

