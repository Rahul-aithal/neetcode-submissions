class Solution {
    public double myPow(double x, int n) {
        if (n == 0)
            return 1;
        if (x == 0)
            return 0;
        double res = myPow(x, Math.abs(n / 2));
        res = res * res;
        if ((n & 1) == 1)
            res *= x;
        if (n >= 0)
            return res;
        else
            return 1 / res;
    }
}
