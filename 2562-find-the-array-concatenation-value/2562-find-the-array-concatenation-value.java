class Solution {

    public int isCount(int n) {
        int count = 0;
        while (n != 0) {
            count++;
            n = n / 10;
        }
        return count;
    }

    public long findTheArrayConcVal(int[] nums) {
       int n = nums.length;
        int low = 0;
        int high = n - 1;
        long ans = 0;
        while (low <= high) {
        if (low == high) {
                ans = ans + nums[low];
            }
            else {
                int k = isCount(nums[high]);
                long pow = 1;
                while (k != 0) {
                    pow = pow * 10;
                    k--;
                }
                long value = (long) nums[low] * pow + nums[high];
                ans = ans + value;
            }
            low++;
            high--;
        }
        return ans;
    }
}