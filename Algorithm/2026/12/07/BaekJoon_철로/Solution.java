import java.util.*;
import java.io.*;

class Main {

    static int c;
    
    public static void main(String[] args) throws IOException {
        c = System.in.read();
        
        int n = readInt();
        int[][] arr = new int[n][2];
        for(int i = 0; i < n; i++) {
            int num1 = readInt();
            int num2 = readInt();

            if(num1 < num2) {
                arr[i][0] = num1;
                arr[i][1] = num2;
            } else {
                arr[i][0] = num2;
                arr[i][1] = num1;
            }
        }

        Arrays.sort(arr, (a, b) -> {
            return a[0] - b[0];
        });

        int d = readInt();

        System.out.println(solve(arr, n, d));
    }

    private static int solve(int[][] arr, int n, int d) {
        PriorityQueue<Integer> val = new PriorityQueue<>();
        PriorityQueue<int[]> ready = new PriorityQueue<>((a, b) -> a[1] - b[1]);

        int right = 0, res = 0;
        for(int i = 0; i < n; i++) {
            if(arr[i][1] - arr[i][0] > d) continue;
            
            int len = arr[i][0] + d;

            while(!ready.isEmpty() && ready.peek()[1] <= len) {
                val.add(ready.poll()[0]);
            }

            while(!val.isEmpty() && val.peek() < arr[i][0]) {
                val.poll();
            }
            
            while(right < n && arr[right][0] <= len) {
                int l = arr[right][0];
                int r = arr[right][1];
                right++;
                
                if(r - l > d) continue;
                else if(r <= len) val.add(l);
                else ready.add(new int[]{l, r});
            }

            res = Math.max(res, val.size());
        }

        return res;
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