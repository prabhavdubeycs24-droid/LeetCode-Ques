class Solution {
    public String kthDistinct(String[] arr, int k) {
        HashMap<String,Integer> map = new HashMap<>();
        int n = arr.length;
        for(int i=0;i<n;i++){
            if(map.containsKey(arr[i])){
                int f=map.get(arr[i]);
                map.put(arr[i],f+1);
            }
            else{
                map.put(arr[i],1);
            }
        }
        int a = 0 ; 
        int i = 0 ; 
        while(i<n && a!=k){
            if(map.get(arr[i])==1){
                a++;
                if(a==k){
                    return arr[i];
                }
            }
            i++;
        }
        return "";

    }
}