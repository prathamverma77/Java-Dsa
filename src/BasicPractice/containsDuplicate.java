package BasicPractice;

import java.util.HashSet;
import java.util.Set;

public class containsDuplicate {

    public boolean containsDuplicate(int[] nums) {
        Set<Integer> seen = new HashSet<>();

        for (int num : nums) {
            if (!seen.add(num)) {
                return true;   // add returned false → num already existed
            }
        }

        return false;          // loop finished → all distinct
    }

    public static void main(String[] args) {
        containsDuplicate solver = new containsDuplicate();

        int[] a = {1, 2, 3, 1};
        int[] b = {1, 2, 3, 4};
        int[] c = {1, 1, 1, 3, 3, 4, 3, 2, 4, 2};

        System.out.println(solver.containsDuplicate(a)); // true
        System.out.println(solver.containsDuplicate(b)); // false
        System.out.println(solver.containsDuplicate(c)); // true
    }
}