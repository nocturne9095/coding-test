import java.io.*;
import java.util.*;

public class Main{
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        
        String n = st.nextToken();
        int x = Integer.parseInt(st.nextToken());
        
        long result = 0;
        long power = 1;
        
        for(int i = n.length() - 1; i >= 0; i--) {
            char c = n.charAt(i);
            int digit;
            
            if(c >= '0' && c <= '9') {
                digit = c - '0';
            } else {
                digit = c - 'A' + 10;
            }
            result += digit * power;
            power *= x;
        }
        
        System.out.println(result);
    }
}