
    package ExceptionHandling;

    public class InvalidMarksException extends Exception{
        InvalidMarksException (String msg){
            super(msg);
        }
    }
    class Driverr8{
        static void marks(int marks) throws ExceptionHandling.InvalidMarksException {
            if(marks<75){
                throw new ExceptionHandling.InvalidMarksException("Marks must be over 75");
            }
            System.out.println("First class");
        }
        public static void main() throws Exception{
            try {
                marks(90);
            }catch(InvalidMarksException e){
                System.out.println(e.getMessage());

        }
    }
}
