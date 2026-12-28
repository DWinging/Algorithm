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
        int k = readInt();
        int d = readInt();

        int size = n + d + 2;

        capacity = new int[size][size];
        flow = new int[size][size];
        parents = new int[size];
        
        list = new ArrayList[size];
        for(int i = 0; i < size; i++) {
            list[i] = new ArrayList<>();
        }

        int source = 0;
        int sink = n + d + 1;
        
        for(int i = 1; i <= d; i++) {
            int val = readInt();

            list[source].add(i);
            list[i].add(source);
            
            capacity[source][i] += val;
        }

        for(int i = d + 1; i <= d + n; i++) {
            int cnt = readInt();

            while(cnt-- > 0) {
                int idx = readInt();
                list[idx].add(i);
                list[i].add(idx);
                capacity[idx][i] += 1;
            }

            list[i].add(sink);
            list[sink].add(i);
            capacity[i][sink] = k;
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