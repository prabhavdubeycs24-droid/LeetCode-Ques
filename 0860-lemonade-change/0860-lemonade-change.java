class Solution {
    public boolean lemonadeChange(int[] bills) {
        int n = bills.length;
        int i = 0 ;
        int cf = 0 ;
        int ct = 0 ;
        while(i<n){
            if(bills[i]==5){
                cf++;
            }
            else if(bills[i]==10){
                cf--;
                if(cf<0){
                    return false;
                }
                ct++;
            }
            else{
                cf--;
                if(cf<0){
                    return false;
                }
                if(ct==0){
                    if(cf>0){
                        cf--;
                        cf--;
                        if(cf<0){
                            return false;
                        }
                    }
                    else{
                        return false;
                    }
                }
                else{
                    ct--;
                }
            }
            i++;
        }
        return true;
    }
}