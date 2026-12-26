class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        boolean[] ans = new boolean[101];
        for(int i=0;i<bulbs.size();i++){
            int curr=bulbs.get(i);
            ans[curr]=!ans[curr];
        }
        List<Integer> result = new ArrayList<>();
        for(int i=1;i<=100;i++){
            if(ans[i]==true){
                result.add(i);
            }
        }
        return result;
    }
}