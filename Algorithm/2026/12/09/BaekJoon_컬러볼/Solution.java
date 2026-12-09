import java.util.*;
import java.io.*;

class Main {
    
    static int c;
    
    public static void main(String[] args) throws IOException {
        c = System.in.read();

        int n = readInt();
        
        int[][] arr = new int[n][3];

        for(int i = 0; i < n; i++) {
            arr[i][0] = readInt();
            arr[i][1] = readInt();
            arr[i][2] = i;
        }

        Arrays.sort(arr, (a, b) -> { return a[1] - b[1]; });

        int[] colors = new int[n + 1];
        int[] res = new int[n];
        int total = 0, lastSize = 0;

        int[][] stack = new int[n + 1][2];
        int top = -1;
        for(int[] temp : arr) {
            int color = temp[0];
            int size = temp[1];
            int idx = temp[2];

            if(size > lastSize) {
                lastSize = size;
                while(top > -1) {
                    colors[stack[top][0]] += stack[top][1];
                    total += stack[top][1];
                    top--;
                }
            }

            res[idx] = total - colors[color];
            stack[++top][0] = color;
            stack[top][1] = size;
        }

        StringBuilder sb = new StringBuilder();
        for(int i : res) {
            sb.append(i).append('\n');
        }
        System.out.println(sb);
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