public class AppTest {
    public static void main (String[] args){
        int a = 130000;
        int b = 225;
        int sum = a + b;

        System.out.println("Testing Java Application");
        System.out.println("Value of a : "+a);
        System.out.println("Value of b : "+b);
        System.out.println("Calculated sum : " + sum);
        
        if (sum ==130225){
        System.out.println("Test Passed");
        }else{
            throw new RuntimeException("Test Failed");
        }
    }
}
