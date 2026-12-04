import java.util.*;
import java.io.*;

class Main {

    static int c;
    
    public static void main(String[] args) throws IOException {
        c = System.in.read();

        int n = readInt();
        int m = readInt();

        int[] arr = new int[n + m + 1];
        int[] cnt = new int[n + m + 1];
        int[] val = new int[n + m + 1];

        inputArray(arr, cnt, n, 0, n);
        inputArray(arr, cnt, m, n, 0);
        
        topologicalSorting(arr, cnt, val, n + m + 1);
        checkCycle(arr, val, n + m + 1);

        System.out.println(buildString(val, n, m));
    }

    private static void inputArray(int[] arr, int[] cnt, int n, int d1, int d2) throws IOException {
        for(int i = 1; i <= n; i++) {
            int idx = i + d1;
            int cur = readInt() + d2;

            arr[idx] = cur;
            cnt[cur]++;
        }
    }

    private static void topologicalSorting(int[] arr, int[] cnt, int[] val, int len) {
        int[] que = new int[len];
        int head = 0, tail = 0;

        for(int i = 1; i < len; i++) { val[i] = -1; }
        
        for(int i = 1; i < len; i++) {
            if(cnt[i] == 0) {
                val[i] = 1;
                que[tail++] = i;
            }
        }

        while(head < tail) {
            int cur = que[head++];
            int target = arr[cur];

            if(val[target] == 0) continue;

            int temp = arr[target];
            val[target] = 0;
            cnt[temp]--;
            if(cnt[temp] == 0 && val[temp] == -1) {
                que[tail++] = temp;
                val[temp] = 1;
            }
        }
    }

    private static void checkCycle(int[] arr, int[] val, int len) {
        for(int i = 1; i < len; i++) {
            if(val[i] == -1) {
                val[i] = 0;
                val[i] = solve(arr, val, arr[i]);
            }
        }
    }

    private static int solve(int[] arr, int[] val, int idx)  {
        if(val[idx] > -1) return val[idx] ^ 1;
        else {
            val[idx] = solve(arr, val, arr[idx]);
            return val[idx] ^ 1;
        }
    }

    private static String buildString(int[] val, int n, int m) {
        StringBuilder sb = new StringBuilder();
        
        for(int i = 1; i <= n; i++) {
            sb.append(val[i]);
        }
        sb.append('\n');

        for(int i = n + 1; i <= n + m; i++) {
            sb.append(val[i]);
        }
        return sb.toString();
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