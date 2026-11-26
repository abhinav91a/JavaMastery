import java.util.Arrays;

public class Main {

    public static void main(String[] args) {

        int[] nums = {2, 11, 1, 15, 7, 8, 9};
        int target = 9;
        int[] result = TwoSum.TwoNumberAdd(nums, target);

        System.out.println(Arrays.toString(result));

    }
}