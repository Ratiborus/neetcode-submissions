class Solution {
    // n = 5
    // 1 +  1 + 1
    //        \ 2
    //    \ 2 + 1
    //        \ 2
    // 2 + 1
    //   \ 2
    public int climbStairs(int n) {
        if (n <= 0) {
            return 0;
        }
        int[] mem = new int[n + 1];
        cl(n, mem);
        return mem[n];
    }

    private int cl(int n, int[] mem) {
        if (n == 0) {
            return 1;
        }
        if (n < 0) {
            return 0;
        }
        if (mem[n] > 0) {
            return mem[n];
        }
        int a = cl(n - 1, mem);
        int b = cl(n - 2, mem);
        mem[n] = a + b;
        return mem[n];
    }
}
