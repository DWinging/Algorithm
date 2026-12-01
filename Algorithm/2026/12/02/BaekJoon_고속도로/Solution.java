import java.util.*;
import java.io.*;

class Main {

    static int c;
    
    public static void main(String[] args) throws IOException {
        c = System.in.read();

        int k = readInt();
        int n = readInt();
        int r = readInt();

        ArrayList<int[]>[] list = new ArrayList[n + 1];
        for(int i = 1; i <= n; i++) {
            list[i] = new ArrayList<>();
        }

        for(int i = 0; i < r; i++) {
            int s = readInt();
            int d = readInt();
            int l = readInt();
            int t = readInt();

            list[s].add(new int[]{d, l, t});
        }

        System.out.println(solve(list, k, n, r, 1));
    }

    private static int solve(ArrayList<int[]>[] list, int k, int n, int r, int s) {
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> {
            if(a[1] == b[1]) return a[2] - b[2];
            else return a[1] - b[1];
        });
        pq.add(new int[]{s, 0, 0});

        int[][] visited = new int[n + 1][k + 1];

        for(int i = 2; i <= n; i++) {
            for(int j = 0; j <= k; j++) {
                visited[i][j] = Integer.MAX_VALUE;
            }
        }

        while(!pq.isEmpty()) {
            int[] cur = pq.poll();
            int city = cur[0];
            int len = cur[1];
            int cost = cur[2];

            if(city == n) return len;

            if(visited[city][cost] < len) continue;

            for(int[] next : list[city]) {
                int nextCity = next[0];
                int nextLen = next[1] + len;
                int nextCost = next[2] + cost;

                if(nextCost <= k && visited[nextCity][nextCost] > nextLen) {
                    pq.add(new int[]{nextCity, nextLen, nextCost});
                    visited[nextCity][nextCost] = nextLen;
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