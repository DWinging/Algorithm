import java.util.*;
import java.io.*;

class Main {

    static int[] order, low, scc, stack;
    static int c, seq, sccCnt, top;
    
    public static void main(String[] args) throws IOException {
        c = System.in.read();

        int n = readInt();
        int m = readInt();
        int cnt = readInt();
        int k = readInt();

        int size = n << 1;
        order = new int[size + 1];
        low = new int[size + 1];
        scc = new int[size + 1];
        stack = new int[size + 1];

        List<Integer>[] list = new ArrayList[size + 1];
        for(int i = 1; i <= size; i++) {
            list[i] = new ArrayList<>();
            scc[i] = -1;
        }

        boolean[] action = new boolean[n + 1];
        for(int i = 0; i < m; i++) {
            int val = readInt();
            action[val] = true;
        }

        for(int i = 0; i < cnt; i++) {
            int u = readInt();
            int v = readInt();

            action[u] = action[v] = false;

            list[u + n].add(v);
            list[v + n].add(u);
        }

        for(int i = 0; i < k; i++) {
            int u = readInt();
            int v = readInt();

            list[u].add(v + n);
            list[v].add(u + n);
        }

        for(int i = 1; i <= n; i++) {
            if(action[i]) list[i + n].add(i);
        }
    
        tarjan(list, size);
        boolean res = solve(n);
        System.out.println(res ? "YES" : "NO");
    }

    private static void tarjan(List<Integer>[] list, int n) {
        seq = sccCnt = top = 0;
        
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
            while(true) {
                int node = stack[--top];
                scc[node] = sccCnt;

                if(node == cur) break;
            }
            sccCnt++;
        }
    }

    private static boolean solve(int n) {
        for(int i = 1; i <= n; i++) {
            if(scc[i] == scc[i + n]) return false;
        }
        return true;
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