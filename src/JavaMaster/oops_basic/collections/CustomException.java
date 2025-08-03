package JavaMaster.oops_basic.collections;



class InvalidAgeException extends Exception{
    public InvalidAgeException(String message){
        super(message);
    }
}
class UserRegistration{
    public void registerUser(String name, int age)throws InvalidAgeException{
        if(age<18)
        {
            throw new InvalidAgeException("User must be 18 year old.");
        }
        else{
            System.out.println(name+"registerd Successfully");
        }
    }
}
public class CustomException {
    public static void main(String[] args) {
        UserRegistration ur =new UserRegistration();

        try{
            ur.registerUser("Rahul",16);
        } catch (InvalidAgeException e) {
            System.out.println("Registration Failed : "+ e.getMessage());
        }
    }
}
