import java.util.*;
import java.io.*;

class Main {

    final static int SIZE = 20_000;
    
    static int[] order, low, scc, stack;
    static int c, seq, sccCnt, top;
    
    public static void main(String[] args) throws IOException {
        StringBuilder sb = new StringBuilder();
        c = System.in.read();

        order = new int[(SIZE << 1) + 1];
        low = new int[(SIZE << 1) + 1];
        scc = new int[(SIZE << 1) + 1];
        stack = new int[(SIZE << 1) + 1];

        while(true) {
            int n = readInt();
            int m = readInt();

            if(n == 0 && m == 0) break;

            List<Integer>[] list = new ArrayList[(m << 1) + 1];
            for(int i = 1; i < list.length; i++) {
                list[i] = new ArrayList<>();
                order[i] = low[i] = 0;
                scc[i] = -1;
            }

            for(int i = 0; i < n; i++) {
                int u = readInt();
                int v = readInt();

                list[convert(-u, m)].add(convert(v, m));
                list[convert(-v, m)].add(convert(u, m));
            }

            tarjan(list, (m << 1) + 1);
            int res = solve(m);
            sb.append(res).append('\n');
        }

        System.out.println(sb);
    }

    private static int convert(int a, int n) {
        return a > 0 ? a : -a + n;
    }

    private static void tarjan(List<Integer>[] list, int n) {
        seq = sccCnt = top = 0;

        for(int i = 1; i < n; i++) {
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

    private static int solve(int n) {
        for(int i = 1; i <= n; i++) {
            if(scc[i] == scc[i + n]) return 0;
        }
        return 1;
    }

    private static int readInt() throws IOException {
        while(c <= ' ') c = System.in.read();
        
        boolean flag = c == '-';
        if(c == '-') c = System.in.read();
        
        int n = 0;
        while(c >= '0' && c <= '9') {
            n = (n << 3) + (n << 1) + (c & 15);
            c = System.in.read();
        }
        return flag ? -n : n;
    }
}