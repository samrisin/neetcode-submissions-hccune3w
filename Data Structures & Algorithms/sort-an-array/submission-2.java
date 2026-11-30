class Solution {
    public int[] sortArray(int[] nums) {
        mergeSort(nums,0,nums.length-1);

        return nums;
    }


    public void mergeSort(int[] nums, int i, int j){
        if(i==j) return;
        if(i<j){
               int mid = (i+j)/2;

               mergeSort(nums,i,mid);
               mergeSort(nums,mid+1,j);;
               merge(nums,i,mid,j);
        }
     

    }


    public void merge(int[]nums, int i,int mid, int j){
        ArrayList<Integer> temp = new ArrayList<>();
        int l = i;
        int r = mid+1;

        while(l<=mid && r<=j){
            if(nums[l]<=nums[r]){
                temp.add(nums[l]);
                    l++;
            }else{
                temp.add(nums[r]);
                r++;
            }
        }

        while(l<=mid){
            temp.add(nums[l]);
            l++;
        }
        while(r<=j){
            temp.add(nums[r]);
            r++;
        }

        for( l =i;l<=j;l++){
            nums[l] = temp.get(l-i);

        }

    }
}