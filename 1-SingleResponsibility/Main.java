import java.util.*;
public class Main {
    
    public static void main(String[] args) {
        AreaCalculator ar=new AreaCalculator();
        Printer print=new Printer();
        Square sq = new Square(10);
        Circle cr = new Circle(10);
        List<Object> shapes = List.of(sq, cr);
        int sum = ar.sum(shapes);
        System.out.println(print.csv(sum));
        System.out.println(print.json(sum));
    }
}
