import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine());
        
        int INF = 10000;                 // "못 만듦"을 뜻하는 큰 수
        int[] dp = new int[n + 1];       // dp[i] = i kg을 만드는 최소 봉지 수
        Arrays.fill(dp, INF);            // 처음에는 전부 "못 만듦"
        dp[0] = 0;                       // 0kg은 봉지 0개
        
        for (int i = 3; i <= n; i++) {
            // 마지막에 3kg 봉지를 넣은 경우
            dp[i] = Math.min(dp[i], dp[i - 3] + 1);
            
            // 마지막에 5kg 봉지를 넣은 경우
            if(i >= 5) {
                dp[i] = Math.min(dp[i], dp[i - 5] + 1);
            }
        }
        System.out.println(dp[n] >= INF ? -1 : dp[n]);
    }
}