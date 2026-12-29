import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());
        
        String[] board = new String[n];
        for (int i = 0; i < n; i++) {
            board[i] = br.readLine();
        }
        
        int best = 64;
        
        for (int i = 0; i <= n - 8; i++) {
            for (int j = 0; j <= m - 8; j++) {
                int count = 0;
                
                for (int x = 0; x < 8; x++) {
                    for (int y = 0; y < 8; y++) {
                        char expected = (x + y) % 2 == 0 ? 'W' : 'B';
                        
                        if(board[i + x].charAt(j + y) != expected) {
                            count++;
                        }
                    }
                }
                best = Math.min(best, Math.min(count, 64 - count));
            }
        }
        System.out.println(best);
    }
}