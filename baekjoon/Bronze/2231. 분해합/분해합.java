import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine());
        
        int answer = 0;
        
        for (int m = 1; m < n; m++) {
            int sum = m;
            int temp = m;
            
            while (temp > 0) {
                sum += temp % 10;
                temp /= 10;
            }
            
            if(sum == n) {
                answer = m;
                break;
            }
        }
        System.out.println(answer);
    }
}