import java.io.*;
import java.util.Arrays;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String s = br.readLine();
        
        int[] pos = new int[26];
        Arrays.fill(pos, -1);
        
        for (int i = 0; i < s.length(); i++) {
            int idx = s.charAt(i) - 'a';
            if (pos[idx] == -1) {
                pos[idx] = i;
            }
        }
        
        StringBuilder sb = new StringBuilder();
        for(int j = 0; j < 26; j++) {
            if(j > 0) {
                sb.append(' ');
            }
            sb.append(pos[j]);
        }
        System.out.println(sb);
    }
}