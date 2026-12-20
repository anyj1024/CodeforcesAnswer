package Div3.CFRound1096Div3;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class A {
    static BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

    public static void main(String[] args) throws IOException {
        int t = Integer.parseInt(br.readLine());
//        int t = 1;
        while (t-- > 0) {
            solve();
        }
    }

    private static void solve() throws IOException {
        String[] xy = br.readLine().split(" ");
        int x = Integer.parseInt(xy[0]), y = Integer.parseInt(xy[1]);
        int count = 0;
        if (x % 2 == 1) {
            count++;
        }
        if  (y % 2 == 1) {
            count++;
        }
        System.out.println(count > 1 ? "NO" : "YES");
    }
}