class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        List<Integer> l=new ArrayList<>();
        for(int i=0;i<bulbs.size();i++){
            if(!l.contains(bulbs.get(i))){
                l.add(bulbs.get(i));
            }else{
                l.remove(bulbs.get(i));
            }
        }
        Collections.sort(l);
        return l;
    }
}
