import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        
        int n = Integer.parseInt(st.nextToken());
        int b = Integer.parseInt(st.nextToken());
        
        StringBuilder sb = new StringBuilder();
        
        while (n > 0) {
            int r = n % b;
            char c;
            
            if (r < 10) {
                c = (char)('0' + r);
            } else {
                c = (char)('A' + r - 10);
            }
            
            sb.append(c);
            n /= b;
        }
        
        System.out.println(sb.reverse());
    }
}