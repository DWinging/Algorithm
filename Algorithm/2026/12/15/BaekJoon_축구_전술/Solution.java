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

        order = new int[SIZE];
        low = new int[SIZE];
        stack = new int[SIZE];
        scc = new int[SIZE];
        cnt = new int[SIZE];

        while(tc-- > 0) {
            int n = readInt();
            int m = readInt();

            List<Integer>[] list = new ArrayList[n];
            for(int i = 0; i < n; i++) {
                list[i] = new ArrayList<>();
                order[i] = low[i] = cnt[i] = 0;
                scc[i] = -1;
            }

            for(int i = 0; i < m; i++) {
                int a = readInt();
                int b = readInt();

                list[a].add(b);
            }

            tarjan(list, n);

            int idx = buildDag(list, n);

            if(idx == -1) {
                sb.append("Confused").append('\n').append('\n');
            } else {
                for(int i = 0; i < n; i++) {
                    if(scc[i] == idx) sb.append(i).append('\n');
                }
                sb.append('\n');
            }
        }

        System.out.print(sb);
    }

    private static void tarjan(List<Integer>[] list, int n) {
        seq = top = sccCnt = 0;

        for(int i = 0; i < n; i++) {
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

    private static int buildDag(List<Integer>[] list, int n) {
        for(int i = 0; i < n; i++) {
            for(int next : list[i]) {
                if(scc[i] != scc[next]) {
                    cnt[scc[next]]++;
                }
            }
        }

        int idx = -1;
        for(int i = 0; i < sccCnt; i++) {
            if(cnt[i] == 0) {
                if(idx == -1) idx = i;
                else return -1;
            }
        }

        return idx;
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