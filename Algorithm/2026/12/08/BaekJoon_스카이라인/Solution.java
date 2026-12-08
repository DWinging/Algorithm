import java.util.*;
import java.io.*;

class Main {

    static int c;
    
    public static void main(String[] args) throws IOException {
        c = System.in.read();

        int n = readInt();

        int[][] arr = new int[n][3];
        for(int i = 0; i < n; i++) {
            int l = readInt();
            int h = readInt();
            int r = readInt();

            arr[i][0] = l;
            arr[i][1] = r;
            arr[i][2] = h;
        }

        Arrays.sort(arr, (a, b) -> { 
            if(a[0] == b[0]) return b[2] - a[2];
            return a[0] - b[0];
        });

        System.out.println(solve(arr, n));
    }

    private static String solve(int[][] arr, int n) {
        StringBuilder sb = new StringBuilder();

        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> {
            if(a[1] == b[1]) return a[0] - b[0];
            else return b[1] - a[1];
        });

        sb.append(arr[0][0]).append(' ').append(arr[0][2]).append(' ');
        pq.add(new int[]{arr[0][1], arr[0][2]});

        for(int i = 1; i < n; i++) {
            clearing(pq, sb, arr[i][0]);

            if(pq.isEmpty() || arr[i][2] > pq.peek()[1]) {
                sb.append(arr[i][0]).append(' ').append(arr[i][2]).append(' ');
            }

            pq.add(new int[]{arr[i][1], arr[i][2]});
        }

        clearing(pq, sb, Integer.MAX_VALUE);

        return sb.toString();
    }

    private static void clearing(PriorityQueue<int[]> pq, StringBuilder sb, int target) {
        while(!pq.isEmpty() && target > pq.peek()[0]) {
            int x = pq.peek()[0];
            int h = pq.peek()[1];

            while(!pq.isEmpty() && pq.peek()[0] <= x) {
                pq.poll();
            }

            int nextH = pq.isEmpty() ? 0 : pq.peek()[1];

            if(h != nextH) {
                sb.append(x).append(' ').append(nextH).append(' ');   
            }
        }
    }

    private static int readInt() throws IOException {
        while(c <= ' ') c = System.in.read();
        int n = 0;
        while(c >= '0' && c <= '9') {
            n = (n << 3) + (n << 1) + (c & 15);
            c = System.in.read();
        }
        return n;
    }
}