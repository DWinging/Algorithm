import java.util.*;
import java.io.*;

class Main {

    static int c;
    
    public static void main(String[] args) throws IOException {
        c = System.in.read();

        int n = readInt();
        int m = readInt();

        int a = readInt();
        int b = readInt();
        int k = readInt();
        int g = readInt();

        int[] forbid = new int[g];
        for(int i = 0; i < g; i++) {
            forbid[i] = readInt();
        }

        int[][] start = new int[n + 1][n + 1];
        int[][] end = new int[n + 1][n + 1];
        int[][] weight = new int[n + 1][n + 1];

        for(int i = 0; i < m; i++) {
            int u = readInt();
            int v = readInt();
            int w = readInt();

            weight[u][v] = w;
            weight[v][u] = w;
        }        

        roadControll(start, end, weight, forbid);

        System.out.println(dijkstra(start, end, weight, a, b, k, n));
    }

    private static void roadControll(int[][] start, int[][] end, int[][] weight, int[] forbid) {
        int time = 0;
        for(int i = 1; i < forbid.length; i++) {
            int s = forbid[i - 1];
            int e = forbid[i];
            start[s][e] = time;
            start[e][s] = time;

            time += weight[s][e];
            end[s][e] = time;
            end[e][s] = time;
        }
    }

    private static int dijkstra(int[][] start, int[][] end, int[][] weight, int a, int b, int k, int n) {
        PriorityQueue<int[]> pq = new PriorityQueue<>((l1, l2) -> {
            return l1[1] - l2[1];
        });
        pq.add(new int[]{a, k});

        int[] visited = new int[n + 1];
        for(int i = 0; i <= n; i++) {
            visited[i] = Integer.MAX_VALUE;
        }
        visited[a] = k;

        while(!pq.isEmpty()) {
            int[] temp = pq.poll();
            int cur = temp[0];
            int time = temp[1];
            
            if(cur == b) return time - k;

            if(visited[cur] < time) continue;

            for(int next = 1; next <= n; next++) {
                if(weight[cur][next] == 0) continue;

                int nextTime = time;
            
                if(start[cur][next] <= time && time < end[cur][next]) {
                    nextTime = end[cur][next];
                }
            
                nextTime += weight[cur][next];
            
                if(visited[next] > nextTime) {
                    pq.add(new int[]{next, nextTime});
                    visited[next] = nextTime;
                }
            }
        }

        return -1;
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