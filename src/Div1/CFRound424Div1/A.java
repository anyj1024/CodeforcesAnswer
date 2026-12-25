package Div1.CFRound424Div1;

import java.io.*;
import java.util.*;

public class A {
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
        String[] nkp  = br.readLine().split(" ");
        int n = Integer.parseInt(nkp[0]), k = Integer.parseInt(nkp[1]), p =  Integer.parseInt(nkp[2]);
        String[] ns =  br.readLine().split(" "), ks =  br.readLine().split(" ");
        Long[] nums1 = new Long[n], nums2 = new Long[ks.length];
        for (int i = 0; i < ns.length; i++) nums1[i] = Long.parseLong(ns[i]);
        for (int i = 0; i < ks.length; i++) nums2[i] = Long.parseLong(ks[i]);

        Arrays.sort(nums1);
        Arrays.sort(nums2);

        long ans = Long.MAX_VALUE / 2;
        int left = 0, right = 0;
        while (right < k) {
            if (right - left + 1 == n) {
                long cur = 0;
                for (int i = 0; i < n; i++) {
                    cur = Math.max(cur, Math.abs(nums1[i] - nums2[i + left]) + Math.abs(nums2[i + left] - p));
                }
                ans = Math.min(ans, cur);
                left++;
            }
            right++;
        }

        System.out.println(ans);
    }
}
