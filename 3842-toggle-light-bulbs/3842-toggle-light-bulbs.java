class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        int n = bulbs.size();
        boolean[] witch = new boolean[101];
        for(int i=0;i<bulbs.size();i++){
            if(witch[bulbs.get(i)]==true){
                witch[bulbs.get(i)]=false;
            }
            else{
                witch[bulbs.get(i)]=true;
            }
        }
        ArrayList<Integer> al = new ArrayList<>();
        for(int i=bulbs.size()-1;i>=0;i--){
            if(witch[bulbs.get(i)]==true){
                al.add(bulbs.get(i));
            }
        }
        if(al.size()==0){
            return al;
        }
        Collections.sort(al) ; 
        ArrayList<Integer> ans = new ArrayList<>();
        ans.add(al.get(0));
        for(int i=1;i<al.size();i++){
            if(al.get(i)!=ans.get(ans.size()-1)){
                ans.add(al.get(i));
            }
        }
        return ans ; 
    }
}