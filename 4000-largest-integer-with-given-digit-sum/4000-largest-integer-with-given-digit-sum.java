class Solution {

    public int isSum(int n) {
        int sum = 0;

        while(n != 0) {
            int rem = n % 10;
            sum += rem;
            n = n / 10;
        }

        return sum;
    }

    public int isCheck(int low, int high, int s) {

        for(int i = high - 1; i >= low; i--) {
            if(isSum(i) == s) {
                return i;
            }
        }

        return -1;
    }

    public int largestInteger(int n, int s) {

        if(s > 9 * n) return -1;
        if(s == 0) return 0;

        int st = 1;

        for(int i = 1; i < n; i++) {
            st *= 10;
        }

        int en = st * 10;

        return isCheck(st, en, s);
    }
}
