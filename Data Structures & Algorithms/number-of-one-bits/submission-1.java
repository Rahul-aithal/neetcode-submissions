class Solution {
    public int hammingWeight(int n) {
        int ones = 1;
        if (n == 0)
            return 0;
        while (n != 1) {
            if (n % 2 == 1) {
                ones++;
            }
            n = n / 2;
        }
        return ones;
    }
}
