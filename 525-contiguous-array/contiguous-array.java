class Solution {
    public int findMaxLength(int[] nums) {
        int sum=0;
        HashMap<Integer,Integer>map=new HashMap<>();
        int maxlength=0,ans;
        for(int i=0;i<nums.length;i++)
        {
            if(nums[i]==0)
            {
                sum--;
            }
            else{
                sum++;
            }
            map.put(0,-1);
            if(map.containsKey(sum))
            {
                int oldindex=map.get(sum);
                ans=i-oldindex;
                maxlength=Math.max(ans,maxlength);
            }
            else{
                map.put(sum,i);
            }
           
        }
        return maxlength;
    }
}