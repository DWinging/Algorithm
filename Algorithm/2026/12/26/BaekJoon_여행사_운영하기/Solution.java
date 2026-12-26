import java.util.*;
import java.io.*;

class Main {

    static boolean[][] map;
    static long[] fun, len;
    static int[] order, low, scc, stack;
    static int c, seq, sccCnt, top;
    
    public static void main(String[] args) throws IOException {
        c = System.in.read();

        int n = readInt();

        fun = new long[n + 1];
        for(int i = 1; i <= n; i++) {
            fun[i] = readLong();
        }

        len = new long[n + 1];
        for(int i = 1; i <= n; i++) {
            len[i] = readLong();
        }

        List<int[]>[] list = new ArrayList[n + 1];
        for(int i = 1; i <= n; i++) {
            list[i] = new ArrayList<>();
        }

        for(int i = 0; i < n - 1; i++) {
            int u = readInt();
            int v = readInt();
            int w = readInt();

            list[u].add(new int[]{v, w});
            list[v].add(new int[]{u, w});
        }

        map = new boolean[n + 1][n + 1];
        for(int i = 1; i <= n; i++) {
            dfs(list, i, -1, 0, i);
        }

        List<long[]> cost = new ArrayList<>();
        order = new int[n + 1];
        low = new int[n + 1];
        scc = new int[n + 1];
        stack = new int[n + 1];

        for(int i = 1; i <= n; i++) scc[i] = -1;
        
        tarjan(cost, n);

        List<Integer>[] dag = new ArrayList[sccCnt];
        for(int i = 0; i < sccCnt; i++) {
            dag[i] = new ArrayList<>();
        }
        buildDag(dag, n);

        solve(dag, cost);
        System.out.println(buildString(cost, n));
    }

    private static void dfs(List<int[]>[] list, int cur, int p, long w, int s) {
        if(w > len[s]) return;     
        map[s][cur] = true;

        for(int[] next : list[cur]) {
            if(next[0] == p) continue;
            dfs(list, next[0], cur, w + next[1], s);
        }
    }

    private static void tarjan(List<long[]> cost, int n) {
        for(int i = 1; i <= n; i++) {
            if(order[i] == 0) dfs(cost, i, n);
        }
    }

    private static void dfs(List<long[]> cost, int cur, int n) {
        order[cur] = low[cur] = ++seq;
        stack[top++] = cur;

        for(int next = 1; next <= n; next++) {
            if(!map[cur][next]) continue;

            if(order[next] == 0) {
                dfs(cost, next, n);
                low[cur] = Math.min(low[cur], low[next]);
            } else if(scc[next] == -1) {
                low[cur] = Math.min(low[cur], order[next]);
            }
        }

        if(low[cur] == order[cur]) {
            long min = fun[cur];
            long max = fun[cur];
            while(true) {
                int node = stack[--top];
                scc[node] = sccCnt;

                min = Math.min(min, fun[node]);
                max = Math.max(max, fun[node]);

                if(node == cur) break;
            }
            cost.add(new long[]{min, max});
            sccCnt++;
        }
    }

    private static void buildDag(List<Integer>[] dag, int n) {
        for(int v = 1; v <= n; v++) {
            for(int w = 1; w <= n; w++) {
                if(!map[v][w]) continue;
                if(scc[w] != scc[v]) {
                    dag[scc[w]].add(scc[v]);
                }
            }
        }
    }

    private static void solve(List<Integer>[] dag, List<long[]> cost) {
        for(int i = 0; i < sccCnt; i++) {
            long min = cost.get(i)[0];
            long max = cost.get(i)[1];
            for(int next : dag[i]) {
                cost.get(next)[0] = Math.min(cost.get(next)[0], min);
                cost.get(next)[1] = Math.max(cost.get(next)[1], max);
            }
        }
    }

    private static String buildString(List<long[]> cost, int n) {
        StringBuilder sb = new StringBuilder();
        for(int i = 1; i <= n; i++) {
            long min = cost.get(scc[i])[0];
            long max = cost.get(scc[i])[1];

            sb.append(max - min).append('\n');
        }
        return sb.toString();
    }
    
    private static long readLong() throws IOException {
        while(c <= ' ') c = System.in.read();
        long n = 0;
        while(c >= '0' && c <= '9') {
            n = (n << 3) + (n << 1) + (c & 15);
            c = System.in.read();
        }
        return n;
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