import java.util.*;
import java.io.*;

class Main {

    static int c;
    
    public static void main(String[] args) throws IOException {
        c = System.in.read();

        int n = readInt();
        int w = readInt();

        int[] arr = new int[n];
        for(int i = 0; i < n; i++) {
            arr[i] = readInt();
        }

        List<Integer> left = new ArrayList<>();
        List<Integer> right = new ArrayList<>();

        int mid = n >> 1;
        for(int i = 0; i < mid; i++) {
            dfs(left, arr, i, arr[i], mid, w);
        }

        for(int i = mid; i < n; i++) {
            dfs(right, arr, i, arr[i], n, w);
        }
        
        Collections.sort(right);

        long res = 1 + right.size();
        for(int i : left) {
            if(i > w) continue;
            
            int cnt = binarySearch(right, w, w - i);
            res += cnt + 1;
        }

        System.out.println(res);
    }

    private static void dfs(List<Integer> list, int[] arr, int idx, int val, int n, int w) {
        if(val > w) return;

        list.add(val);

        for(int i = idx + 1; i < n; i++) {
            int nextVal = val + arr[i];
            dfs(list, arr, i, nextVal, n, w);
        }
    }

    private static int binarySearch(List<Integer> list, int w, int target) {
        int left = 0, right = list.size();

        while(left < right) {
            int mid = (right + left) >> 1;

            if(list.get(mid) <= target) {
                left = mid + 1;
            } else {
                right = mid;
            }
        }

        return left;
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