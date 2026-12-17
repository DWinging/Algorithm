import java.util.*;
import java.io.*;

class Main {

    static int[] order, low, scc, stack;
    static int c, seq, sccCnt, top;
    
    public static void main(String[] args) throws IOException {
        c = System.in.read();

        int n = readInt();
        int m = readInt();

        order = new int[n];
        low = new int[n];
        scc = new int[n];
        stack = new int[n];

        List<Integer>[] list = new ArrayList[n];
        for(int i = 0; i < n; i++) {
            list[i] = new ArrayList<>();
            scc[i] = -1;
        }

        for(int i = 0; i < m; i++) {
            int u = readInt();
            int v = readInt();

            list[u].add(v);
        }

        tarjan(list, n);
        System.out.println(buildDag(list, n));
    }

    private static void tarjan(List<Integer>[] list, int n) {
        seq = sccCnt = top = 0;

        for(int i = 0; i < n; i++) {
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

        if(low[cur] == order[cur]) {
            while(true) {
                int node = stack[--top];
                scc[node] = sccCnt;

                if(node == cur) break;
            }
            sccCnt++;
        }
    }

    private static int buildDag(List<Integer>[] list, int n) {
        int[] cnt = new int[sccCnt];
        for(int i = 0; i < n; i++) {
            for(int next : list[i]) {
                if(scc[i] != scc[next]) {
                    cnt[scc[next]]++;
                }
            }
        }

        int res = 0;
        for(int i : cnt) {
            if(i == 0) res++;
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