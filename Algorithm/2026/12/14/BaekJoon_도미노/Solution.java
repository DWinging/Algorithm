import java.util.*;
import java.io.*;

class Main {

    final static int SIZE = 100_000;
    
    static int[] order, low, stack, scc, cnt;
    static int c, seq, top, sccCnt;
    
    public static void main(String[] args) throws IOException {
        StringBuilder sb = new StringBuilder();
        c = System.in.read();

        int tc = readInt();

        order = new int[SIZE + 1];
        low = new int[SIZE + 1];
        stack = new int[SIZE + 1];
        scc = new int[SIZE + 1];
        cnt = new int[SIZE + 1];

        while(tc-- > 0) {
            int n = readInt();
            int m = readInt();

            List<Integer>[] list = new ArrayList[n + 1];
            for(int i = 1; i <= n; i++) {
                list[i] = new ArrayList<>();
                order[i] = low[i] = cnt[i - 1] = 0;
                scc[i] = -1;
            }

            for(int i = 0; i < m; i++) {
                int x = readInt();
                int y = readInt();

                list[x].add(y);
            }

            tarjan(list, n);
            
            sb.append(dagBuild(list, n)).append('\n');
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

        if(low[idx] == order[idx]) {
            while(true) {
                int node = stack[--top];
                scc[node] = sccCnt;

                if(node == idx) break;
            }
            sccCnt++;
        }
    }

    private static int dagBuild(List<Integer>[] list, int n) {
        for(int v = 1; v <= n; v++) {
            for(int w : list[v]) {
                if(scc[v] != scc[w]) {
                    cnt[scc[w]]++;
                }
            }
        }

        int res = 0;
        for(int i = 0; i < sccCnt; i++) {
            if(cnt[i] == 0) res++;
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