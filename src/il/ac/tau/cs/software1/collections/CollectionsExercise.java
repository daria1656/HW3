package il.ac.tau.cs.software1.collections;

import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;

public class CollectionsExercise {

	/*
	 * @pre: mapsList != null && mapsList.size() > 0
	 * @post: the given list and the maps in it are not changed
	 */
	public static Map<Character, Integer> processDicts(List<Map<Character, Set<String>>> mapsList) { // Question 14
		// We say that a character c is mapped to a string s in a dictionary if c is a key of that dictionary, and s is in the set that is the value of c.
		Map<Character, Map<String, Integer>> counts = new HashMap<>();
		for (Map<Character, Set<String>> dict : mapsList) {
			for (Map.Entry<Character, Set<String>> entry : dict.entrySet()) {
				Character c = entry.getKey();
				counts.putIfAbsent(c, new HashMap<>());
				Map<String, Integer> stringCounts = counts.get(c);

				for (String s : entry.getValue()) {
					stringCounts.put(s, stringCounts.getOrDefault(s, 0) + 1);
            }
		}
	}
		Map<Character, Integer> result = new HashMap<>();
		for (Map.Entry<Character, Map<String, Integer>> entry : counts.entrySet()) {
			int maxCount = 0;
			for (int count : entry.getValue().values()) {
				if (count > maxCount) {
					maxCount = count;
				}
			}
			result.put(entry.getKey(), maxCount);
		}

		return result;
}

	/*
	 * @pre: p is a prime number
	 * @pre: the numbers in lst are not negative
	 * @post: lst is not changed
	 */
	public static List<Integer> weirdSort(List<Integer> lst, int p) { // Question 15
		// which takes a list of non-negative integers and a prime number p, and returns a new list with the same numbers, in a rather unusual order
		List<Integer> sorted = new ArrayList<>(lst);
		Comparator<Integer> comparator = new Comparator<Integer>() {
        @Override
        public int compare(Integer a, Integer b) {
            return Double.compare(Math.cos(a % p), Math.cos(b % p)); // returns 0 if  % p is equal
        }
    };
		Collections.sort(sorted, comparator);
		return sorted;
	}
}
