package Lab;

import java.util.*;

public class SubsetSum {

    public static boolean solve(int[] nums, int target) {
        int n = nums.length;

        Set<Integer> mandatorySet = new HashSet<>();
        Set<Integer> forbidden = new HashSet<>();
        int mandatorySum = 0;

        for (int i = 0; i < n; i++) {
            if (nums[i] % 3 == 0) {
                mandatorySet.add(i);
                mandatorySum += nums[i];
            }
        }

        for (int i = 0; i < n - 1; i++) {
            if (nums[i] % 2 == 0 && nums[i + 1] % 2 == 0) {
                forbidden.add(i);
            }
        }

        for (int i : mandatorySet) {
            if (forbidden.contains(i)) {
                return false;
            }
        }

        List<Integer> optional = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            if (!mandatorySet.contains(i) && !forbidden.contains(i)) {
                optional.add(nums[i]);
            }
        }

        int remaining = target - mandatorySum;

        if (remaining < 0)
            return false;
        if (remaining == 0)
            return true;

        boolean[] possible = new boolean[remaining + 1];
        possible[0] = true;

        for (int x : optional) {
            for (int s = remaining; s >= x; s--) {
                if (possible[s - x]) {
                    possible[s] = true;
                }
            }
        }

        return possible[remaining];
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] nums = new int[n];

        for (int i = 0; i < n; i++) {
            nums[i] = sc.nextInt();
        }

        int target = sc.nextInt();

        System.out.println(solve(nums, target) ? "true" : "false");
    }
}