package week4;

public class Main {
    public static void main(String[] args) {
        Grandfather grandfather = new Grandfather();
        Grandfather.Father father = grandfather.new Father();
        Grandfather.Father.Son son = father.new Son();

        System.out.println("Grandfather");
        System.out.println("Father");
        System.out.println("Son");
    }
}
