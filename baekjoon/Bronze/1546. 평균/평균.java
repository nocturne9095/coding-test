import java.util.*;
import java.io.*;

public class Main{
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine());
        StringTokenizer st = new StringTokenizer(br.readLine());
        
        int sum = 0;
        int max = 0;
        for (int i = 0; i < n; i++) {
            int score = Integer.parseInt(st.nextToken());
            sum += score;
            
            if(score > max) {
                max = score;
            }
        }
        
        double avg = (double) sum * 100 / max / n;
        System.out.println(avg);
    }
}