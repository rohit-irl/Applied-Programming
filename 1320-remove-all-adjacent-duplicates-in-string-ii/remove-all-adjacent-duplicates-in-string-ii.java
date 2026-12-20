class Solution {
    public String removeDuplicates(String s, int k) {
        int n = s.length();
        Stack<int[]> st = new Stack<>();
        for(int i = 0; i < n; i++){
            char ch = s.charAt(i);
            if(st.isEmpty()){
                st.push(new int[]{ch, 1});
                continue;
            }
            if(st.peek()[0] != ch){
                st.push(new int[]{ch, 1});
                continue;
            }
            if(st.peek()[1] < k - 1){
                st.peek()[1]++;
            }else{
                st.pop();
            }
        }
        StringBuilder res = new StringBuilder();
        while(!st.isEmpty()){
            int[] p = st.pop();
            while(p[1]-- > 0){
                res.append((char) p[0]);
            }
        }
        return res.reverse().toString();
    }
}
