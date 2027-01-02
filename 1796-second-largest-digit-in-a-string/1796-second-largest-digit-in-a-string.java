class Solution {
    public int secondHighest(String s) {
        int highest = -1;
        int sec_highest = -1;

        for(char ch : s.toCharArray()){
            int val = ch - '0';
            if(val >= 0 && val <= 9){
                if(highest < val){
                    sec_highest = highest;
                    highest = val;
                    continue;
                } else if(val > sec_highest && val != highest){
                    sec_highest = val;
                }
            }
        }

        return sec_highest;
    }
}