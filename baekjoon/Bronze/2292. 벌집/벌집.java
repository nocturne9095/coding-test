import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine());
        
        int count = 1;
        int max =1;
        
        while (n > max) {
            max += 6 * count;
            count++;
        }
        System.out.println(count);
    }
}