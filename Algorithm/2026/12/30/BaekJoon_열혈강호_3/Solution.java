import java.util.*;
import java.io.*;

class Main {

    static List<Integer>[] graph;
    static int[][] capacity, flow;
    static int[] parents;
    static int c;
    
    public static void main(String[] args) throws IOException {
        c = System.in.read();

        int n = readInt();
        int m = readInt();
        int k = readInt();

        int size = n + m + 2;
        graph = new List[size + 1];
        for(int i = 0; i <= size; i++) {
            graph[i] = new ArrayList<>();
        }

        capacity = new int[size + 1][size + 1];
        flow = new int[size + 1][size + 1];
        parents = new int[size + 1];

        int source = 0, sink = n + m + 1, temp = n + m + 2;

        graph[source].add(temp);
        graph[temp].add(source);
        capacity[source][temp] += k;
        
        for(int i = 1; i <= n; i++) {
            graph[temp].add(i);
            graph[i].add(temp);

            capacity[temp][i] += 1;

            graph[source].add(i);
            graph[i].add(source);

            capacity[source][i] += 1;
        }

        for(int i = 1; i <= n; i++) {
            int cnt = readInt();
            while(cnt-- > 0) {
                int val = readInt() + n;

                graph[i].add(val);
                graph[val].add(i);

                capacity[i][val] += 1;
            }
        }

        for(int i = n + 1; i <= n + m; i++) {
            graph[i].add(sink);
            graph[sink].add(i);

            capacity[i][sink] += 1;
        }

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

                for(int v : graph[u]) {
                    if(parents[v] != -1) continue;
                    if(capacity[u][v] - flow[u][v] <= 0) continue;

                    que.add(v);
                    parents[v] = u;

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