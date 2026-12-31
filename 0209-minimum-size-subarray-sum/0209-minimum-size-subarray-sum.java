class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        List<Integer> res=new ArrayList<>();
        int low=0,high=0,sum=0,difference=Integer.MAX_VALUE;
        while(high<nums.length){
            sum +=nums[high];
            res.add(nums[high]);
           while(sum >= target){
           difference = Math.min(difference, res.size());
           sum -= nums[low];
           res.remove(0);
           low++;
           }
            high++;
        }
        return difference == Integer.MAX_VALUE ? 0 : difference;
    }
}