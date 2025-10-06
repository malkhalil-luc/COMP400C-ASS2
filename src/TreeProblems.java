/*
 * *** YOUR NAME GOES HERE / YOUR SECTION NUMBER ***
 *
 * This file contains two short practice problems using TreeSet/TreeMap.
 * Keep your code simple and readable. No extra methods are needed here.
 */

import java.util.*;

public class TreeProblems {

  /**
   * different()
   *
   * Given two sets of integers, return the set of elements that are in
   * exactly one of them (the symmetric difference).
   *
   * Examples:
   *  A = {3,6,7,9}, B = {2,4,6,7}  =>  {2,3,4,9}
   *
   * Return a TreeSet so the result is sorted ascending.
   */
  public static Set<Integer> different(Set<Integer> setA, Set<Integer> setB) {

    // Done: direct iteration.


      Set<Integer> result = new TreeSet<>(setA); // start with A
      for (Integer x : setB) {
          if (!result.add(x)) {
              result.remove(x);
          }
      }
      return result;
  }

  /**
   * removeEven()
   *
   * Given a TreeMap<Integer,String>, remove all pairs where the key is even.
   * Modify the map in place. Keep this neat and safe (no concurrent mod errors).
   */
  public static void removeEven(Map<Integer, String> treeMap) {

    // Done

      for (Integer key : new ArrayList<>(treeMap.keySet())) {
          if (key % 2 == 0) {
              treeMap.remove(key);
          }
      }
      //return; void method.
  }
}
