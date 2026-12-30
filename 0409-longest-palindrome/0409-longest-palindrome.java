class Solution {
    public int longestPalindrome(String s) {
        HashMap<Character,Integer> map = new HashMap<>();
        for(int i=0;i<s.length();i++){
            if(map.containsKey(s.charAt(i))){
                int f = map.get(s.charAt(i));
                map.put(s.charAt(i),f+1);
            }
            else{
                map.put(s.charAt(i),1);
            }
        }
        int odd = 0 ;
        int even = 0;
        for(char c : map.keySet()){
            if(map.get(c)%2==0){
                even=even+map.get(c);
            }
            else{
                even = even + (map.get(c)-1);
                odd=1;
            }
        }
        return even + odd ; 
    }
}