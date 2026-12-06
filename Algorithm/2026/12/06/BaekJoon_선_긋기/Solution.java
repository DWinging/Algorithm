import java.util.*;
import java.io.*;

class Main {

    final static int INF = -1_000_000_005;
    static int c;
    
    public static void main(String[] args) throws IOException {
        c = System.in.read();

        int n = readInt();

        int[][] arr = new int[n][2];
        for(int i = 0; i < n; i++) {
            arr[i][0] = readInt();
            arr[i][1] = readInt();
        }

        Arrays.sort(arr, (a, b) -> {
            if(a[0] == b[0]) return Integer.compare(b[1], a[1]);
            else return Integer.compare(a[0], b[0]);
        });

        int min = INF;
        int max = INF;

        int len = 0;

        for(int[] val : arr) {
            if(max < val[0]) {
                len += Math.abs(max - min);
                min = val[0];
                max = val[1];
            } else {
                max = Math.max(max, val[1]);
            }
        }

        len += Math.abs(max - min);

        System.out.println(len);
    }

    private static int readInt() throws IOException {
        while(c <= ' ') c = System.in.read();
        boolean flag = false;
        if(c == '-') {
            flag = true;
            c = System.in.read();
        }
        int n = 0;
        while(c >= '0' && c <= '9') {
            n = (n << 3) + (n << 1) + (c & 15);
            c = System.in.read();
        }
        return flag ? -n : n;
    }
}