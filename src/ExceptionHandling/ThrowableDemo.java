package ExceptionHandling;

public class ThrowableDemo {
    static void function()throws Throwable {
        throw new Throwable("something went wrong");
    }

    public static void main() {
        try {
            function();
        }catch(Throwable t){
            System.out.println(t.getMessage());
        }
    }
}
/* Alllowed:
throw new Exception("Message");
throw newRunTimeException("Message");
throw new Throwable("Message");

not allowed:
throw new string;
throw new Integer;
 */