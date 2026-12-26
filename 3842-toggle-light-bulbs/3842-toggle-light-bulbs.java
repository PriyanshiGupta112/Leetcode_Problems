class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        List<Integer> list=new ArrayList<>();
        boolean[] on=new boolean[101];
        for(int bulb: bulbs){
            on[bulb]=!on[bulb];
        }
        for(int i=1;i<=100;i++){
            if(on[i]){
                list.add(i);
            }
        }
        return list;
    }
}