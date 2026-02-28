package ExceptionHandling;

public class InvalidAgeException extends Exception{
    InvalidAgeException (String msg){
        super(msg);
    }
}
class Driver5{
    static void vote(int age) throws InvalidAgeException{
        if(age<18){
            throw new InvalidAgeException("Age must be over 18");
        }
        System.out.println("You can vote!");
    }
    public static void main() throws Exception{
        vote(25);

    }
}