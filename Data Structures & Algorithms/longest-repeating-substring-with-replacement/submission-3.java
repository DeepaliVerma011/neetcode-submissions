class Solution {
    public int characterReplacement(String s, int k) {
        
        int left=0;
        int right=0;
        int maxlen=0;
        int maxfreq=0;
        HashMap<Character,Integer> hm=new HashMap<>();
        while(right<s.length()){

         hm.put(s.charAt(right),hm.getOrDefault(s.charAt(right),0)+1);
         maxfreq=Math.max(maxfreq,hm.get(s.charAt(right)));

         if((right-left+1)-maxfreq>k){
            hm.put(s.charAt(left),hm.get(s.charAt(left))-1);
            left++;
         }

         maxlen=Math.max(maxlen,right-left+1);
         right++;

        }

        return maxlen;
    }
}