class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        // HashSet<Integer>set=new HashSet<>();
        // Collections.sort(bulbs);
        // boolean flag=false;
        // for(int i=0;i<bulbs.size();i++){
        //     if(!set.contains(bulbs.get(i))){
        //         flag=true;
        //         set.add(bulbs.get(i));
        //     }
        //     else{
        //         flag=false;
        //         set.remove(bulbs.get(i));
        //     }
        // }
        // List<Integer>list=new ArrayList<>();
        // for(int i:set){
        //     list.add(i);
        // }
        // Collections.sort(list);
        // return list;
        

//         Collections.sort(bulbs);
//         int count=1;
//         List<Integer>list=new ArrayList<>();
//         HashMap<Integer,Integer>map=new HashMap<>();
//         for(int i=0;i<bulbs.size();i++){
//             map.put(bulbs.get(i),map.getOrDefault(bulbs.get(i),0)+1);

//         }
//         for(int num:map.keySet()){
//             int val=map.get(num);
//             if(val%2!=0){
//                 list.add(num);
//             }
//         }
//         Collections.sort(list);
//         return list;
//     }
// }
 HashSet<Integer>set=new HashSet<>();
 
  for(int i:bulbs){
    if(!set.add(i)){
        set.remove(i);
    }
  }
   List<Integer>list=new ArrayList<>(set);
   Collections.sort(list);
   return list;
    
    }
}