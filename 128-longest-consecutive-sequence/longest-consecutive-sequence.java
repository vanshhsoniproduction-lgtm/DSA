
class Solution {
    public int longestConsecutive(int[] nums) {
        HashSet<Integer> set = new HashSet<>();
        int ans = 0;
        for(int num : nums){
            set.add(num);
        }
        if(set.isEmpty()==true){return 0;}
for(int ele : set){

    if(!set.contains(ele - 1)){

        int current = ele;
        int count = 1;

        while(set.contains(current + 1)){
            current++;
            count++;
        }

        ans = Math.max(ans, count);
    }
}
        return ans;

    }
}
