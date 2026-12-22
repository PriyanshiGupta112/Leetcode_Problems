class Solution {
    public int minDeletion(String s, int k) {
        int[] c=new int[26];
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            c[ch-'a']++;
        }
        int d=0;
        for(int freq:c){
            if(freq>0){
                d++;
            }
        }
        int del=d-k;
        if(del<=0){
            return 0;
        }
        Arrays.sort(c);
        int delete=0;
        int idx=0;
        while(idx<26 && c[idx]==0){
            idx++;
        }
        for(int i=0;i<del;i++){
            delete+=c[idx+i];
        }
        return delete;
    }
}