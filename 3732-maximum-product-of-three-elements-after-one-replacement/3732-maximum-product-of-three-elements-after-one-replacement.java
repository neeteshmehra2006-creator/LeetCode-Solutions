class Solution {
    public long maxProduct(int[] nums) {

        int max1 = Integer.MIN_VALUE;
        int max2 = Integer.MIN_VALUE;

        for (int x : nums) {

            int ele = Math.abs(x);
            if (ele > max1) {
                max2 = max1;
                max1 = ele;
            }
            else if (ele > max2) {
                max2 = ele;
            }
        }
        return (long) max1 * max2 * 100000;
    }
}