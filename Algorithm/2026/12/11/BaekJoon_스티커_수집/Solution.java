import java.util.*;
import java.io.*;

class Main {

    static long res;
    static int c;
    
    public static void main(String[] args) throws IOException {
        c = System.in.read();

        int n = readInt();
        int[][] arr = new int[n][2];

        for(int j = 0; j < 2; j++) {
            for(int i = 0; i < n; i++) {
                arr[i][j] = readInt();
            }   
        }

        int w = readInt();

        long holdCost = 0;
        long holdVal = 0;
        int k = readInt();

        while(k-- > 0) {
            int target = readInt();
            holdCost += arr[target][0];
            holdVal += arr[target][1];
        }

        System.out.println(solve(arr, n, w, holdCost, holdVal));
    }

    private static long solve(int[][] arr, int n, int w, long holdCost, long holdVal) {
        if(holdVal >= w) return 0;
        res = Long.MAX_VALUE;
        
        List<long[]> left = new ArrayList<>();
        List<long[]> right = new ArrayList<>();

        int mid = (n >> 1);

        for(int i = 0; i < mid; i++) {
            dfs(left, arr, i, mid, w, arr[i][0], arr[i][1]);
        }

        for(int i = mid; i < n; i++) {
            dfs(right, arr, i, n, w, arr[i][0], arr[i][1]);
        }

        Collections.sort(right, (a, b) -> {
            if(a[1] == b[1]) return Long.compare(b[0], a[0]);
            return Long.compare(a[1], b[1]);
        });
        
        List<long[]> list = new ArrayList<>();
        long min = Long.MAX_VALUE;
        for(int i = right.size() - 1; i >= 0; i--) {
            if(right.get(i)[0] >= min) continue;

            min = right.get(i)[0];
            list.add(right.get(i));
        }

        for(int i = 0; i < left.size(); i++) {
            int idx = binarySearch(list, w - left.get(i)[1]);
            if(idx == -1) continue;
            
            long temp = list.get(idx)[0] + left.get(i)[0];

            if(res > temp) res = temp;
        }

        return res == Long.MAX_VALUE ? -1 : Math.max(0, res - holdCost);
    }

    private static void dfs(List<long[]> list, int[][] arr, int idx, int n, int w, long cost, long val) {
        if(val >= w) {
            if(res > cost) res = cost;
            return;
        }

        list.add(new long[]{cost, val});

        for(int i = idx + 1; i < n; i++) {
            long nextCost = cost + arr[i][0];
            long nextVal = val + arr[i][1];
            
            dfs(list, arr, i, n, w, nextCost, nextVal);
        }
    }

    private static int binarySearch(List<long[]> list, long target) {
        int left = 0, right = list.size() - 1;
        while(left <= right) {
            int mid = (left + right) >> 1;

            if(list.get(mid)[1] >= target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }
        return right;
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