import java.util.*;
import java.io.*;

class Main {

    static List<Integer>[] list;
    static int[] match, visited;
    static int c;
    
    public static void main(String[] args) throws IOException {
        c = System.in.read();

        int n = readInt();
        
        int[][] arr = new int[n + 1][3];
        for(int i = 1; i <= n; i++) {
            for(int j = 0; j < 3; j++) {
                arr[i][j] = readInt();
            }
        }

        list = new ArrayList[n + 1];
        for(int i = 1; i <= n; i++) {
            list[i] = new ArrayList<>();
        }
        
        for(int i = 1; i <= n; i++) {
            for(int j = i + 1; j <= n; j++) {
                if(arr[i][0] == arr[j][0] && arr[i][1] == arr[j][1] && arr[i][2] == arr[j][2]) {
                    list[i].add(j);
                } else if(arr[i][0] >= arr[j][0] && arr[i][1] >= arr[j][1] && arr[i][2] >= arr[j][2]) {
                    list[i].add(j);
                } else if(arr[i][0] <= arr[j][0] && arr[i][1] <= arr[j][1] && arr[i][2] <= arr[j][2]) {
                    list[j].add(i);
                }
            }
        }

        match = new int[n + 1];
        visited = new int[n + 1];
        System.out.println(solve(n));
    }

    private static int solve(int n) {
        int res = n;
        int mark = 0;
        for(int i = 1; i <= n; i++) {
            if(dfs(i, ++mark)) res--;
            if(dfs(i, ++mark)) res--;
        }

        return res;
    }

    private static boolean dfs(int u, int mark) {
        for(int v : list[u]) {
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