public class MathHelper {
    
    public static int calculateSum(int num1,int num2){
        return num1 + num2;
    }

    public static int findMin(int num1, int num2){
        if (num1 > num2){ //Checks that num2 is smaller
            return num2;
        }else{ //If it's not
            return num1;
        }
    }

    public static void printResult(int num){
        System.out.println("The result is: "+num);
    }
    
    public static void main(String[] args) {
        // Test your methods here
        int sum = calculateSum(15, 25);
        int min = findMin(10, 20);
        printResult(sum);
        printResult(min);
    }
}

