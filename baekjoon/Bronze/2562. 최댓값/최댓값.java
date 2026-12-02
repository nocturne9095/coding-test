import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        
        int max = Integer.MIN_VALUE;
        int pos = 0;
        
        for (int i = 0; i < 9; i++) {
            int a = Integer.parseInt(br.readLine().trim());
            if(a > max) {
                max = a;
                pos = i + 1;
            }
        }
        System.out.println(max);
        System.out.println(pos);
    }
}