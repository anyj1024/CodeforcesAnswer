package Div2.CFRound218Div2;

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
        char[] cs = br.readLine().toCharArray();
        String[] cbsc = br.readLine().split(" ");
        int[] cnts = {Integer.parseInt(cbsc[0]), Integer.parseInt(cbsc[1]), Integer.parseInt(cbsc[2])};
        String[] pbsc = br.readLine().split(" ");
        int[] pris = {Integer.parseInt(pbsc[0]), Integer.parseInt(pbsc[1]), Integer.parseInt(pbsc[2])};
        long cur = Long.parseLong(br.readLine());
        int[] needs = new  int[3];
        for (char ch : cs) {
            if (ch == 'B') needs[0]++;
            if (ch == 'S') needs[1]++;
            if (ch == 'C') needs[2]++;
        }

        long left = 0, right = cur + Math.max(cnts[0], Math.max(cnts[1], cnts[2]));
        long ans = 0;
        while (left <= right) {
            long mid = left + (right - left) / 2;
            if (check(needs, cnts, pris, mid, cur)) {
                ans = mid;
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        System.out.println(ans);
    }

    private static boolean check(int[] needs, int[] cnts, int[] pris, long mid, long sum) {
        long na = mid * needs[0] - cnts[0], nb = mid * needs[1] - cnts[1], nc = mid * needs[2] - cnts[2];
        long needMoney = Math.max(0, na * pris[0]) + Math.max(0, nb * pris[1]) + Math.max(0, nc * pris[2]);
        return needMoney <= sum;
    }
}
