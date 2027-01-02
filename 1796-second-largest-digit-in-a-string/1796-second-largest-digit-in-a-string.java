class Solution {
    public int secondHighest(String s) {
        
        TreeSet<Integer>num=new TreeSet<>();
        for(int i=0;i<s.length();i++){
            char c=s.charAt(i);
            if(c>='0' && c<='9'){
                num.add(c-'0');
            }

        }
        if(num.size()<2){
            return -1;
        }
        Iterator<Integer> it = num.descendingIterator();

        it.next(); 
        int secondLargest = it.next();

        return secondLargest;

    }
}