package Div2.CFRound577Div2;

import javax.swing.*;
import java.io.*;
import java.util.*;

public class C_AC404132941 {
    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

    public static void main(String[] args) throws IOException {
//        int t = Integer.parseInt(br.readLine());
        int t = 1;
        while (t-- > 0) {
            solve();
        }
    }

    private static void solve() throws IOException {
        String[] nk  = br.readLine().split(" ");
        int n = Integer.parseInt(nk[0]);
        long k = Long.parseLong(nk[1]);
        Integer[] nums = new Integer[n];
        String[] ns = br.readLine().split(" ");
        for (int i = 0; i < ns.length; i++) {
            nums[i] = Integer.parseInt(ns[i]);
        }
        Arrays.sort(nums);

        long left = nums[n / 2], right = nums[n / 2] + k;
        long ans = left;
        while (left <= right) {
            long mid = left + (right - left) / 2;
            if (check(nums, k, mid)) {
                ans = mid;
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        System.out.println(ans);
    }

    private static boolean check(Integer[] nums, long k, long target) {
        int n = nums.length;
        long need = 0;
        for (int i = n / 2; i < n && nums[i] <= target; i++) {
            need += target - nums[i];
        }
        return need <= k;
    }
}
