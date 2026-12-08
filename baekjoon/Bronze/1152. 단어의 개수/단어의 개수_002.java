import java.util.*;
import java.io.*;

public class Main{
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        
        String line = br.readLine();
        int count = 0;
        
        for (int i = 0; i < line.length(); i++) {
            char c = line.charAt(i);
            if (c != ' ' && (i == 0 || line.charAt(i - 1) == ' ')) {
                count++;
            }
        }
        System.out.println(count);
   
    }
}