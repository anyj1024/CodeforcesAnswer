package Div2.CFRound1118Div2;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class B1 {
    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

    public static void main(String[] args) throws IOException {
        int t = Integer.parseInt(br.readLine());
//        int t = 1;
        while (t-- > 0) {
            solve();
        }
    }

    private static void solve() throws IOException {
        String[] nm = br.readLine().split(" ");
        int n = Integer.parseInt(nm[0]), m  = Integer.parseInt(nm[1]);
        String[] ns = br.readLine().split(" ");
        int MAX = 2 * m + 2;
        int[] cnt = new int[MAX];
        for (int i = 0; i < n; i++) {
            int num = Integer.parseInt(ns[i]);
            cnt[num]++;
        }

        int[] suffix = new int[MAX];
        suffix[MAX - 1] = cnt[MAX - 1];
        for (int i = MAX - 2; i >= 0; i--) {
            suffix[i] = cnt[i] + suffix[i + 1];
        }

        int ans = 0;
        for (int i = 1; i < MAX / 2; i++) {
            ans = Math.max(ans, suffix[i] + cnt[2 * i]);
        }
        System.out.println(ans);
    }
}