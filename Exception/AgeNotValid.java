package Exception;

public class AgeNotValid extends Exception{
    
    public AgeNotValid(String message){
        super(message);
    }
    @Override
    public String getMessage() {
       
        return "AgeNotValid Exeption Age<18";
    }
  
}

class CustomException {
    void checkAge(int age) throws AgeNotValid{
        if(age<18){
            throw new AgeNotValid("Age is not valid to vote");
        }
        else{
            System.out.println("You are eligible to vote");
        }
    }
    public static void main(String[] args) {
        CustomException c = new CustomException();
        try{
            c.checkAge(15);
        }
        catch(AgeNotValid e){
            System.out.println("Exception " + e.getMessage() + e.getCause());
        }
}
}
