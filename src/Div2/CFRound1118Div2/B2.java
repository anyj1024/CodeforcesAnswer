package Div2.CFRound1118Div2;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class B2 {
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
        int n = Integer.parseInt(nm[0]), m = Integer.parseInt(nm[1]);
        String[] ns =  br.readLine().split(" ");

        int[] cnt = new int[m + 1];
        long total = 0l;
        for (int i = 0; i < n; i++) {
            int len = Integer.parseInt(ns[i]);
            total = total + len;
            cnt[len]++;
        }

        int[] suffix = new int[m + 2];
        for (int i = m; i >= 1; i--) {
            suffix[i] = suffix[i + 1] + cnt[i];
        }

        long[] base = new long[m + 1];
        long[] ans = new long[m + 1];
        int prevP = 1, p = 2;
        for (int i = 1; i <= m; i++) {
            if (p >= m) {
                for (int j = i; j <= m; j++) {
                    ans[j] = total;
                }
                break;
            }
            long best = 0;
            for (int j = 1; j <= m; j++) {
                int maxQ = m / j, right = Math.min(p - 1, maxQ);
                for (int k = prevP; k <= right; k++) {
                    base[j] += suffix[k * j];
                }
                long cur = base[j], target = 1l * p * j;
                if (target <= m) {
                    cur += cnt[(int) target];
                }
                best = Math.max(best, cur);
            }
            ans[i] =  best;
            prevP = p;
            p *= 2;
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 1; i <= m; i++) {
            sb.append(ans[i]).append(" ");
        }
        System.out.println(sb.toString());
    }
}
