class Solution {
    public int largestRectangleArea(int[] heights) {
        int n=heights.length;
        int max=0;
        Stack<Integer> st=new Stack<>();
        for(int i=0;i<=n;i++){
            int curr;
            if(i==n){
                curr=0;
            }
            else{
                curr=heights[i];
            }
            while(!st.isEmpty() && curr<heights[st.peek()]){
                int h=heights[st.pop()];
                int l;
                if(st.isEmpty()){
                    l=-1;
                }
                else{
                    l = st.peek();
                }
                int w=i-l-1;
                max=Math.max(max,h*w);
            }
            st.push(i);
        }
        return max;
    }
}