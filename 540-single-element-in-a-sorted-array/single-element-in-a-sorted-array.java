class Solution {
    public int singleNonDuplicate(int[] nums) {
        int n = nums.length;
        int res = 0;
        HashMap<Integer, Integer> map = new HashMap<>();
        for(int i = 0; i < n; i++){
            if(!map.containsKey(nums[i])){
                map.put(nums[i], 1);
            }else{
                map.put(nums[i], map.get(nums[i]) + 1);
            }
        }
        for(int i = 0; i < n; i++){
            if(map.get(nums[i]) == 1){
                res = nums[i];
                break;
            }
        }
        return res;
    }
}