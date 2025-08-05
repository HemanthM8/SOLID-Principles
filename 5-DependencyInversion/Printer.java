import java.util.List;

public class Printer {
    private final IAreaCalculator ar;
    Printer(IAreaCalculator ar){
        this.ar=ar;
    }

    public String csv(List<Shape> shapes){
        return "Sum,%s".formatted(ar.sum(shapes));
    }
    
    public String json(List<Shape> shapes){
        return "{Sum: %s}".formatted(ar.sum(shapes));
    }
}
