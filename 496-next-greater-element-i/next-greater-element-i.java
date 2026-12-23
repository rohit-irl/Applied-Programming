class Solution {
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
        Stack<Integer> st = new Stack<>();
        HashMap<Integer, Integer> map = new HashMap<>();
        int n1 = nums1.length;
        int n2 = nums2.length;
        int res[] = new int[n1];
        for(int i = 0; i < n2; i++){
            while(!st.isEmpty() && st.peek() < nums2[i]){
                map.put(st.pop(), nums2[i]);
            }
            st.push(nums2[i]);
        }
        for(int i = 0; i < n1; i++){
            res[i] = map.getOrDefault(nums1[i], -1);
        }
        return res;
    }
}