/*
 So, shapes can be 2D or 3D, 2D shapes cant' have volume.
 If I need to calculate volume of a 2D figure. It is not possible right.
 So, by using Interface segregation, we can create an other interface and make it implmemented by 3D figures.
 */
import java.util.*;
public class Main {
    public static void main(String[] args) {
        AreaCalculator ar=new AreaCalculator();
        Printer print=new Printer();
        Square sq = new Square(10);
        Circle cr = new Circle(10);
        Cube cb=new Cube(10);
        List<Shape> shapes = List.of(cb,sq, cr);
        int sum = ar.sum(shapes);
        System.out.println(print.csv(sum));
        System.out.println(print.json(sum));
    }
}
