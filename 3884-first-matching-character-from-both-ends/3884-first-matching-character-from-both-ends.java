class Solution {
    public int firstMatchingIndex(String s) {
        int n=s.length();
        for(int i=0;i<n;i++){
            char c=s.charAt(i);
            char ch=s.charAt(n-i-1);
            if(c==ch){
                return i;
            }
        }
        return -1;
    }
}