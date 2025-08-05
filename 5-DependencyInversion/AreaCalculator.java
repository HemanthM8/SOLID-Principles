/*
So, If I change Area Calculator code, I need to make changes to all the dependencies which can be a hectic task.
SO, To manage this, we need to make the dependencies depend on abstraction and it can be done by using interface.
*/
import java.util.List;
public class AreaCalculator implements IAreaCalculator {
    public int sum(List<Shape> shapes){
        int sum=0;
        for(int i=0;i<shapes.size();i++){
           sum += shapes.get(i).area();
        
        }
        return sum;
    }
}
