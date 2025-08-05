/*
 So, consider I create a class Noshape that implements Shape. Since it is not a shape, it's area cannot be calculated.
 So, we can't substitute parent or superclass inplace of other class.
 */
import java.util.*;
public class Main {
    public static void main(String[] args) {
        AreaCalculator ar=new AreaCalculator();
        Printer print=new Printer();
        Square sq = new Square(10);
        Circle cr = new Circle(10);
        NoShape ns=new NoShape();
        List<Shape> shapes = List.of(ns,sq, cr);
        int sum = ar.sum(shapes);
        System.out.println(print.csv(sum));
        System.out.println(print.json(sum));
    }
}
