package backtracking;

import java.util.*;

/**
 * 2. COMBINATION SUM - unique combinations summing to target, numbers reusable
 */
public class CombinationSum {

    // BASIC: generate all combinations with repetition up to a length bound, filter valid -> very wasteful
    public List<List<Integer>> combinationSumBasic(int[] candidates, int target) {
        Set<List<Integer>> results = new LinkedHashSet<>();
        generateAllCombosWithRepeat(candidates, target, new ArrayList<>(), results, 0);
        return new ArrayList<>(results);
    }
    
    private void generateAllCombosWithRepeat(int[] candidates, int target, List<Integer> curr,
                                              Set<List<Integer>> results, int sum) {
        if (sum == target) {
            List<Integer> sorted = new ArrayList<>(curr);
            Collections.sort(sorted);
            results.add(sorted);
            return;
        }
        if (sum > target || curr.size() > 30) return; // arbitrary depth guard against runaway recursion
        for (int c : candidates) {
            curr.add(c);
            generateAllCombosWithRepeat(candidates, target, curr, results, sum + c);
            curr.remove(curr.size() - 1);
        }
    }

    // ADVANCED: backtracking with sorted candidates + pruning on sum, but re-tries same start index inefficiently
    public List<List<Integer>> combinationSumAdvanced(int[] candidates, int target) {
        Arrays.sort(candidates);
        List<List<Integer>> result = new ArrayList<>();
        backtrackCombSum(candidates, target, 0, new ArrayList<>(), result, 0);
        return result;
    }
    
    private void backtrackCombSum(int[] candidates, int target, int start, List<Integer> curr,
                                   List<List<Integer>> result, int sum) {
        if (sum == target) {
            result.add(new ArrayList<>(curr));
            return;
        }
        if (sum > target) return;
        for (int i = start; i < candidates.length; i++) {
            curr.add(candidates[i]);
            backtrackCombSum(candidates, target, i, curr, result, sum + candidates[i]); // i not i+1: reuse allowed
            curr.remove(curr.size() - 1);
        }
    }

    // OPTIMAL: backtracking with sorted candidates + early break once candidate exceeds remaining target -> pruned search
    public List<List<Integer>> combinationSumOptimal(int[] candidates, int target) {
        Arrays.sort(candidates); // sorting enables early termination
        List<List<Integer>> result = new ArrayList<>();
        backtrackOptimal(candidates, target, 0, new ArrayList<>(), result);
        return result;
    }
    
    private void backtrackOptimal(int[] candidates, int remaining, int start, List<Integer> curr,
                                   List<List<Integer>> result) {
        if (remaining == 0) {
            result.add(new ArrayList<>(curr));
            return;
        }
        for (int i = start; i < candidates.length; i++) {
            if (candidates[i] > remaining) break; // sorted array: no point trying bigger candidates
            curr.add(candidates[i]);
            backtrackOptimal(candidates, remaining - candidates[i], i, curr, result); // i allows reuse
            curr.remove(curr.size() - 1);
        }
    }
}
