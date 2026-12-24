import java.util.*;
import java.io.*;

class Main {

    static List<int[]> sccCost;
    static List<Integer>[] dag;
    static int[] order, low, scc, stack, cost, cnt;
    static boolean[] rest;
    static int c, seq, sccCnt, top;
    
    public static void main(String[] args) throws IOException {
        c = System.in.read();

        int n = readInt();
        int m = readInt();

        order = new int[n + 1];
        low = new int[n + 1];
        scc = new int[n + 1];
        stack = new int[n + 1];
        cost = new int[n + 1];

        List<Integer>[] list = new ArrayList[n + 1];
        for(int i = 1; i <= n; i++) {
            list[i] = new ArrayList<>();
            scc[i] = -1;
        }

        for(int i = 0; i < m; i++) {
            int s = readInt();
            int p = readInt();

            list[s].add(p);
        }

        for(int i = 1; i <= n; i++) {
            cost[i] = readInt();
        }

        int start = readInt();
        int p = readInt();
        rest = new boolean[n + 1];
        for(int i = 0; i < p; i++) {
            int val = readInt();
            rest[val] = true;
        }
        
        sccCost = new ArrayList<>();
        tarjan(list, n, start);

        dag = new ArrayList[sccCnt];
        for(int i = 0; i < sccCnt; i++) {
            dag[i] = new ArrayList<>();
        }
        cnt = new int[sccCnt];
        buildDag(list, n);

        System.out.println(topolgycalSort());
    }

    private static void tarjan(List<Integer>[] list, int n, int start) {
        for(int i = 1; i <= n; i++) {
            if(order[i] == 0) dfs(list, i, start);
        }
    }

    private static void dfs(List<Integer>[] list, int cur, int start) {
        order[cur] = low[cur] = ++seq;
        stack[top++] = cur;

        for(int next : list[cur]) {
            if(order[next] == 0) {
                dfs(list, next, start);
                low[cur] = Math.min(low[cur], low[next]);
            } else if(scc[next] == -1) {
                low[cur] = Math.min(low[cur], order[next]);
            }
        }

        if(low[cur] == order[cur]) {
            int val = 0;
            int flag = -1;
            int endPoint = -1;
            while(true) {
                int node = stack[--top];
                scc[node] = sccCnt;
                val += cost[node];

                if(rest[node]) endPoint = 1;
                if(node == start) flag = 1;
                if(node == cur) break;
            }
            sccCost.add(new int[]{val, endPoint, flag});
            sccCnt++;
        }
    }

    private static void buildDag(List<Integer>[] list, int n) {
        for(int v = 1; v <= n; v++) {
            for(int w : list[v]) {
                if(scc[v] != scc[w]) {
                    dag[scc[v]].add(scc[w]);
                    cnt[scc[w]]++;
                }
            }
        }
    }

    private static int topolgycalSort() {
        int[] que = new int[sccCnt];
        int head = 0, tail = 0;

        for(int i = 0; i < sccCnt; i++) {
            if(cnt[i] == 0) que[tail++] = i;
        }

        int[] dp = new int[sccCnt];
        int res = 0;
        while(head < tail) {
            int cur = que[head++];
            int flag = sccCost.get(cur)[2];
            dp[cur] += sccCost.get(cur)[0];

            if(flag == 1 && sccCost.get(cur)[1] == 1) res = Math.max(res, dp[cur]);

            for(int next : dag[cur]) {
                if(dp[cur] * flag > dp[next]) {
                    dp[next] = dp[cur] * flag;
                    sccCost.get(next)[2] = flag;
                }

                cnt[next]--;
                if(cnt[next] == 0) {
                    que[tail++] = next;
                }
            }
        }

        return res;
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