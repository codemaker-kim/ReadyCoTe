package baekjoon;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class b1157 {

    private static final String MANY = "?";

    // '0' = 48
    // 'A' = 65
    // 'a' = 97
    // 알파벳 총 개수는 26개.
    private static final char A = 'A';

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        String word = br.readLine().toUpperCase();
        
        int[] counts = new int[26];

        for (char c : word.toCharArray()) {
            int index = c - A;
            
            counts[index]++;
        }

        // 최댓값, 중복이 있는지?
        boolean isMany = false;
        int maxIndex = 0;

        for (int i = 1; i < counts.length; i++) {
            if (counts[i] > counts[maxIndex]) {
                maxIndex = i;
                isMany = false;
            } else if (counts[i] == counts[maxIndex]) {
                isMany = true;
            }
        }

        System.out.println(isMany ? MANY : (char) (maxIndex + A));
    }
}