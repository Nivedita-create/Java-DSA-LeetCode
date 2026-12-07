class Solution {
    public int threeSumClosest(int[] nums, int target) {
        if(nums == null || nums.length < 3){
            return 0;
        }
        int resultSum = nums[0] + nums[1] + nums[2];
        Arrays.sort(nums);
        int minDifference = Integer.MAX_VALUE;
        for(int i = 0; i< nums.length - 2;  i++){
            int left = i +1;
            int right = nums.length -1;
            while(left < right){
                int sum = nums[i] + nums[left] + nums[right];
                if(sum == target){
                    return sum;
                }
                else if(sum < target){
                    left++;
                }
                else{
                    right--;
                }
                int differenceToTarget = Math.abs(sum - target);
                if(differenceToTarget < minDifference){
                    minDifference = differenceToTarget;
                    resultSum =sum;
                }
            }
        }
        return resultSum;
    }
}