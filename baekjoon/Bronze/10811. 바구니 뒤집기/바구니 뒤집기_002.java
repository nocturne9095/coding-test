import java.util.*;
import java.io.*;

public class Main {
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
            
            int half = (j - i + 1) / 2;
            for (int k = 0; k < half; k++) {
                int temp = basket[i + k];
                basket [i + k] = basket [j - k];
                basket [j - k] = temp;
            }
        }
        
        StringBuilder sb = new StringBuilder();
        for (int c = 1; c <= n; c++) {
            sb.append(basket[c]).append(' ');
        }
        System.out.println(sb);
    }
}