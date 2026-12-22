import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int m = Integer.parseInt(br.readLine());
        int n = Integer.parseInt(br.readLine());
        
        int sum = 0;
        int min = -1;    // 소수가 없다면 -1 출력(문제 제시)
        
        for (int x = m; x <= n; x++) {
            if (isPrime(x)) {
                sum += x;
                if (min == -1) {
                    min = x;
                }
            } 
        }
        
        if (min == -1) {
            System.out.println(-1);
        } else {
            System.out.println(sum);
            System.out.println(min);
        }
    }
        
        
     static boolean isPrime(int x) {
         if (x < 2) {            // 0, 1은 소수가 아님
             return false;
         } 
         for (int i = 2; (i * i) <= x; i++) {     // i * i : 소수
             if (x % i == 0) {
                 return false;
             }
         }
         return true;
    }
}