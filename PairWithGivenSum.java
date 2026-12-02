import java.util.HashSet;
import java.util.Set;

public class PairWithGivenSum {

    public static boolean hasPair(int[] arr, int target) {
        Set<Integer> seen = new HashSet<>();
        for (int num : arr) {
            if (seen.contains(target - num)) {
                System.out.println("Pair found: (" + (target - num) + ", " + num + ")");
                return true;
            }
            seen.add(num);
        }
        return false;
    }

    public static void main(String[] args) {
        int[] arr = {8, 4, 1, 6, 10};
        System.out.println(hasPair(arr, 14)); 
        System.out.println(hasPair(arr, 100));
    }
}