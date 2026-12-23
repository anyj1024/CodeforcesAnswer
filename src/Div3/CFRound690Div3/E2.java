package Div3.CFRound690Div3;

import java.io.*;
import java.util.*;

public class E2 {
    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static final int MOD = 1_000_000_007;
    static final int N = 200000;
    static long[] fac =  new long[N + 1];
    static long[] invFac = new long[N + 1];

    public static void main(String[] args) throws IOException {
        int t = Integer.parseInt(br.readLine());
        init();
//        int t = 1;
        while (t-- > 0) {
            solve();
        }
    }

    private static void solve() throws IOException {
        String[] nmk =  br.readLine().split(" ");
        int n = Integer.parseInt(nmk[0]), m = Integer.parseInt(nmk[1]), k =  Integer.parseInt(nmk[2]);
        String[] ns =  br.readLine().split(" ");
        Integer[] nums = new Integer[n];
        for (int i = 0; i < n; i++) {
            nums[i] = Integer.parseInt(ns[i]);
        }

        Arrays.sort(nums);
        int left = 0, right = 0;
        long ans = 0;
        while (right < n) {
            while (nums[right] - nums[left] > k) {
                left++;
            }
            ans = (ans + getCombination(right - left, m - 1)) % MOD;
            right++;
        }
        System.out.println(ans);
    }

    private static long getCombination(int n, int m) {
        if (m < 0 || m > n) return 0;
        return fac[n] * invFac[m] % MOD * invFac[n - m] % MOD;
    }

    private static long quickPow(long a, long b) {
        if (b == 0) return 1;
        long nextPow = quickPow(a, b / 2);
        return (b & 1) == 0 ? nextPow * nextPow % MOD : nextPow * nextPow % MOD * a % MOD;
    }

    private static void init() throws IOException {
        fac[0] = 1;
        for (int i = 1; i <= N; i++) {
            fac[i] = fac[i - 1] * i % MOD;
        }
        invFac[N] = quickPow(fac[N], MOD - 2);
        for (int i = N - 1; i >= 0; i--) {
            invFac[i] = invFac[i + 1] * (i + 1) % MOD;
        }
    }
}
