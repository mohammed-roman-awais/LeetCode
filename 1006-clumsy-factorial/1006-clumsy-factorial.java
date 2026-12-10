class Solution {
    public int clumsy(int n) {
        int ans = 0;
        int i = n;
        int sign = 1;
        while (i > 0) {
            int temp = i;
            if (i - 1 > 0) temp *= i - 1;
            if (i - 2 > 0) temp /= i - 2;
            ans += sign * temp;
            sign = -1;
            i -= 3;
            if (i > 0) {
                ans += i;
                i--;
            }
        }
        return ans;
    }
}