public class VariableScope {
    
    public static void tryToModify(int num){
        num+=10;
        System.out.println(num);
    }

    public static void processArray(int[] arry){
        for(int i = 0; i < arry.length; i++){//Runs the length of the array
            arry[i]*=2;//Multiplies each value of the array by 2
        }
        System.out.println(arry);

    }

    public static void demonstrateScope(){
        int x = 100;
        for (int i=0; i<3; i++){
            int y = i*10;//Multiplies the current for loop iteration by 10
            System.out.println(x+" "+y);
        }
        //System.out.println(y) will return an error because y was defined inside a for loop which has its own local scope.
    }
    
    public static void main(String[] args) {
        int number = 5;
        System.out.println("Before method call: " + number);
        tryToModify(number);
        System.out.println("After method call: " + number);
        
        int[] arr = {1, 2, 3, 4, 5};
        System.out.print("Before: ");
        for(int val : arr) System.out.print(val + " ");
        System.out.println();
        
        processArray(arr);
        
        System.out.print("After: ");
        for(int val : arr) System.out.print(val + " ");
        System.out.println();
        
        demonstrateScope();
    }
}
