// This class is useful for calculating area.
// So I can;t create methods to display sum in different formats like csv, json, etc..
//Inorder to implement it, I need to create a seperate class

import java.util.*;
public class AreaCalculator {
    public int sum(List<Object> shapes){
        int sum=0;
        for(int i=0;i<shapes.size();i++){
            Object shape = shapes.get(i);
            if(shape instanceof Circle){
                sum+= Math.PI * Math.pow(((Circle)shape).getRadius(),2);
            }
            if(shape instanceof Square){
                sum+= Math.pow(((Square)shape).getLength(),2);
            }
        }
        return sum;
    }

//Adding these methods here would break single repsonsibility principle.
    // public String csv(int sum){
    //     return "Sum,%s".formatted(sum);
    // }
    
    // public String json(int sum){
    //     return "{Sum: %s}".formatted(sum);
    // }
}
