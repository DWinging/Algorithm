import java.io.*;

class Main {

    static int c;

    public static void main(String[] args) throws IOException {
        c = System.in.read();

        int n = readInt();
        int m = readInt();

        int[] arr = new int[m];
        for(int i = 0; i < m; i++) {
            arr[i] = readInt();
        }

        long time = binarySearch(arr, n, m);
        System.out.println(solve(arr, time, n, m));
    }

    private static long binarySearch(int[] arr, int n, int m) {
        long left = 0, right = n * 30L;
        long res = 0;

        while(left <= right) {
            long mid = (left + right) >> 1;

            if(check(arr, mid, n, m)) {
                res = mid;
                right = mid - 1;
            } else {
                left = mid + 1;
            }
        }

        return res;
    }

    private static boolean check(int[] arr, long target, int n, int m) {
        long cnt = 0;

        for(int i = 0; i < m; i++) {
            cnt += target / arr[i] + 1;
        }

        return n <= cnt;
    }

    private static int solve(int[] arr, long time, int n, int m) {
        if(time == 0) return n;

        for(int i = 0; i < m; i++) {
            n -= (int)((time - 1) / arr[i] + 1);
        }

        for(int i = 0; i < m; i++) {
            if(time % arr[i] == 0 && --n == 0) {
                return i + 1;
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