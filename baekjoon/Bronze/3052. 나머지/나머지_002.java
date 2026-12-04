import java.io.*;

public class Main{
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        boolean[] seen = new boolean[42];
        int count = 0;
        
        for (int i = 0; i < 10; i++) {
            int n = Integer.parseInt(br.readLine().trim());
            int r = n % 42;
            
            if(!seen[r]) {
                seen[r] = true;
                count++;
            }
        }
        System.out.println(count);
    }
}