class Solution {
    public String replaceDigits(String s) {
        char[] ch=s.toCharArray();
        for(int i=1;i<ch.length;i+=2){
            char base=ch[i-1];
            int sh=ch[i]-'0';
            ch[i]=(char)(base+sh);
        }
        return new String(ch);
    }
}