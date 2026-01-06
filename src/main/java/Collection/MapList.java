package Collection;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * WAJP to store list of elements inside a map, the key of the map should be the
 * value of the list and value of the map should be the sum of the digits of
 * list elements Print the values whos sum of values are greater than 20 from
 * the map
 **/

public class MapList {

	public static void main(String[] args) {

		List<Integer> al = Arrays.asList(56, 123, 4789, 9013);

		Map<Integer, Integer> map = new HashMap<>();

		for (Integer i : al) {
			int temp = i;
			int sum = 0;
			while (temp > 0) {
				int rem = temp % 10;
				sum += rem;
				temp = temp / 10;
			}
			map.put(i, sum);
		}

		for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
			if (entry.getValue() > 20) {
				System.out.println(entry.getKey() + " " + entry.getValue());
			}
		}
	}
}