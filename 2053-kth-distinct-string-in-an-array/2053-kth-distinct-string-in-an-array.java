class Solution {
    public String kthDistinct(String[] arr, int k) {
        HashMap<String, Integer> strMap = new HashMap<>();

        for(String w : arr){
            strMap.put(w, strMap.getOrDefault(w, 0) + 1);
        }

        for(String str : arr){
            if(strMap.get(str) == 1){
                k--;
            }
            if(k == 0){
                return str;
            }
        }
        return "";
    }
}