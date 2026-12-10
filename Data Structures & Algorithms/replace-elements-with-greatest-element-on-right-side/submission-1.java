class Solution {
    public int[] replaceElements(int[] arr) {
        int last = arr.length - 1;
        int max = arr[last];
        for(int r = last-1; r >= 0; r--) {
            int tmp = arr[r];
            arr[r] = max;
            max = tmp > max ? tmp : max;
        }
        arr[last] = -1;
        return arr;
    }
}