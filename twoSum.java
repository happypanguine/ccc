import java.util.HashMap;
import java.util.Map;

public class twoSum {
    public static int[] twoSum(int[] nums, int target) {
        int length = nums.length;
        Map<Integer, Integer> map = new HashMap();
        for (int i = 0; i < length; i++) {
            if (map.containsKey(nums[i])) {
                int[] ans = { map.get(nums[i]), i }; 
                return ans;
            } else {
                map.put(target - nums[i], i);
            }
        }

        return null;
    }


    public static void main(String[] args){
        int[] a =  {2,7,11,15};
        int target = 26;
        int[] res = twoSum(a, target);
        System.out.println(res[0] + " " + res[1]);
    }

}