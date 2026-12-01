class Solution {
    public List<Integer> majorityElement(int[] nums) {
        int n = nums.length;
        int num1 = -1;
        int num2 = -1;
        int cnt1  = 0;
        int cnt2=0;
        for(int i=0;i<nums.length;i++){
            if(nums[i]==num1){
                cnt1++;
            }else if(nums[i]==num2){
                cnt2++;
            }else if(cnt1==0){
                num1 = nums[i];
                cnt1 = 1;
            }else if(cnt2==0){
                num2 = nums[i];
                cnt2=1;
            }else{
                cnt1--;
                cnt2--;
            }
        }

        cnt1 = cnt2 = 0;
        for (int num : nums) {
            if (num == num1) {
                cnt1++;
            } else if (num == num2) {
                cnt2++;
            }
        }

        List<Integer> res = new ArrayList<>();
        if (cnt1 > n / 3) res.add(num1);
        if (cnt2 > n / 3) res.add(num2);

        return res;
    }
}