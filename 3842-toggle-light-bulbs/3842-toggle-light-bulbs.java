class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        boolean bulb[]=new boolean[101];
        List <Integer>list=new ArrayList<>();
        for(int i:bulbs)bulb[i]=!bulb[i];
        for(int j=0;j<=100;j++){
            if(bulb[j]){
                list.add(j);
            }
        }
        return list;
    }
}