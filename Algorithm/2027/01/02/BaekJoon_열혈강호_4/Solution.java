import java.util.*;
import java.io.*;

class Main {

    static int[][] arr;
    static int[] match, visited;
    static int c;
    
    public static void main(String[] args) throws IOException {
        c = System.in.read();

        int n = readInt();
        int m = readInt();
        int k = readInt();

        arr = new int[n + 1][];
        match = new int[m + 1];
        visited = new int[m + 1];

        for(int i = 1; i <= n; i++) {
            int cnt = readInt();
            arr[i] = new int[cnt];
            for(int j = 0; j < cnt; j++) {
                arr[i][j] = readInt();
            }
        }

        System.out.println(solve(n, k));
    }

    private static int solve(int n, int k) {
        int res = 0;
        int mark = 0;

        for(int i = 1; i <= n; i++) {
            int cnt = 0;
            if(dfs(i, ++mark)) res++;
        }

        for(int i = 1; i <= n; i++) {
            while(k > 0 && dfs(i, ++mark)) {
                res++;
                k--;
            }
        }

        return res;
    }

    private static boolean dfs(int u, int mark) {
        for(int v : arr[u]) {
            if(visited[v] == mark) continue;

            visited[v] = mark;

            if(match[v] == 0 || dfs(match[v], mark)) {
                match[v] = u;
                return true;
            }
        }
        return false;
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