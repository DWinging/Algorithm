import java.util.*;
import java.io.*;

class Main {

    static List<Integer>[] list;
    static int[][] capacity, flow;
    static int[] parents;
    static int c;
    
    public static void main(String[] args) throws IOException {
        c = System.in.read();

        int n = readInt();
        int m = readInt();

        capacity = new int[n + 1][n + 1];
        flow = new int[n + 1][n + 1];
        parents = new int[n + 1];
        
        list = new ArrayList[n + 1];
        for(int i = 1; i <= n; i++) {
            list[i] = new ArrayList<>();
        }

        for(int i = 0; i < m; i++) {
            int u = readInt();
            int v = readInt();

            list[u].add(v);
            list[v].add(u);

            capacity[u][v] += 1;
        }

        int source = 1;
        int sink = 2;
        System.out.println(maxFlow(source, sink));        
    }

    private static int maxFlow(int source, int sink) {
        int total = 0;

        while(true) {
            Arrays.fill(parents, -1);

            Queue<Integer> que = new ArrayDeque<>();
            que.add(source);
            parents[source] = source;

            while(!que.isEmpty() && parents[sink] == -1) {
                int u = que.poll();
                for(int v : list[u]) {
                    if(parents[v] != -1) continue;
                    if(capacity[u][v] - flow[u][v] <= 0) continue;

                    parents[v] = u;
                    que.add(v);

                    if(v == sink) break;
                }
            }

            if(parents[sink] == -1) break;

            int amount = Integer.MAX_VALUE;

            for(int v = sink; v != source; v = parents[v]) {
                int u = parents[v];

                amount = Math.min(amount, capacity[u][v] - flow[u][v]);
            }

            for(int v = sink; v != source; v = parents[v]) {
                int u = parents[v];

                flow[u][v] += amount;
                flow[v][u] -= amount;
            }

            total += amount;
        }

        return total;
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