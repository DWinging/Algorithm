import java.util.*;
import java.io.*;

class Main {

    final static int[][] DIST = {{0, 1}, {0, -1}, {1, 0}, {-1, 0}};
    static int c;

    public static void main(String[] args) throws IOException {
        c = System.in.read();

        int n = readInt();
        int t = readInt();
        int ty = readInt() - 1;
        int tx = readInt() - 1;

        int[][] arr = new int[n][n];
        for(int y = 0; y < n; y++) {
            while(c <= ' ') c = System.in.read();
            for(int x = 0; x < n; x++) {
                arr[y][x] = c;
                c = System.in.read();
            }
        }

        System.out.println(solve(arr, n, t, 0, 0, ty, tx));
    }

    private static int solve(int[][] arr, int n, int t, int sy, int sx, int ty, int tx) {
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> {
            return a[2] - b[2];
        });
        pq.add(new int[]{sy, sx, 0, 0});

        int[][][] visited = new int[n][n][2];
        for(int i = 0; i < n; i++) {
            for(int j = 0; j < n; j++) {
                Arrays.fill(visited[i][j], Integer.MAX_VALUE);
            }
        }
        visited[sy][sx][0] = 0;

        int[] temp = new int[2];

        while(!pq.isEmpty()) {
            int[] cur = pq.poll();
            int cy = cur[0];
            int cx = cur[1];
            int ct = cur[2];
            int form = cur[3];

            if(cy == ty && cx == tx) {
                return ct;
            }

            if(visited[cy][cx][form] < ct) continue;

            for(int[] d : DIST) {
                int ny = cy + d[0];
                int nx = cx + d[1];
                int nt = ct + 1;

                if(!check(ny, nx, n)) continue;

                if(visited[ny][nx][0] > nt) {
                    pq.add(new int[]{ny, nx, nt, 0});
                    visited[ny][nx][0] = nt;
                }

                checkPoint(arr, temp, cy, cx, n, d);
                if(temp[0] != -1) {
                    ny = temp[0];
                    nx = temp[1];
                    nt += t * (form ^ 1);

                    if(visited[ny][nx][1] > nt) {
                        pq.add(new int[]{ny, nx, nt, 1});
                        visited[ny][nx][1] = nt;
                    }
                }
            }
        }

        return -1;
    }

    private static void checkPoint(int[][] arr, int[] temp, int y, int x, int n, int[] d) {
        temp[0] = -1;
        temp[1] = -1;

        int ny = y + d[0];
        int nx = x + d[1];

        while(check(ny, nx, n)) {
            if(arr[ny][nx] == '#') {
                temp[0] = ny;
                temp[1] = nx;
                return;
            }

            ny += d[0];
            nx += d[1];
        }
    }

    private static boolean check(int y, int x, int n) {
        return y >= 0 && y < n && x >= 0 && x < n;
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