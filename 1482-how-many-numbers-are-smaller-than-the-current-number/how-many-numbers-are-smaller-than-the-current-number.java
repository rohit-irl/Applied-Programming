class Solution {
    public int[] smallerNumbersThanCurrent(int[] nums) {
        int bucket[] = new int[102];
        for(int num : nums){
            bucket[num]++;
        }
        for(int i = 1; i < bucket.length; i++){
            bucket[i] += bucket[i - 1];
        }
        int res[] = new int[nums.length];
        for(int i = 0; i < res.length; i++){
            if(nums[i] == 0){
                res[i] = 0;
            }else{
                res[i] = bucket[nums[i] - 1];
            }
        }
        return res;
    }
}