package ExceptionHandling;
import java.io.IOException;
public class CheckException {
   static void readFile() throws IOException{            //For all Exceptions use throws
        throw new IOException("file not found");
    }
    static void display() throws IOException{
        readFile();
    }
    static void show() throws IOException {
        display();
    }
    public static void main() {
        try{
            display();
        }catch(IOException e){
            System.out.println(e.getMessage());
        }
    }
}
