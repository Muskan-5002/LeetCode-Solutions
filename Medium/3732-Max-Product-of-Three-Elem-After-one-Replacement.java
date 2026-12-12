import java.util.*;
class Solution {
    public long maxProduct(int[] nums) {
        Arrays.sort(nums);

        int n = nums.length;

        long a = Math.abs((long) nums[0] * nums[1]);
        long b = Math.abs((long) nums[0] * nums[n - 1]);
        long c = Math.abs((long) nums[n - 2] * nums[n - 1]);

        long max = Math.max(a, Math.max(b, c));

        return max * 100000L;
    }
}
