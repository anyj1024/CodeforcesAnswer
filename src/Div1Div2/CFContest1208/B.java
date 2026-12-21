package Div1Div2.CFContest1208;

import java.io.*;
import java.util.*;

public class B {
    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

    public static void main(String[] args) throws IOException {
//        int t = Integer.parseInt(br.readLine());
        int t = 1;
        while (t-- > 0) {
            solve();
        }
    }

    private static void solve() throws IOException {
        int n = Integer.parseInt(br.readLine());
        String[] ns = br.readLine().split(" ");
        int[] nums = new int[n];
        Map<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < n; i++) {
            nums[i] = Integer.parseInt(ns[i]);
            map.put(nums[i], map.getOrDefault(nums[i], 0) + 1);
        }

        int left = 0, right = n;
        int ans = n;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            if (check(nums, mid, map)) {
                ans = mid;
                right = mid - 1;
            } else {
                left = mid + 1;
            }
        }
        System.out.println(ans);
    }

    private static boolean check(int[] nums, int len, Map<Integer, Integer> cntMap) {
        Map<Integer, Integer> map = new HashMap<>(cntMap);
        int left = 0, right = 0, n = nums.length;
        if (len == 0) return map.size() == n;
        while (right < n) {
            map.put(nums[right], map.get(nums[right]) - 1);
            if (map.get(nums[right]) == 0) map.remove(nums[right]);
            if (right - left + 1 == len) {
                if (map.size() == n - len) return true;
                map.put(nums[left], map.getOrDefault(nums[left], 0) + 1);
                left++;
            }
            right++;
        }
        return false;
    }
}
