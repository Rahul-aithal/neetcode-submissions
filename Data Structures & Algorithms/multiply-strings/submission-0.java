class Solution {
    public String multiply(String num1, String num2) {
        if (num1.equals("0") || num2.equals("0"))
            return "0";

        int[] res = new int[num1.length() + num2.length()];
        Arrays.fill(res, 0);
        num1 = new StringBuilder(num1).reverse().toString();
        num2 = new StringBuilder(num2).reverse().toString();

        for (int i = 0; i < num1.length(); i++) {
            for (int j = 0; j < num2.length(); j++) {
                int digits = (num1.charAt(i) - '0') * (num2.charAt(j) - '0');
                res[i + j] += digits;
                res[i + j + 1] += res[i + j] / 10;
                res[i + j] %= 10;
            }
        }
        int idx = res.length-1;

        while (idx >= 0 && res[idx] == 0) idx--;

        StringBuilder result = new StringBuilder();

        while (idx >= 0) {
            result.append(res[idx]);
            idx--;
        }
        return result.toString();
    }
}
