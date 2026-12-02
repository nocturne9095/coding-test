import java.io.*;

public class Main{
    public static void main (String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        
        boolean[] submitted = new boolean[31];
        
        for (int a = 1; a <= 28; a++) {
            int num = Integer.parseInt(br.readLine().trim());
            submitted[num] = true;
        }
        
        for (int b = 1; b <= 30; b++) {
            if(!submitted[b]) {
                System.out.println(b);
            }
        }
        
    }
}