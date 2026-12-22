import java.util.*;
import java.io.*;

class Main {

    final static int SIZE = 60;
    
    static int[] order, low, scc, stack;
    static int c, seq, sccCnt, top;
    
    public static void main(String[] args) throws IOException {
        StringBuilder sb = new StringBuilder();
        c = System.in.read();

        order = new int[SIZE + 1];
        low = new int[SIZE + 1];
        scc = new int[SIZE + 1];
        stack = new int[SIZE + 1];

        while(true) {
            int n = readInt();
            int m = readInt();

            if(n == 0 && m == 0) break;

            int size = (n << 1) + 1;
            List<Integer>[] list = new ArrayList[size];
            for(int i = 1; i < size; i++) {
                list[i] = new ArrayList<>();
                order[i] = low[i] = 0;
                scc[i] = -1;
            }

            list[1].add(n + 1);
            for(int i = 0; i < m; i++) {
                int n1 = readCouple();
                int n2 = readCouple();

                list[convert(-n1, n)].add(convert(n2, n));
                list[convert(-n2, n)].add(convert(n1, n));
            }

            tarjan(list, size);
            sb.append(buildString(n)).append('\n');
        }

        System.out.println(sb);
    }

    private static int readCouple() throws IOException {
        int n = readInt() + 1;
        if(c == 'w') n = -n;
        c = System.in.read();
        return n;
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

        if(order[cur] == low[cur]) {
            while(true) {
                int node = stack[--top];
                scc[node] = sccCnt;

                if(node == cur) break;
            }
            sccCnt++;
        }
    }

    private static String buildString(int n) {
        StringBuilder sb = new StringBuilder();
        for(int i = 1; i <= n; i++) {
            if(scc[i] == scc[i + n]) return "bad luck";
            if(i == 1) continue;

            sb.append(i - 1).append(scc[i] < scc[i + n] ? 'h' : 'w').append(' ');
        }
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