package Exception;

public class TryCatch {
    public static void main(String[] args) {
        
        // printName("Jat-in");

        try{
            int[] arr = new int[5];
            arr[6] = 5;
            int a = 10/0;
            System.out.println(a);
        } catch(ArithmeticException e){
            System.out.println(e.getMessage() +" Enter a valid values ");
        } catch(ArrayIndexOutOfBoundsException ex){
            System.out.println("Using throw");
            throw ex;
        }
        
        finally{
            System.out.println("I am in finally");
        }
    }
    public static void printName(String name) throws IllegalArgumentException {
        if(name.contains("-")){
            throw new IllegalArgumentException("Name contains -");
            

        }
        else{
            System.out.println(name);
        }
    }
}
