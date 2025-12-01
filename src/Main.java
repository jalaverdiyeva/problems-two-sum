
import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        Solution solution=new Solution();

        //test1
        int[]nums1={2,7,11,15};
        int target1=9;
        int[]result1=solution.twoSum(nums1,target1);
        System.out.println("test 1: "+Arrays.toString(result1));//[0, 1]

        //test2
        int[]nums2={3, 2, 4};
        int target2=6;
        int[]result2=solution.twoSum(nums2, target2);
        System.out.println("test 2: "+Arrays.toString(result2));//[1, 2]

        //test3
        int[]nums3={3,3};
        int target3=6;
        int[]result3=solution.twoSum(nums3,target3);
        System.out.println("test 3: "+Arrays.toString(result3));//[0, 1]
    }
}
