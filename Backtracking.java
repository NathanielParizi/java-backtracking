import java.util.ArrayList;
import java.util.List;

public class Backtracking {
    static List<List<Integer>> subsets(int[] values) {
        List<List<Integer>> result = new ArrayList<>();
        collectSubsets(values, 0, new ArrayList<>(), result);
        return result;
    }

    private static void collectSubsets(int[] values, int start, List<Integer> path,
                                       List<List<Integer>> result) {
        result.add(new ArrayList<>(path));
        for (int i = start; i < values.length; i++) {
            path.add(values[i]);
            collectSubsets(values, i + 1, path, result);
            path.remove(path.size() - 1);
        }
    }

    static List<List<Integer>> permutations(int[] values) {
        List<List<Integer>> result = new ArrayList<>();
        permute(values.clone(), 0, result);
        return result;
    }

    private static void permute(int[] values, int start, List<List<Integer>> result) {
        if (start == values.length) {
            List<Integer> order = new ArrayList<>(values.length);
            for (int value : values) order.add(value);
            result.add(order);
            return;
        }
        for (int i = start; i < values.length; i++) {
            swap(values, start, i);
            permute(values, start + 1, result);
            swap(values, start, i);
        }
    }

    private static void swap(int[] values, int i, int j) {
        int temp = values[i];
        values[i] = values[j];
        values[j] = temp;
    }

    static List<List<Integer>> combinations(int[] values, int k) {
        if (k < 0) throw new IllegalArgumentException("k must be nonnegative");
        List<List<Integer>> result = new ArrayList<>();
        choose(values, 0, k, new ArrayList<>(), result);
        return result;
    }

    private static void choose(int[] values, int start, int remaining,
                               List<Integer> path, List<List<Integer>> result) {
        if (remaining == 0) {
            result.add(new ArrayList<>(path));
            return;
        }
        // Leave enough values after i to fill the remaining slots.
        for (int i = start; i <= values.length - remaining; i++) {
            path.add(values[i]);
            choose(values, i + 1, remaining - 1, path, result);
            path.remove(path.size() - 1);
        }
    }

    public static void main(String[] args) {
        System.out.println(subsets(new int[] {1, 2}));
        System.out.println(permutations(new int[] {1, 2}));
        System.out.println(combinations(new int[] {1, 2, 3}, 2));
    }
}
