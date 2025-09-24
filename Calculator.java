public class Calculator {

    public static int multiply(int num1, int num2){
        return num1*num2;
    }

    public static int multiply(int num1, int num2, int num3){
        return num1*num2*num3;
    }

    public static double multiply(double num1, double num2){
        return num1*num2;
    }

    public static String multiply(int num, String msg){
        String finalstring = "";
        for(int i=1; i <= num;i++){ //Will run the amount of times that the user specifid.
            finalstring+=msg;//Adds msg to finalstring
        }
        return finalstring;
    }
    
    public static void main(String[] args) {
        // Test all your overloaded methods
        System.out.println("Two ints: " + multiply(5, 3));
        System.out.println("Three ints: " + multiply(5, 3, 2));
        System.out.println("Two doubles: " + multiply(5.5, 3.2));
        System.out.println("Int and string: " + multiply(3, "Hi!"));
    }
}
