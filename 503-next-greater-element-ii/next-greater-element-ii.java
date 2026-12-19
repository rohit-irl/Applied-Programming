class Solution {
    public int[] nextGreaterElements(int[] nums) {
        int n = nums.length;
        int res[] = new int[n];
        for(int i = 0; i < n; i++){
            int max = -1;
            for(int j = (i + 1) % n; j != i; j = (j + 1) % n){
                if(nums[j] > nums[i]){
                    max = nums[j];
                    break;
                }
            }
            res[i] = max;
        }
        return res;
    }
}