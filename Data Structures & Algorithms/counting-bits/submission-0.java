class Solution {
    public int[] countBits(int n) {
        int[] bits = new int[n + 1];
        for (int i = 0; i <= n; i++) {
            bits[i] = hammingWeight(i);
        }
        return bits;
    }
    public int hammingWeight(int n) {
        int ones = 0;
        if (n == 0)
            return 0;
        while (n > 0) {
            if ((n & 1) == 1) {
                ones++;
            }
            n = n >> 1;
        }
        return ones;
    }
}
