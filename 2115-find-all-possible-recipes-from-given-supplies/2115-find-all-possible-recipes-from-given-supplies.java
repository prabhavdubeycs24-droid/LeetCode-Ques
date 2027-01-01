class Solution {
    public List<String> findAllRecipes(String[] rec, List<List<String>> ing, String[] supplies) {
        HashSet<String> set = new HashSet<>();
        for(int i=0;i<supplies.length;i++){
            set.add(supplies[i]);
        }
        ArrayList<String> al = new ArrayList<>();
        while(true){
            boolean changed = false;
            for(int i=0;i<rec.length;i++){
            boolean flag=true;
            for(int j=0;j<ing.get(i).size();j++){
                if(!set.contains(ing.get(i).get(j))){
                    flag=false;
                }
            }
            if(flag && !set.contains(rec[i])){
                al.add(rec[i]);
                set.add(rec[i]);
                changed = true;
            }
            }
            if(!changed){
                break;
            }

        }
        return al;

    }
}