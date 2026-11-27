class Solution {
    public boolean mergeTriplets(int[][] triplets, int[] t) {
        int n = triplets.length;
        boolean[] f = new boolean [3];

        for (int i = 0; i < n; i++) {
            if (t[0] >= triplets[i][0] && t[1] >= triplets[i][1] && t[2] >= triplets[i][2]) {
                for (int j = 0; j < 3; j++) {
                    if (t[j] == triplets[i][j]) {
                        f[j] = true;
                    }
                }
            }
        }

        for (boolean i : f) {
            if (!i)
                return i;
        }
        return true;
    }
}
