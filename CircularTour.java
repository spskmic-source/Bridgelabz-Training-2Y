import java.util.LinkedList;
import java.util.Queue;

public class CircularTour {

    public static int findStart(int[] petrol, int[] distance) {
        int n = petrol.length;
        Queue<Integer> tour = new LinkedList<>();
        int surplus = 0;
        int next = 0;          
        int visited = 0;

        while (visited < 2 * n) {
            while (tour.size() < n) {
                if (visited >= 2 * n) return -1;
                int idx = next % n;
                surplus += petrol[idx] - distance[idx];
                tour.add(idx);
                next++;
                visited++;
                while (surplus < 0 && !tour.isEmpty()) {
                    int removed = tour.poll();
                    surplus -= petrol[removed] - distance[removed];
                }
            }
            return tour.peek();
        }
        return -1;
    }

    public static void main(String[] args) {
        int[] petrol   = {4, 6, 7, 4};
        int[] distance = {6, 5, 3, 5};
        System.out.println("Start at pump: " + findStart(petrol, distance)); 

        int[] p2 = {2, 3, 4};
        int[] d2 = {3, 4, 5};
        System.out.println("Start at pump: " + findStart(p2, d2));           
    }
}