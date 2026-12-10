class Solution {
    public int missingNumber(int[] nums) {
        boolean zero = false;
        int sum = 0;
        for (int i : nums) {
            if (i == 0)
                zero = true;
            sum += i;
        }
        if (!zero)
            return 0;

        int n = nums.length;
        int sumn = (n * (n + 1))>>1;
        return sumn - sum;
    }
}
