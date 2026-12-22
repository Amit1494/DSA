class Solution {
    public int minDeletion(String s, int k) {
        HashMap<Character,Integer> hash=new HashMap<>();
        for(char ch:s.toCharArray()){
            hash.put(ch,hash.getOrDefault(ch,0)+1);
        }
        int count=hash.size();
        List<Character> list=new ArrayList<>(hash.keySet());
        list.sort((a,b)->hash.get(a)-hash.get(b));
        int result=0;
        int removedCharacter=count-k;
        if(removedCharacter<=0)return result;
        else {
              for (int i = 0; i < removedCharacter; i++) {
            result += hash.get(list.get(i));
        }
        }
        return result;



        
    } 
}