06/01/2025
1161. Maximum Level Sum of a Binary Tree (LEETCODE)(return the level which has maxsum)
https://leetcode.com/problems/maximum-level-sum-of-a-binary-tree/
import java.util.*;
class Solution {
    public int maxLevelSum(TreeNode root) {

        Queue<TreeNode> queue = new LinkedList<>();// but in Linkedlist both offer and add behave same
        queue.offer(root);// can be used queue.add(root) throw this if insertion failed it throws an exception but while using offer it return FALSE

        int level = 1;
        int maxLevel = 1;
        int maxSum = Integer.MIN_VALUE;

        while (!queue.isEmpty()) { // cannot be used (queue != null) becoz queue is an object cannot be null in any time
            int size = queue.size();
            int currentSum = 0;

            for (int i = 0; i < size; i++) {
                TreeNode node = queue.poll();// return the top most element
                currentSum += node.val;// adding the value to the sum

                if (node.left != null) queue.offer(node.left);
                if (node.right != null) queue.offer(node.right);
            }

            if (currentSum > maxSum) {
                maxSum = currentSum;
                maxLevel = level;
            }

            level++;
        }

        return maxLevel;
    }
}

MAX XOR SUBARRAY OF SIZE K (GFG)
https://www.geeksforgeeks.org/problems/max-xor-subarray-of-size-k/1
class Solution {
    public int maxSubarrayXOR(int[] arr, int k) {
        // code here
        int windowxor = 0;
        for(int i = 0; i < k; i++){
            windowxor ^= arr[i];
        }
        
        int totalxor = windowxor;
        
        for(int i = k; i < arr.length; i++){
            windowxor ^= arr[i]; //a ^ a = 0 , a ^ 0 = a - XOR PROPERTIES
            windowxor ^= arr[i-k];// to remove xor we are again doing xor opertatin with it , it will get canceled out
            
            totalxor = Math.max(windowxor, totalxor);
        }
        return totalxor;
    }
}

136. Single Number(LEET CODE) - only one element in the array is not repeated and all the other elements are repeated exactly 2 times
https://leetcode.com/problems/single-number/

class Solution {
    public int singleNumber(int[] nums) {
        int n = nums.length;
        Arrays.sort(nums);
        if(n == 1){
            return nums[0];
        }
        for(int i = 0; i < n-1; i+=2){
            if(nums[i] != nums[i+1]){
                return nums[i];
            }
        }
        return nums[n-1];// if the last element has the answer it should return it
        
    }
}

07/01/2025

1339. Maximum Product of Splitted Binary Tree(LEETCODE) - returning the maxproduct of the two subarrays which the binary tree is splited into 2

/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {

    long totalSum = 0;
    long maxProduct = 0;
    static final int MOD = 1_000_000_007;

    public int maxProduct(TreeNode root) {// treenode is a method used in binary tree which has left and right node

        // Step 1: get total sum of the tree
        totalSum = dfsTotal(root);

        // Step 2: calculate max product
        dfsSubtree(root);

        return (int)(maxProduct % MOD); // to convert into int
    }

    // DFS to calculate total sum
    private long dfsTotal(TreeNode node) {
        if (node == null) return 0;

        return node.val + dfsTotal(node.left) + dfsTotal(node.right);
    }

    // DFS to calculate subtree sums and max product
    private long dfsSubtree(TreeNode node) {
        if (node == null) return 0;

        long left = dfsSubtree(node.left);
        long right = dfsSubtree(node.right);

        long subtreeSum = node.val + left + right;

        long product = subtreeSum * (totalSum - subtreeSum);
        maxProduct = Math.max(maxProduct, product);

        return subtreeSum;
    }
}

Count distinct elements in every window(GFG) - using sliding window return all the distinct elements in windows

import java.util.*;

class Solution {
    ArrayList<Integer> countDistinct(int arr[], int k) {
        ArrayList<Integer> result = new ArrayList<>();// creation of array list which only allows integers
        HashMap<Integer, Integer> map = new HashMap<>();
        int n = arr.length;
        
        for(int i = 0; i < k; i++){
            map.put(arr[i] , map.getOrDefault(arr[i], 0) + 1);// the gerOrDefault will return 1 if the element does not exist and 0 if exist
        }
        result.add(map.size());// this will return the number of keys persent in the map
        
        for(int i = k; i < n; i++){
            
            int out = arr[i - k];
            map.put(out, map.get(out) - 1);// removeing the element from the map
            
            if(map.get(out) == 0){
                map.remove(out);
            }
            
            int in = arr[i];
            map.put(arr[i], map.getOrDefault(arr[i], 0) + 1);
            result.add(map.size());
            
        }
        return result;
    }   
}

07/01/2025
Count Subarray with k odds

class Solution {
    public int countSubarrays(int[] arr, int k) {
        return atMostKOdds(arr, k) - atMostKOdds(arr, k - 1);
    }

    private int atMostKOdds(int[] arr, int k) {
        int left = 0;
        int oddCount = 0;
        int result = 0;

        for (int right = 0; right < arr.length; right++) {

            // if current element is odd
            if (arr[right] % 2 == 1) {
                oddCount++;
            }

            // shrink window if odds exceed k
            while (oddCount > k) {
                if (arr[left] % 2 == 1) {
                    oddCount--;
                }
                left++;
            }

            // count subarrays ending at right
            result += (right - left + 1);
        }

        return result;
    }
}

10-01-2026
712. Minimum ASCII Delete Sum for Two Strings(Leetcode) - returning the totalASCIIsum - (2 * ASCIIsumOf common char)

class Solution {
    public int minimumDeleteSum(String s1, String s2) {
        int n = s1.length();
        int m = s2.length();

        int dp[][] = new int[n + 1][m + 1];// dp is used to find the maximum ASCII of common subsequence of s1[0 -...i-1],s2[0 - ... j-1]

        for(int i = 1; i <= n; i++){
            for(int j = 1; j <= m; j++){

                if(s1.charAt(i-1) == s2.charAt(j-1)){
                    dp[i][j] = dp[i-1][j-1] + s1.charAt(i -1);// if we found the common char then we will add to the dp
                }else{
                    dp[i][j] = Math.max(dp[i][j-1], dp[i-1][j]);// if not we will find the which char will implies maxASCII some
                }
            }
        }

        int commonsum = dp[n][m]; maximum common subsequence ASCII value of both strings

        int totalsum = 0;
        for(char c : s1.toCharArray()) totalsum += c;// if we convert the string to char we can know the ASCII value of that char
        for(char c : s2.toCharArray()) totalsum += c;

        return totalsum - 2 * commonsum; // we are deleting the char which leads to max ASCII and after deleating the to strings will have minimum ASCII values
        
    }
}

Substrings with K Distinct(gfg) - returning the number of subarray with exactly k distinct characters
using HashMap, two pointers;

class Solution {
    public int countSubstr(String s, int k) {
       return atMostk(s, k) - atMostk(s, k - 1);// removing the subarrays which is less than k distint characters
        
    }
    public int atMostk(String s, int k){
        int left = 0;// using left pointers to delete characters from left if it exceed the k characters
        int count = 0;
        HashMap<Character,Integer> map = new HashMap<>();
        
        for(int right = 0; right < s.length(); right++){
            char ch = s.charAt(right);
            map.put(ch, map.getOrDefault(ch, 0) + 1);// this implies if there exists an element return 0 else add 1 to the hashmap value
            
            while(map.size() > k){
                char leftchar = s.charAt(left);
                map.put(leftchar, map.get(leftchar) - 1);
                
                if(map.get(leftchar) == 0){
                    map.remove(leftchar);
                }
                left++;
            }
            
            count += (right - left + 1);
        }
        return count;
    }
}





