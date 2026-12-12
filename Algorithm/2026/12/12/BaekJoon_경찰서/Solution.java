import java.util.*;
import java.io.*;

class Main {

    static int[] order, low, stack, scc;
    
    static int seq, top, sccCnt, res;
    static int c;
    
    public static void main(String[] args) throws IOException {
        c = System.in.read();

        int n = readInt();
        
        int[] cost = new int[n];
        for(int i = 0; i < n; i++) {
            cost[i] = readInt();
        }

        int[][] graph = new int[n][n];
        for(int i = 0; i < n; i++) {
            while(c <= ' ') c = System.in.read();
            for(int j = 0; j < n; j++) {
                graph[i][j] = c & 15;
                c = System.in.read();
            }
        }

        tarjan(graph, cost, n);
        System.out.println(res);
    }

    private static void tarjan(int[][] graph, int[] cost, int n) {
        seq = top = sccCnt = res = 0;

        order = new int[n];
        low = new int[n];
        stack = new int[n];
        scc = new int[n];

        for(int i = 0; i < n; i++) scc[i] = -1;

        for(int i = 0; i < n; i++) {
            if(order[i] == 0) dfs(graph, cost, i);
        }
    }

    private static void dfs(int[][] graph, int[] cost, int cur) {
        low[cur] = order[cur] = ++seq;
        stack[top++] = cur;

        for(int next = 0; next < graph[cur].length; next++) {
            if(graph[cur][next] == 0) continue;
        
            if(order[next] == 0) {
                dfs(graph, cost, next);
                low[cur] = Math.min(low[cur], low[next]);
            } else if(scc[next] == -1) {
                low[cur] = Math.min(low[cur], order[next]);
            }
        }

        if(order[cur] == low[cur]) {
            int val = cost[cur];
            while(true) {
                int node = stack[--top];
                scc[node] = sccCnt;
                
                if(node == cur) break;
                val = Math.min(val, cost[node]);
            }
            res += val;
            sccCnt++;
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