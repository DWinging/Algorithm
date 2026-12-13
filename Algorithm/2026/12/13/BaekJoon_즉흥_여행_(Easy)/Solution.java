import java.util.*;
import java.io.*;

class Main {

    static int[] order, low, stack, scc;
    
    static int seq, top, sccCnt;
    static int c;
    
    public static void main(String[] args) throws IOException {
        c = System.in.read();

        int n = readInt();
        int m = readInt();

        List<Integer>[] list = new ArrayList[n + 1];
        for(int i = 1; i <= n; i++) {
            list[i] = new ArrayList<>();
        }

        for(int i = 0; i < m; i++) {
            int v = readInt();
            int w = readInt();

            list[v].add(w);
        }

        tarjan(list, n);
        System.out.println(sccCnt == 1 ? "Yes" : "No");
    }

    private static void tarjan(List<Integer>[] list, int n) {
        seq = top = sccCnt = 0;

        order = new int[n + 1];
        low = new int[n + 1];
        stack = new int[n + 1];
        scc = new int[n + 1];

        for(int i = 1; i <= n; i++) scc[i] = -1;

        for(int i = 1; i <= n; i++) {
            if(order[i] == 0) dfs(list, i);
        }
    }

    private static void dfs(List<Integer>[] list, int idx) {
        low[idx] = order[idx] = ++seq;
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