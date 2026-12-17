import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine().trim());
        
        int count = 0;
        for (int i = 0; i < n; i++) {
            String word = br.readLine().trim();
            if(isGroupWord(word)) {
                count++;
            }
        }
        System.out.println(count);
    }
    
    // 그룹(덩어리) 단어면  true, 아니면 false
    static boolean isGroupWord(String word) {
        
       // 1단계 : 연속된 같은 글자를 하나로 압축
        StringBuilder sb = new StringBuilder();
        for(int k = 0; k < word.length(); k++) {
            if (k == 0 || word.charAt(k) != word.charAt(k - 1)) {
                sb.append(word.charAt(k));
            } else {
                // 앞 글자와 같음 -> 버림
            }
        }
        String compressed = sb.toString();    // 예 : "aabbaa" -> "aba"
        
        // 2단계 : 압축된 문자열에 같은 글자가 두 번 나오는지 확인
        boolean[] seen = new boolean[26];
        for (int k = 0; k < compressed.length(); k++) {
            char c = compressed.charAt(k);
            if(seen[c - 'a']) {
                return false;        // 이미 본 글자 -> 메서드 끝, false를 돌려줌
            } else {
                // 처음 보는 글자 -> 아무것도 안 돌려줌, 그냥 아래로 내려감.
            }
            seen[c - 'a'] = true;     // 처음 보는 글자니까 "봤음" 표시
        }
        return true;                   // 중복 없이 끝까지 왔음 -> 그룹(덩어리) 단어
    }
}