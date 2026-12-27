class Solution {
    public int[] bitonicArray(int n, int l, int r) {
        int range = r - l + 1;
        if (n > 2 * range - 1) {
            return new int[]{-1};
        }
        int peakIndex = Math.max(1, n - range);
        int[] ans = new int[n];
        for (int i = 0; i <= peakIndex; i++) {
            ans[i] = r - peakIndex + i;
        }
        for (int i = 1; i < n - peakIndex; i++) {
            ans[peakIndex + i] = r - i;
        }
        return ans;
    }
}