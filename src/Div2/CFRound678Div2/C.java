package Div2.CFRound678Div2;

import java.io.*;
import java.util.*;

public class C {
    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static final int MOD = 1_000_000_007;

    public static void main(String[] args) throws IOException {
//        int t = Integer.parseInt(br.readLine());
        int t = 1;
        while (t-- > 0) {
            solve();
        }
    }

    private static void solve() throws IOException {
        String[] nxp = br.readLine().split(" ");
        int n = Integer.parseInt(nxp[0]), x = Integer.parseInt(nxp[1]), p = Integer.parseInt(nxp[2]);

        long ans = 1, leftCount = x - 1, rightCount = n - x;
        long leftCur = 0, rightCur = 0;

        int left = 0, right = n, mid = (left + right) / 2;
        while (left < right) {
            if (mid > p) {
                right = mid;
                rightCur++;
            } else {
                if (mid < p) {
                    leftCur++;
                }
                left = mid + 1;
            }
            mid = (left + right) / 2;
        }

        for (int i = 1; i <= leftCur; i++) ans = (ans * (leftCount - i + 1)) % MOD;
        for (int i = 1; i <= rightCur; i++) ans = (ans * (rightCount - i + 1)) % MOD;
        for (int i = 1; i <= n - 1 - leftCur - rightCur; i++) ans = (ans * i) % MOD;

        System.out.println(ans);
    }
}
