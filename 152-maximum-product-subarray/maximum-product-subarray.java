
class Solution {
    public int maxProduct(int[] nums) {
        int minprod = nums[0];
        int maxprod = nums[0];
        int ans = nums[0];
        for (int i = 1; i < nums.length; i++) {
            int curr = nums[i];
            int a = curr * minprod;
            int b = curr * maxprod;
            int oldmin = minprod;
            int oldmax = maxprod;
            maxprod = Math.max(curr, Math.max(a, b));
            minprod = Math.min(curr, Math.min(a, b));
            ans = Math.max(ans, maxprod);
        }

        return ans;
    }
}
