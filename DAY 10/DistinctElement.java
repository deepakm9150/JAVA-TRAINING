import java.util.*;
class DistinctElement {

  ArrayList<Integer> countDistinct(int arr[], int k) {

    HashMap<Integer, Integer> map = new HashMap<>();
    ArrayList<Integer> result = new ArrayList<>();
    int l = 0;

    for (int r = 0; r < arr.length; r++) {
      map.put(arr[r], map.getOrDefault(arr[r], 0) + 1);
      if ((r - l + 1) == k) {

        result.add(map.size());

        if (map.get(arr[l]) == 1) {
          map.remove(arr[l]);
        } else {
          map.put(arr[l], map.get(arr[l]) - 1);
        }
        l++;
      }
    }

    return result;
  }

  public static void main(String args[]) {
    DistinctElement obj = new DistinctElement();
    int arr[] = { 1, 2, 1, 3, 4, 2, 3 };
    int k = 4;
    ArrayList<Integer> result = obj.countDistinct(arr, k);
    System.out.println(result);
  }
}