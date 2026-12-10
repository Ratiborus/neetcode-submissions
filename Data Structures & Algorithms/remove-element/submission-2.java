class Solution {
    public int removeElement(int[] nums, int val) { //[1] 1;
        int l = 0;
        for (int r = 0; r < nums.length; r++) {
            if (nums[r] != val) {
                nums[l++] = nums[r];
            }
        }
        return l;
    }
}