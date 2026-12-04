import java.util.*;
import java.io.*;

class Main {

    static int c;
    
    public static void main(String[] args) throws IOException {
        c = System.in.read();

        int n = readInt();
        boolean[][] arr = new boolean[n][n];
        for(int i = 0; i < n; i++) {
            while(c <= ' ') c = System.in.read();
            for(int j = 0; j < n; j++) {
                arr[i][j] = (c == 'Y');
                c = System.in.read();
            }
        }

        ArrayList<Integer>[] list = new ArrayList[n];
        for(int i = 0; i < n; i++) {
            list[i] = new ArrayList<>();
        }

        int[] cnt = new int[n];
        for(int i = 0; i < n; i++) {
            for(int j = i + 1; j < n; j++) {
                if(arr[i][j] ^ arr[j][i]) {
                    if(arr[i][j]) {
                        list[i].add(j);
                        cnt[j]++;
                    } else {
                        list[j].add(i);
                        cnt[i]++;
                    }
                }
            }
        }

        System.out.println(solve(list, cnt, n));
    }

    private static String solve(ArrayList<Integer>[] list, int[] cnt, int n) {
        int[] que = new int[n];
        int left = 0, right = 0;
        for(int i = 0; i < n; i++) {
            if(cnt[i] == 0) {
                que[right++] = i;
            }
        }

        while(left < right) {
            int cur = que[left++];

            for(int next : list[cur]) {
                cnt[next]--;
                if(cnt[next] == 0) {
                    que[right++] = next;
                }
            }
        }

        return right == n ? "YES" : "NO";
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