class Solution {
    public int reverse(int x) {
        if (x == 0)
            return 0;
        return x > 0 ? compare(x, Integer.MAX_VALUE) : compare(x, Integer.MIN_VALUE);
    }
    public int compare(int x, int max) {
        int reverse = 0;
        int lastMax = max % 10;
        while (x != 0) {
            int lastx = x % 10;
            if (x > 0) {
                if (reverse > max / 10)
                    return 0;
                else if (reverse == max / 10 && lastx > lastMax)
                    return 0;
            } else {
                if (reverse < max / 10)
                    return 0;
                else if (reverse == max / 10 && lastx < lastMax)
                    return 0;
            }
            reverse = (reverse * 10) + lastx;
            x = x / 10;
        }
        return reverse;
    }
}
