import java.util.*;
import java.io.*;

class Main {

    static int[] order, low, scc, stack;
    static int c, seq, sccCnt, top;
    
    public static void main(String[] args) throws IOException {
        c = System.in.read();

        int n = readInt();
        int m = readInt();

        int size = (m << 1) + 1;

        order = new int[size];
        low = new int[size];
        scc = new int[size];
        stack = new int[size];

        List<Integer>[] list = new ArrayList[size];
        for(int i = 1; i < size; i++) {
            list[i] = new ArrayList<>();
            scc[i] = -1;
        }

        for(int i = 0; i < n; i++) {
            int a = readInt();
            int b = readInt();

            list[convert(-a, m)].add(convert(b, m));
            list[convert(-b, m)].add(convert(a, m));
        }

        tarjan(list, size);
        boolean res = solve(m);

        System.out.println(res ? "^_^" : "OTL");
    }

    private static int convert(int a, int n) {
        return a > 0 ? a : -a + n;
    }

    private static void tarjan(List<Integer>[] list, int size) {
        seq = sccCnt = top = 0;
        for(int i = 1; i < size; i++) {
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

    private static boolean solve(int n) {
        for(int i = 1; i <= n; i++) {
            if(scc[i] == scc[i + n]) return false;
        }
        return true;
    }

    private static int readInt() throws IOException {
        while(c <= ' ') c = System.in.read();
        boolean flag = false;
        while(c == '-') {
            flag = true;
            c = System.in.read();
        }
        int n = 0;
        while(c >= '0' && c <= '9') {
            n = (n << 3) + (n << 1) + (c & 15);
            c = System.in.read();
        }
        return flag ? -n : n;
    }
}