package Div1Div2.CFGlobalRound17Div1Div2;

import java.io.*;
import java.util.*;

public class C {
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
       int[] nums1 = new int[n],  nums2 = new int[n];
       for (int i = 0; i < n; i++) {
           String[] ab = br.readLine().split(" ");
            nums1[i] = Integer.parseInt(ab[0]);
            nums2[i] = Integer.parseInt(ab[1]);
       }

       int left = 1, right = n;
       int ans = 1;
       while (left <= right) {
           int mid = left + (right - left) / 2;
           if (check(nums1, nums2, mid)) {
               ans = mid;
               left = mid + 1;
           } else {
               right = mid - 1;
           }
       }
       System.out.println(ans);
    }

    private static boolean check(int[] nums1, int[] nums2, int k) {
        int cnt = 0;
        for (int i = 0; i < nums1.length && cnt < k; i++) {
            if (cnt <= nums2[i] && nums1[i] >= k - cnt - 1) {
                cnt++;
            }
        }
        return cnt >= k;
    }
}
