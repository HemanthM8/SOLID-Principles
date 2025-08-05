public class Printer {
    public String csv(int sum){
        return "Sum,%s".formatted(sum);
    }
    
    public String json(int sum){
        return "{Sum: %s}".formatted(sum);
    }
}
