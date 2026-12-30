package Div3.CFRound521Div3;

import javax.swing.*;
import java.io.*;
import java.util.*;

public class D {
    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

    public static void main(String[] args) throws IOException {
//        int t = Integer.parseInt(br.readLine());
        int t = 1;
        while (t-- > 0) {
            solve();
        }
    }

    private static void solve() throws IOException {
        String[] nk = br.readLine().split(" ");
        int n = Integer.parseInt(nk[0]), k =  Integer.parseInt(nk[1]);
        String[] ns =  br.readLine().split(" ");
        Map<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < ns.length; i++) {
            int num =  Integer.parseInt(ns[i]);
            map.put(num, map.getOrDefault(num, 0) + 1);
        }

        int[][] nums = new int[map.size()][2];
        int index = 0;
        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
            int key  = entry.getKey(),  value = entry.getValue();
            nums[index++] = new int[]{key, value};
        }

        Arrays.sort(nums, (a, b) -> b[1] - a[1]);
        int left = 1, right = n / k;
        int[][] ans = new int[0][2];
        while (left <= right) {
            int mid = left + (right - left) / 2;
            int[][] checkNums = check(nums, k, mid);
            if (checkNums.length != 0) {
                ans = checkNums;
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }

        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < ans.length; i++) {
            for (int j = 0; j < ans[i][1]; j++) {
                sb.append(ans[i][0] + " ");
            }
        }
        System.out.println(sb.toString());
    }

    private static int[][] check(int[][] nums, int k, int target) {
        int[][] ans = new int[k][2];
        int cur = 0, i = 0;
        for (int[] num : nums) {
            int val = num[0], cnt = num[1];
            if (cnt < target || cur == k) break;
            int need = Math.min(cnt / target, k - cur);
            ans[i][0] = val;
            ans[i][1] = need;
            cur += need;
            i++;
        }
        return cur == k ? ans : new int[0][2];
    }
}
