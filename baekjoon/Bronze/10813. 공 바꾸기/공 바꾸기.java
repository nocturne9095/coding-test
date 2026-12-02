import java.util.*;
import java.io.*;

public class Main{
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());
        
        int[] basket = new int[n + 1];
        for (int a = 1; a <= n; a++) {
            basket[a] = a;
        }
        
        for (int b = 0; b < m; b++) {
            st = new StringTokenizer(br.readLine());
            int i = Integer.parseInt(st.nextToken());
            int j = Integer.parseInt(st.nextToken());
            
            int temp = basket[i];
            basket[i] = basket[j];
            basket[j] = temp;
        }
        
        StringBuilder sb = new StringBuilder();
        for (int c = 1;  c <= n; c++) {
            sb.append(basket[c]).append(' ');
        }
        System.out.println(sb.toString().trim());
    }
} 