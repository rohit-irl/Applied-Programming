class Solution {
    public int totalFruit(int[] fruits) {
        HashMap<Integer, Integer> map = new HashMap<>();
        int n = fruits.length;
        int res = 0;
        int low = 0;
        for(int high = 0; high < n; high++){
            int curr = fruits[high];
            map.put(curr, map.getOrDefault(curr, 0) + 1);
            while(map.size() > 2){
                int left = fruits[low];
                map.put(left, map.get(left) - 1);
                if(map.get(left) == 0){
                    map.remove(left);
                }
                low++;
            }
            res  = Math.max(res, high - low + 1);
        }
        return res;
    }
}