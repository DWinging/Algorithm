import java.util.*;
import java.io.*;

class Main {
    
    static int[] order, low, scc, stack;
    static int c, seq, sccCnt, top;
    
    public static void main(String[] args) throws IOException {
        c = System.in.read();

        int n = readInt();
        int m = readInt();

        List<Integer>[] list = new ArrayList[n + 1];
        int[] status = new int[n + 1];
        for(int i = 1; i <= n; i++) {
            list[i] = new ArrayList<>();
            status[i] = readInt();
        }

        for(int i = 1; i <= m; i++) {
            int cnt = readInt();
            while(cnt-- > 0) {
                int num = readInt();
                list[num].add(i);
            }
        }
        
        int size = m << 1;
        order = new int[size + 1];
        low = new int[size + 1];
        scc = new int[size + 1];
        stack = new int[size + 1];

        List<Integer>[] graph = new ArrayList[size + 1];
        for(int i = 1; i <= size; i++) {
            graph[i] = new ArrayList<>();
            scc[i] = -1;
        }
        
        for(int i = 1; i <= n; i++) {
            int e1 = list[i].get(0);
            int e2 = list[i].get(1);
            
            if(status[i] == 1) {
                createEdge(graph, e1, -e2, m);
                createEdge(graph, -e1, e2, m);
            } else {
                createEdge(graph, e1, e2, m);
                createEdge(graph, -e1, -e2, m);
            }
        }

        tarjan(graph, size);
        boolean res = solve(m);
        System.out.println(res ? 1 : 0);
    }

    private static void createEdge(List<Integer>[] list, int u, int v, int n) {
        list[convert(-u, n)].add(convert(v, n));
        list[convert(-v, n)].add(convert(u, n));
    }

    private static int convert(int a, int n) {
        return a > 0 ? a : -a + n;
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
        int n = 0;
        while(c >= '0' && c <= '9') {
            n = (n << 3)  + (n << 1) + (c & 15);
            c = System.in.read();   
        }
        return n;
    }
}