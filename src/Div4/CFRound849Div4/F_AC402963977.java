package Div4.CFRound849Div4;

import java.io.*;
import java.util.*;

public class F_AC402963977 {
    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

    public static void main(String[] args) throws IOException {
        int t  = Integer.parseInt(br.readLine());
//        int t = 1;
        while (t-- > 0) {
            solve();
        }
    }

    private static void solve() throws IOException {
        String[] nq =  br.readLine().split(" ");
        int n = Integer.parseInt(nq[0]), q = Integer.parseInt(nq[1]);
        String[] ns  = br.readLine().split(" ");
        int[] nums = new int[n];
        TreeSet<Integer> set = new TreeSet<>();
        for (int i = 0; i < n; i++) {
            nums[i] = Integer.parseInt(ns[i]);
            if (nums[i] >= 10) {
                set.add(i);
            }
        }

        for (int i = 0; i < q; i++) {
            String[] nlrv =  br.readLine().split(" ");
            int tag =  Integer.parseInt(nlrv[0]);
            if (tag == 1) {
                int l =  Integer.parseInt(nlrv[1]) - 1, r  =  Integer.parseInt(nlrv[2]) - 1;
                Integer left = set.ceiling(l),  right = set.floor(r);
                for (Integer j = left; j != null && right != null && j <= right;) {
                    int v = digitSum(nums[j]);
                    if (v < 10) {
                        set.remove(j);
                    }
                    nums[j] = v;
                    j = set.higher(j);
                }
            } else {
                int v = Integer.parseInt(nlrv[1]) - 1;
                if (!set.contains(v)) {
                    System.out.println(digitSum(digitSum(digitSum(nums[v]))));
                } else {
                    System.out.println(nums[v]);
                }
            }
        }
    }

    private static int digitSum(int number) {
        int ans = 0;
        while (number > 0) {
            ans += number % 10;
            number /= 10;
        }
        return ans;
    }
}
