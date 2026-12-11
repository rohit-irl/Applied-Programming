class Solution {
    public List<List<Integer>> fourSum(int[] nums, int target) {
        List<List<Integer>> res = new ArrayList<>();
        int n = nums.length;
        Arrays.sort(nums);
        for(int i = 0; i < n - 3; i++){
            if(i > 0 && nums[i] == nums[i - 1]){
                continue;
            }
            for(int b = i + 1; b < n - 2; b++){
                int c = b + 1;
                int d = n - 1;
                if(b > i + 1 && nums[b] == nums[b - 1]){
                    continue;
                }
            while(c < d){
                long sum = (long) nums[i] + nums[b] + nums[c] + nums[d];
                if(sum == target){
                    res.add(Arrays.asList(nums[i] , nums[b], nums[c], nums[d]));
                    c++;
                    d--;
                    while(c < d && nums[c] == nums[c - 1]){
                        c++;
                    }
                }else if(sum > target){
                    d--;
                    while(c < d && nums[d] == nums[d + 1]){
                        d--;
                    }
                }else{
                    c++;
                }
            }
            }
        }
        return res;
    }
}