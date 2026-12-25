package Div2.EduRound118Div2;

import java.io.*;
import java.util.*;

public class C {
    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    static final int MOD = 1_000_000_007;

    public static void main(String[] args) throws IOException {
        int t = Integer.parseInt(br.readLine());
//        int t = 1;
        while (t-- > 0) {
            solve();
        }
    }

    private static void solve() throws IOException {
       String[] nh  = br.readLine().split(" ");
       int n = Integer.parseInt(nh[0]);
       long h = Long.parseLong(nh[1]);
       String[] ns  = br.readLine().split(" ");
       int[] nums = new int[n];
       for (int i = 0; i < n; i++) {
           nums[i] = Integer.parseInt(ns[i]);
       }

       long left = 1, right = h;
       long ans = h;
       while (left <= right) {
           long mid = left + (right - left) / 2;
           if (check(nums, mid, h)) {
               ans = mid;
               right = mid - 1;
           } else {
               left = mid + 1;
           }
       }
       System.out.println(ans);
    }

    private static boolean check(int[] nums, long k, long h) {
        long cur = k;
        for (int i = 1; i < nums.length; i++) {
            cur += Math.min(nums[i] - nums[i - 1], k);
        }
        return cur >= h;
    }
}
