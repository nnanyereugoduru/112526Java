import java.util.function.Supplier;

// goal
// contiuous.display(String,amount)

public class TestBed {
    public static void main(String[] args){
        Continuous.display("hello",12);
        //Continuous.display(average(1,2), 3);
        Continuous.display(Operations.average(new int[]{12,23,43,54,3,4,34,52,452,45,2354,3254,2}), 3);
        Continuous.displayf(() -> Operations.average(1, 2), 3);
    }
    public static double average(int num1, int num2){
        return (num1 + num2) / 2.0;
    }
    public static int RandomNumber(){
        return (int)(Math.random()*100);
    }
}
class Continuous{  
    public static void display(Object value, int amount){
        for (int i =0; i < amount; i++){
            System.out.println(value);
        }
    }
    public static void displayf(Supplier<?> value, int amount){ //method sensitive
        for (int i =0; i < amount; i++){System.out.println(value.get());}
    }
}
class Operations{
    public static double average(int... values){
        int total = 0;
        if (values.length == 0) 
            throw new IllegalArgumentException("No values provided");
        for (int i: values){
            total += i;
        }
        return total/(double)values.length;
    }
}