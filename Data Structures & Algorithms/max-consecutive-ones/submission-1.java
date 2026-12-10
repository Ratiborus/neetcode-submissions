class Solution {
    public int findMaxConsecutiveOnes(int[] nums) { // [1], [1, 0, 0, 1, 1]
        int l = 0;
        int r = 0;
        int res = 0;
        int agg = 0;
        while (r < nums.length) { //3 < 5
            if (nums[r++] == 1) { //r = 4
                agg++;
            } else {
                res = agg > res ? agg : res; // 1
                agg = 0;
            }
        }
        res = agg > res ? agg : res;
        return res;
    }
}