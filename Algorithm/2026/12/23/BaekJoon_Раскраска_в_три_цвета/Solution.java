import java.util.*;
import java.io.*;

class Main {

    static int[] color, order, low, scc, stack;
    static int c, seq, sccCnt, top;
    
    public static void main(String[] args) throws IOException {
        c = System.in.read();

        int n = readInt();
        int m = readInt();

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

        color = new int[n + 1];
        while(c <= ' ') c = System.in.read();
        for(int i = 1; i <= n; i++) {
            color[i] = c;
            c = System.in.read();
        }

        for(int i = 0; i < m; i++) {
            int c1 = readInt();
            int c2 = readInt();

            if(color[c1] == color[c2]) {
                list[c1].add(c2 + n);
                list[c2].add(c1 + n);

                list[c1 + n].add(c2);
                list[c2 + n].add(c1);
            } else {
                int target = 'R' + 'G' + 'B' - color[c1] - color[c2];

                int a1 = convert(c1, target, n);
                int a2 = a1 > n ? c1 : c1 + n;
                int b1 = convert(c2, target, n);
                int b2 = b1 > n ? c2 : c2 + n;

                list[a1].add(b2);
                list[b1].add(a2);
            }
        }

        tarjan(list, size);
        System.out.println(buildString(n));
    }

    private static int convert(int a, int target, int n) {
        if(color[a] == 'R') {
            return target == 'G' ? a : a + n;
        } else if(color[a] == 'G') {
            return target == 'B' ? a : a + n;
        } else {
            return target == 'R' ? a : a + n;
        }
    }

    private static void tarjan(List<Integer>[] list, int size) {
        for(int i = 1; i <= size; i++) {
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

    private static String buildString(int n) {
        StringBuilder sb = new StringBuilder();
        for(int i = 1; i <= n; i++) {
            if(scc[i] == scc[i + n]) return "Impossible";

            if(scc[i] < scc[i + n]) {
                if(color[i] == 'R') {
                    sb.append('G');
                } else if(color[i] == 'G') {
                    sb.append('B');
                } else {
                    sb.append('R');
                }
            } else {
                if(color[i] == 'R') {
                    sb.append('B');
                } else if(color[i] == 'G') {
                    sb.append('R');
                } else {
                    sb.append('G');
                }
            }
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