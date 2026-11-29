
class Solution {

    public int isRev(int n) {
        int rev = 0;
        while (n != 0) {
            rev = rev * 10 + n % 10;
            n = n / 10;
        }
        return rev;
    }

    public boolean isCheck(int n, int nums[]) {
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == n) {
                return false;
            }
        }
        return true;
    }

    public int findMirrorException(int[] nums) {

        for (int i = 0; i < nums.length; i++) {
            int ele = nums[i];
            int ch = isRev(ele);

            if (isCheck(ch, nums)) {
                return ele;
            }
        }
        return -1;
    }
}
