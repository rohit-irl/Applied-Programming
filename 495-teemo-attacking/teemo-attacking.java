class Solution {
    public int findPoisonedDuration(int[] timeSeries, int duration) {
        int n = timeSeries.length;
        int res = 0;
        for(int i = 0; i < n - 1; i++){
            res = res + Math.min(duration, timeSeries[i + 1] - timeSeries[i]);
        }
        res = res + duration;
        return res;
    }
}