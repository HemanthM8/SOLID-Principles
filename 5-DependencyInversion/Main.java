import java.util.List;
public class Main {
    public static void main(String[] args) {
        Printer print=new Printer(new AreaCalculator());
        Square sq = new Square(10);
        Circle cr = new Circle(10);
        Cube cb=new Cube(10);
        List<Shape> shapes = List.of(cb,sq, cr);
        System.out.println(print.csv(shapes));
        System.out.println(print.json(shapes));
    }
}
