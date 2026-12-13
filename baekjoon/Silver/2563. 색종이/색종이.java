import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine());
        
        boolean[][] paper = new boolean[100][100];
        int area = 0;
        
        for (int k = 0; k < n; k++) {
            StringTokenizer st = new StringTokenizer(br.readLine());
            int x = Integer.parseInt(st.nextToken());
            int y = Integer.parseInt(st.nextToken());
            
            for (int i = x; i < x + 10; i++) {
                for (int j = y; j < y + 10; j++) {
                    if(!paper[i][j]) {
                        paper[i][j] = true;
                        area++;
                    }
                }
            }
        }
          System.out.println(area);
    }
}