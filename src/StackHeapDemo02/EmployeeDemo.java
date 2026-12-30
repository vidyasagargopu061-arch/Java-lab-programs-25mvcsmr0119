
package StackHeapDemo02;

class Shape {

    double area() {
        return 0;
    }

    @Override
    public String toString() {
        return "Shape";
    }
}

class Circle extends Shape {

    double radius = 5;

    @Override
    double area() {
        return 3.14 * radius * radius;
    }

    @Override
    public String toString() {
        return "Circle";
    }
}

class Rectangle extends Shape {

    double length = 10;
    double width = 5;

    @Override
    double area() {
        return length * width;
    }

    @Override
    public String toString() {
        return "Rectangle";
    }
}

class Triangle extends Shape {

    double base = 10;
    double height = 6;

    @Override
    double area() {
        return 0.5 * base * height;
    }

    @Override
    public String toString() {
        return "Triangle";
    }
}

class Employee {

    int id;
    String name;
    double salary;

    Employee(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    void display() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Salary: " + salary);
        System.out.println("----------------");
    }
}

public class EmployeeDemo {

    public static void main(String[] args) {

        // Employee objects
        Employee e1 = new Employee(1, "Sai", 30000);
        Employee e2 = new Employee(2, "Ravi", 40000);
        Employee e3 = new Employee(3, "Kiran", 50000);

        e1.display();
        e2.display();
        e3.display();

        // Shape objects
        System.out.println("Shape Areas:");

        Shape s1 = new Circle();
        Shape s2 = new Rectangle();
        Shape s3 = new Triangle();

        System.out.println(s1 + " area: " + s1.area());
        System.out.println(s2 + " area: " + s2.area());
        System.out.println(s3 + " area: " + s3.area());
    }
}




