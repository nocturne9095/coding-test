import java.util.*;
import java.io.*;

public class Main{
    public static void main(String[] args) throws IOException{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        
        String line = br.readLine();
        StringTokenizer st = new StringTokenizer(line);
        
        System.out.println(st.countTokens());
    }
}