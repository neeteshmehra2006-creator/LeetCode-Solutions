class Solution {
    public List<Integer> findPeaks(int[] mountain) {
        List<Integer> li = new ArrayList<>();
        int n = mountain.length;

        for (int i = 1; i < n - 1; i++) {
            int ele = mountain[i];
            if (ele > mountain[i - 1] && ele > mountain[i + 1]) {
                li.add(i);
            }
        }
        return li;
    }
}