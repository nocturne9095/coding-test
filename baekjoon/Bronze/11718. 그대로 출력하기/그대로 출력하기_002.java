import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();
        
        String line = br.readLine();
        while(line != null) {
            sb.append(line).append('\n');
            line = br.readLine();
        }
        System.out.print(sb);
    }
}