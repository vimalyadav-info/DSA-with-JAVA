import java.util.*;

class _15_3Sum {
    public List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>>ans= new ArrayList<>();
        Set<List<Integer>>st= new HashSet<>();
        int n= nums.length;
        Arrays.sort(nums);
        for(int i= 0; i<nums.length; i++){
            int j=i+1;
            int k=n-1;
            while(j<k){
                int sum= nums[i]+ nums[j]+ nums[k];
                if(sum>0){
                    k--;
                }
                else if(sum<0){
                    j++;
                }// sum= target
                else{
                    List<Integer>temp= new ArrayList<>();
                    temp.add(nums[i]);
                    temp.add(nums[j]);
                    temp.add(nums[k]);
                    st.add(temp);
                    j++;
                    k--;
                }
            }
        }
        // iterate on all type unique List present in the set and store them in ans.
        for(List<Integer>curr : st){
            ans.add( curr);
        }
        return ans;
   }
}