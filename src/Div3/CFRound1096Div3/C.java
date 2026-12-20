package Div3.CFRound1096Div3;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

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
        int n  = Integer.parseInt(br.readLine());
        String[] ss = br.readLine().split(" ");
        int[] nums = new int[n];
        for (int i = 0; i < n; i++) {
            nums[i] = Integer.parseInt(ss[i]);
        }

        List<Integer> divBy6 = new ArrayList<>(), divBy3 = new ArrayList<>();
        List<Integer> divBy2 = new ArrayList<>(), others = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            if (nums[i] % 6 == 0) {
                divBy6.add(nums[i]);
            } else if (nums[i] % 3 == 0) {
                divBy3.add(nums[i]);
            } else if (nums[i] % 2 == 0) {
                divBy2.add(nums[i]);
            } else {
                others.add(nums[i]);
            }
        }
        StringBuilder sb = new StringBuilder();
        for (int num : divBy6) {
            sb.append(num + " ");
        }
        for  (int num : divBy3) {
            sb.append(num + " ");
        }
        for  (int num : others) {
            sb.append(num + " ");
        }
        for  (int num : divBy2) {
            sb.append(num + " ");
        }
        System.out.println(sb.toString());
    }
}