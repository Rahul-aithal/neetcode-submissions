class Solution {
    public int eraseOverlapIntervals(int[][] intervals) {
        int nal = 0;
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[1], b[1]));
        int lastEntered = Integer.MIN_VALUE;
        for (int[] interval : intervals) {
            if (lastEntered > interval[0]) {
                nal++;
                
            }else
            lastEntered  = interval[1];
        }
        return nal;
    }
}
