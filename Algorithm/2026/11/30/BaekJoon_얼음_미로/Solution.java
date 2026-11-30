import java.util.*;
import java.io.*;

class Main {

    static int[][] DIST = {{0, 1}, {0, -1}, {1, 0}, {-1, 0}};
    static int c;    
    
    public static void main(String[] args) throws IOException {
        c = System.in.read();

        int h = readInt();
        int w = readInt();

        char[][] arr = new char[w][h];
        int y = 0, x = 0;
        for(int i = 0; i < w; i++) {
            while(c <= ' ') c = System.in.read();
            for(int j = 0; j < h; j++) {
                arr[i][j] = (char) c;
                c = System.in.read();

                if(arr[i][j] == 'T') {
                    y = i;
                    x = j;   
                    arr[i][j] = '0';
                }
            }
        }

        System.out.println(solve(arr, y, x, w, h));
    }

    private static int solve(char[][] arr, int y, int x, int w, int h) {
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> { return a[2] - b[2]; });
        pq.add(new int[]{y, x, 0});

        int[][] visited = new int[w][h];
        for(int i = 0; i < w; i++) {
            for(int j = 0; j < h; j++) {
                visited[i][j] = Integer.MAX_VALUE;
            }
        }
        visited[y][x] = 0;

        int[] temp = new int[3];

        while(!pq.isEmpty()) {
            int[] cur = pq.poll();
            int cy = cur[0];
            int cx = cur[1];
            int ct = cur[2];

            if(arr[cy][cx] == 'E') return ct;

            if(visited[cy][cx] < ct) continue;

            for(int[] d : DIST) {
                check(arr, temp, cy, cx, d, w, h);
                int ny = temp[0];
                int nx = temp[1];
                int nt = temp[2] + ct;
                if(temp[2] > -1 && nt < visited[ny][nx]) {
                    pq.add(new int[]{ny, nx, nt});
                    visited[ny][nx] = nt;
                }
            }
        }

        return -1;
    }

    private static void check(char[][] arr, int[] temp, int y, int x, int[] d, int w, int h) {
        int ny = y + d[0];
        int nx = x + d[1];
        int time = 0;
        while(0 <= ny && ny < w && 0 <= nx && nx < h && arr[ny][nx] != 'H') {
            if(arr[ny][nx] == 'R') {
                temp[0] = ny - d[0];
                temp[1] = nx - d[1];
                temp[2] = time;
                return;
            }
            else if(arr[ny][nx] == 'E') {
                temp[0] = ny;
                temp[1] = nx;
                temp[2] = time;
                return;
            }

            time += arr[ny][nx] - '0';
            ny += d[0];
            nx += d[1];
        }

        temp[2] = -1;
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