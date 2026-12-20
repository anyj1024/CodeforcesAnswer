package Div3.CFRound725Div3;

import java.io.*;
import java.util.*;

public class C {
    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

    public static void main(String[] args) throws IOException {
        int t  = Integer.parseInt(br.readLine());
//        int t = 1;
        while (t-- > 0) {
            solve();
        }
    }

    private static void solve() throws IOException {
        String[] nlr = br.readLine().split(" ");
        int n = Integer.parseInt(nlr[0]), l = Integer.parseInt(nlr[1]), r = Integer.parseInt(nlr[2]);
        String[] ns = br.readLine().split(" ");
        Integer[] nums = new Integer[n];
        for (int i = 0; i < n; i++) {
            nums[i] = Integer.parseInt(ns[i]);
        }

        Arrays.sort(nums);
        long ans = 0;
        for (int i = 0; i < n - 1; i++) {
            int left = i + 1, right = n - 1;
            int leftIndex = getLeft(nums, left, right, l - nums[i]);
            int rightIndex = getRight(nums, left, right, r - nums[i]);
            if (leftIndex != -1 && rightIndex != -1 && leftIndex <= rightIndex) {
                ans += rightIndex - leftIndex + 1;
            }
        }
        System.out.println(ans);
    }

    private static int getLeft(Integer[] nums, int left, int right, int v) {
        int idx = -1;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (nums[mid] >= v) {
                idx = mid;
                right = mid - 1;
            } else {
                left = mid + 1;
            }
        }
        return idx;
    }

    private static int getRight(Integer[] nums, int left, int right, int v) {
        int idx = -1;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (nums[mid] <= v) {
                idx = mid;
                left = mid + 1;
            } else  {
                right = mid - 1;
            }
        }
        return idx;
    }
}
