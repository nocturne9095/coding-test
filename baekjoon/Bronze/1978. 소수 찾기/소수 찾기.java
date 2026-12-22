import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine().trim());
        StringTokenizer st = new StringTokenizer(br.readLine());
        
        int primeCount = 0;
        
        for(int k = 0; k < n; k++) {
            int x = Integer.parseInt(st.nextToken());
            
            int divisorCount = 0;
            for (int i = 1; i <= x; i++) {
                if (x % i == 0) {
                    divisorCount++;
                }
            }
            if(divisorCount == 2) {    // 소수는 약수의 개수가 2개뿐
                primeCount++;
            }
        }
        System.out.println(primeCount);
    }
}