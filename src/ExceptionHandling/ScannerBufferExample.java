package ExceptionHandling;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.BufferedReader;
import java.util.Scanner;

public class ScannerBufferExample {
    public static void main() throws IOException {
        BufferedReader br= new BufferedReader(new InputStreamReader(System.in));
        System.out.println("Enter a number:");
        String str=br.readLine();
    }
}
