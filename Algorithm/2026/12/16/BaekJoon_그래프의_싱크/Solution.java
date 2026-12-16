import java.util.*;
import java.io.*;

class Main {

    final static int SIZE = 5_000;
    
    static int[] order, low, scc, stack, cnt; 
    static int c, seq, sccCnt, top;
    
    public static void main(String[] args) throws IOException {
        StringBuilder sb = new StringBuilder();
        c = System.in.read();

        order = new int[SIZE + 1];
        low = new int[SIZE + 1];
        scc = new int[SIZE + 1];
        stack = new int[SIZE + 1];
        cnt = new int[SIZE];

        while(true) {
            int conn = readInt();

            if(conn == 0) break;

            int n = conn;
            int m = readInt();

            List<Integer>[] list = new ArrayList[n + 1];
            for(int i = 1; i <= n; i++) {
                list[i] = new ArrayList<>();
                order[i] = low[i] = cnt[i - 1] = 0;
                scc[i] = -1;
            }

            for(int i = 0; i < m; i++) {
                int v = readInt();
                int w = readInt();

                list[v].add(w);
            }

            tarjan(list, n);

            buildDag(list, n);

            for(int i = 1; i <= n; i++) {
                if(cnt[scc[i]] == 0) sb.append(i).append(' ');
            }
            sb.append('\n');
        }

        System.out.println(sb);
    }

    private static void tarjan(List<Integer>[] list, int n) {
        seq = top = sccCnt = 0;

        for(int i = 1; i <= n; i++) {
            if(order[i] == 0) dfs(list, i);
        }
    }

    private static void dfs(List<Integer>[] list, int idx) {
        order[idx] = low[idx] = ++seq;
        stack[top++] = idx;

        for(int next : list[idx]) {
            if(order[next] == 0) {
                dfs(list, next);
                low[idx] = Math.min(low[idx], low[next]);
            } else if(scc[next] == -1) {
                low[idx] = Math.min(low[idx], order[next]);
            }
        }

        if(order[idx] == low[idx]) {
            while(true) {
                int node = stack[--top];
                scc[node] = sccCnt;

                if(node == idx) break;
            }
            sccCnt++;
        }
    }

    private static void buildDag(List<Integer>[] list, int n) {
        for(int i = 1; i <= n; i++) {
            for(int next : list[i]) {
                if(scc[next] != scc[i]) {
                    cnt[scc[i]]++;
                }
            }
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