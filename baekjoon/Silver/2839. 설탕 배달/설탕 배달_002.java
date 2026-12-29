import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine());
        
        int best = Integer.MAX_VALUE;
        for(int i = 0; i <= n / 5; i++) {
            for (int j = 0; j <= n / 3; j++) {
                if(5 * i + 3 * j == n) {
                    best = Math.min(best, i + j);
                }
            }
        }
        System.out.println(best == Integer.MAX_VALUE ? -1 : best);
    }
}