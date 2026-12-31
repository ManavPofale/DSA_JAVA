class Solution {
    public List<List<Integer>> permuteUnique(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>();
        // int n=nums.length;
        Arrays.sort(nums); // for removing duplicates
        boolean[] check = new boolean[nums.length];
        backtrack(nums, check, new ArrayList<>(), ans);
        return ans;
    }
    private void backtrack(int[] nums, boolean[] check, List<Integer> curr, List<List<Integer>> ans){
        if(curr.size()==nums.length){
            ans.add(new ArrayList<>(curr));
        }
        for(int i=0;i<nums.length;i++){
            if(!check[i]){
                check[i]=true;
                curr.add(nums[i]);
                backtrack(nums, check, curr, ans);
                curr.remove(curr.size()-1);
                check[i]=false;
                while(i<nums.length-1 && nums[i]==nums[i+1]){  // removing && ignoring duplicates
                    i++;
                }
            }
        }
    }
}