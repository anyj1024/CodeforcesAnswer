package Div1.CFRound562Div1;

import javax.swing.*;
import java.io.*;
import java.util.*;

public class A {
    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

    public static void main(String[] args) throws IOException {
//        int t = Integer.parseInt(br.readLine());
        int t = 1;
        while (t-- > 0) {
            solve();
        }
    }

    private static void solve() throws IOException {
        String[] nm = br.readLine().split(" ");
        int n = Integer.parseInt(nm[0]), m = Integer.parseInt(nm[1]);
        String[] ns = br.readLine().split(" ");
        int[] nums = new int[n];
        for (int i = 0; i < n; i++) {
            nums[i] = Integer.parseInt(ns[i]);
        }

        long left = 0, right = 1l * n * m;
        long ans = right;
        while (left <= right) {
            long mid = left + (right - left) / 2;
            if (check(nums, m, mid)) {
                ans = mid;
                right = mid - 1;
            } else {
                left = mid + 1;
            }
        }
        System.out.println(ans);
    }

    private static boolean check(int[] nums, int m, long k) {
        int prev = 0;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] < prev) {
                if (prev - nums[i] > k) return false;
            } else if (nums[i] + k < m + prev){
                prev = nums[i];
            }
        }
        return true;
    }
}
