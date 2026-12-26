class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        HashSet<Integer>set=new HashSet<>();
        Collections.sort(bulbs);
        boolean flag=false;
        for(int i=0;i<bulbs.size();i++){
            if(!set.contains(bulbs.get(i))){
                flag=true;
                set.add(bulbs.get(i));
            }
            else{
                flag=false;
                set.remove(bulbs.get(i));
            }
        }
        List<Integer>list=new ArrayList<>();
        for(int i:set){
            list.add(i);
        }
        Collections.sort(list);
        return list;
        
        
    }
}