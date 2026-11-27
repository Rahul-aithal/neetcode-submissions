class Solution {
    public int jump(int[] nums) {
        int jumps = 0;
        int l = 0, r = 0;

        while (r < nums.length - 1) {
            int next = 0;
            int maxVal = Integer.MIN_VALUE;
            for (int i = l; i <= r; i++) {
                if (nums[i] + i >= maxVal) {
                    maxVal = nums[i] +i ;
                }
            }

            l = r + 1;
            // System.out.println(maxVal);
            r = maxVal;
            jumps++;
        }
        return jumps;
    }
}
