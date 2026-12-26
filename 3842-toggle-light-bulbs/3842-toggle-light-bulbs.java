class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        ArrayList<Integer> result = new ArrayList<>();

        for(int val : bulbs) {
            if(!result.contains(val)){
                result.add(val);
            } else {
                result.remove(Integer.valueOf(val));
            }
        }

        Collections.sort(result);

        return result;
    }
}