import java.io.*;

public class Main{
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine().trim());
        
        int count = 0;
        
        for(int i = 0; i < n; i++) {
            String word = br.readLine().trim();
            if(isGroupWord(word)) {
                count++;
            }
        }
        System.out.println(count);
    }
    
    // 그룹(덩어리) 단어이면 true, 아니면 false
    static boolean isGroupWord(String word) {
        boolean[] seen = new boolean[26];
        
        for(int k = 0; k < word.length(); k++) {
            char c = word.charAt(k);
            
            if(k > 0 && c == word.charAt(k- 1)) {
                // 앞 글자와 같으므로, 덩어리 (통과)
            } else if (seen[c - 'a']) {
                return false;
            } else {
                seen[c - 'a'] = true;
            }
        }
        return true;
    }
}