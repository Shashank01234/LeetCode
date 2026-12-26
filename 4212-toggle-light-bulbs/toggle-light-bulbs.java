class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        List<Integer> res = new ArrayList<>();

        for(int bulb: bulbs) {
            if(res.contains(bulb)) {
                int in = res.indexOf(bulb);
                res.remove(in);
            }
            else{
                res.add(bulb);
            }
        }
        res.sort(Comparator.naturalOrder());
        return res;
    }
}