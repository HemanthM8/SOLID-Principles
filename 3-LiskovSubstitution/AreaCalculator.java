/*This class is useful for calculating area.
So, in this example, I have only 2 shapes, But there are may shapes available.
On adding each shape, I can't go on adding new if statemnts. So, it violates open/closed principle.
So to do this, we need to implement an inteface.
*/
import java.util.*;
public class AreaCalculator {
    public int sum(List<Shape> shapes){
        int sum=0;
        for(int i=0;i<shapes.size();i++){
           sum += shapes.get(i).area();
        
        }
        return sum;
    }
}
