import java.util.*;
import java.io.*;

class Main {

    static List<Integer> house;
    static int[] order, low, scc, stack;
    static int c, seq, sccCnt, top;
    
    public static void main(String[] args) throws IOException {
        c = System.in.read();

        int n = readInt();
        int m = readInt();

        order = new int[n + 1];
        low = new int[n + 1];
        scc = new int[n + 1];
        stack = new int[n + 1];

        List<Integer>[] list = new ArrayList[n + 1];
        for(int i = 1; i <= n; i++) {
            list[i] = new ArrayList<>();
            scc[i] = -1;
        }

        for(int i = 0; i < m; i++) {
            int u = readInt();
            int v = readInt();

            list[u].add(v);
        }

        house = new ArrayList<>();
        tarjan(list, n);

        List<Integer>[] dag = new ArrayList[sccCnt];
        int[] edgeCnt = new int[sccCnt];

        for(int i = 0; i < sccCnt; i++) {
            dag[i] = new ArrayList<>();
        }
        buildDag(list, dag, edgeCnt, n);

        System.out.println(solve(dag, edgeCnt, n, m));
    }

    private static void tarjan(List<Integer>[] list, int n) {
        for(int i = 1; i <= n; i++) {
            if(order[i] == 0) dfs(list, i);
        }
    }

    private static void dfs(List<Integer>[] list, int cur) {
        order[cur] = low[cur] = ++seq;
        stack[top++] = cur;

        for(int next : list[cur]) {
            if(order[next] == 0) {
                dfs(list, next);
                low[cur] = Math.min(low[cur], low[next]);
            } else if(scc[next] == -1) {
                low[cur] = Math.min(low[cur], order[next]);
            }
        }

        if(order[cur] == low[cur]) {
            int cnt = 0;
            while(true) {
                int node = stack[--top];
                scc[node] = sccCnt;
                cnt++;

                if(node == cur) break;
            }
            house.add(cnt);
            sccCnt++;
        }
    }

    private static void buildDag(List<Integer>[] list, List<Integer>[] dag, int[] edgeCnt, int n) {
        for(int v = 1; v <= n; v++) {
            for(int w : list[v]) {
                int sccV = scc[v];
                int sccW = scc[w];
                if(sccW == sccV) edgeCnt[sccV]++;
                else dag[sccW].add(sccV);
            }
        }
    }

    private static String solve(List<Integer>[] dag, int[] edgeCnt, int n, int m) {
        int[][] dp = new int[sccCnt][2];
        int resNode = 0;
        int resEdge = 0;
        for(int u = sccCnt - 1; u >= 0; u--) {
            for(int w : dag[u]) {
                dp[u][0] = Math.max(dp[u][0], dp[w][0]);
                dp[u][1] = Math.max(dp[u][1], dp[w][1] + 1);
            }
            dp[u][0] += house.get(u);
            dp[u][1] += edgeCnt[u];

            resNode = Math.max(resNode, dp[u][0]);
            resEdge = Math.max(resEdge, dp[u][1]);
        }

        StringBuilder sb = new StringBuilder();
        sb.append(resNode == n ? '1' : '0').append('\n');
        sb.append(resEdge == m ? '1' : '0').append('\n');
        sb.append(resNode == n && resEdge == m ? '1' : '0');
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