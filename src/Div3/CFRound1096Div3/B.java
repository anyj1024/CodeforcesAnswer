package Div3.CFRound1096Div3;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class B {
    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

    public static void main(String[] args) throws IOException {
        int t = Integer.parseInt(br.readLine());
//        int t = 1;
        while (t-- > 0) {
            solve();
        }
    }

    private static void solve() throws IOException {
        int n = Integer.parseInt(br.readLine());
        char[] cs =  br.readLine().toCharArray();
        int count1 = 0, count2 = 0;
        for (char c : cs) {
            if (c == '(') {
                count1++;
            } else if (c == ')') {
                count2++;
            }
        }
        System.out.println(count1 == count2 ? "YES" : "NO");
    }
}