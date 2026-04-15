package com.algo;

import java.util.*;

/**
 * Entry class – can host a main() if you want to demo things.
 */
public class Algorithms {

    public static void main(String[] args) {
        System.out.println("Algorithms.java – single-file library loaded.");
    }
}

/* =========================
   ARRAYS
   ========================= */

class TwoSum {
    public int[] twoSum(int[] nums, int target) {
        var map = new HashMap<Integer, Integer>();
        for (var i = 0; i < nums.length; i++) {
            var need = target - nums[i];
            if (map.containsKey(need)) return new int[]{map.get(need), i};
            map.put(nums[i], i);
        }
        return new int[0];
    }
}

class MaxSubarray {
    public int maxSubArray(int[] nums) {
        var best = nums[0];
        var cur = nums[0];
        for (var i = 1; i < nums.length; i++) {
            cur = Math.max(nums[i], cur + nums[i]);
            best = Math.max(best, cur);
        }
        return best;
    }
}

class MergeIntervals {
    public int[][] merge(int[][] intervals) {
        Arrays.sort(intervals, Comparator.comparingInt(a -> a[0]));
        var res = new ArrayList<int[]>();
        var cur = intervals[0];

        for (var i = 1; i < intervals.length; i++) {
            var in = intervals[i];
            if (in[0] <= cur[1]) {
                cur[1] = Math.max(cur[1], in[1]);
            } else {
                res.add(cur);
                cur = in;
            }
        }
        res.add(cur);
        return res.toArray(new int[0][]);
    }
}

class MinRotatedArray {
    public int findMin(int[] nums) {
        int lo = 0, hi = nums.length - 1;
        while (lo < hi) {
            int mid = (lo + hi) >>> 1;
            if (nums[mid] > nums[hi]) lo = mid + 1;
            else hi = mid;
        }
        return nums[lo];
    }
}

class TrappingRainwater {
    public int trap(int[] height) {
        int l = 0, r = height.length - 1;
        int leftMax = 0, rightMax = 0, res = 0;
        while (l < r) {
            if (height[l] < height[r]) {
                if (height[l] >= leftMax) leftMax = height[l];
                else res += leftMax - height[l];
                l++;
            } else {
                if (height[r] >= rightMax) rightMax = height[r];
                else res += rightMax - height[r];
                r--;
            }
        }
        return res;
    }
}

class ThreeSum {
    public List<List<Integer>> threeSum(int[] nums) {
        Arrays.sort(nums);
        var res = new ArrayList<List<Integer>>();
        for (var i = 0; i < nums.length; i++) {
            if (i > 0 && nums[i] == nums[i - 1]) continue;
            int l = i + 1, r = nums.length - 1;
            while (l < r) {
                int sum = nums[i] + nums[l] + nums[r];
                if (sum == 0) {
                    res.add(List.of(nums[i], nums[l], nums[r]));
                    l++;
                    r--;
                    while (l < r && nums[l] == nums[l - 1]) l++;
                    while (l < r && nums[r] == nums[r + 1]) r--;
                } else if (sum < 0) l++;
                else r--;
            }
        }
        return res;
    }
}

class ProductExceptSelf {
    public int[] productExceptSelf(int[] nums) {
        int n = nums.length;
        var res = new int[n];
        int prefix = 1;
        for (var i = 0; i < n; i++) {
            res[i] = prefix;
            prefix *= nums[i];
        }
        int suffix = 1;
        for (var i = n - 1; i >= 0; i--) {
            res[i] *= suffix;
            suffix *= nums[i];
        }
        return res;
    }
}

class ContainerWithMostWater {
    public int maxArea(int[] height) {
        int l = 0, r = height.length - 1, best = 0;
        while (l < r) {
            int h = Math.min(height[l], height[r]);
            best = Math.max(best, h * (r - l));
            if (height[l] < height[r]) l++;
            else r--;
        }
        return best;
    }
}

class RemoveDuplicatesSorted {
    public int removeDuplicates(int[] nums) {
        if (nums.length == 0) return 0;
        int slow = 1;
        for (var fast = 1; fast < nums.length; fast++) {
            if (nums[fast] != nums[fast - 1]) nums[slow++] = nums[fast];
        }
        return slow;
    }
}

class RotateArray {
    public void rotate(int[] nums, int k) {
        int n = nums.length;
        k %= n;
        reverse(nums, 0, n - 1);
        reverse(nums, 0, k - 1);
        reverse(nums, k, n - 1);
    }

    private void reverse(int[] a, int l, int r) {
        while (l < r) {
            int tmp = a[l];
            a[l] = a[r];
            a[r] = tmp;
            l++;
            r--;
        }
    }
}

/* =========================
   STRINGS
   ========================= */

class AnagramCheck {
    public boolean isAnagram(String s, String t) {
        if (s.length() != t.length()) return false;
        var count = new int[26];
        for (var c : s.toCharArray()) count[c - 'a']++;
        for (var c : t.toCharArray()) {
            if (--count[c - 'a'] < 0) return false;
        }
        return true;
    }
}

class LongestSubstringNoRepeat {
    public int lengthOfLongestSubstring(String s) {
        var map = new int[128];
        Arrays.fill(map, -1);
        int left = 0, best = 0;
        for (var i = 0; i < s.length(); i++) {
            var c = s.charAt(i);
            if (map[c] >= left) left = map[c] + 1;
            map[c] = i;
            best = Math.max(best, i - left + 1);
        }
        return best;
    }
}

class LongestPalindromicSubstring {
    public String longestPalindrome(String s) {
        if (s == null || s.isEmpty()) return "";
        int start = 0, end = 0;
        for (var i = 0; i < s.length(); i++) {
            int len1 = expand(s, i, i);
            int len2 = expand(s, i, i + 1);
            int len = Math.max(len1, len2);
            if (len > end - start) {
                start = i - (len - 1) / 2;
                end = i + len / 2;
            }
        }
        return s.substring(start, end + 1);
    }

    private int expand(String s, int l, int r) {
        while (l >= 0 && r < s.length() && s.charAt(l) == s.charAt(r)) {
            l--;
            r++;
        }
        return r - l - 1;
    }
}

class ReverseWords {
    public String reverseWords(String s) {
        var parts = s.trim().split("\\s+");
        var sb = new StringBuilder();
        for (var i = parts.length - 1; i >= 0; i--) {
            sb.append(parts[i]);
            if (i > 0) sb.append(' ');
        }
        return sb.toString();
    }
}

class Atoi {
    public int myAtoi(String s) {
        int i = 0, n = s.length();
        while (i < n && s.charAt(i) == ' ') i++;
        int sign = 1;
        if (i < n && (s.charAt(i) == '+' || s.charAt(i) == '-')) {
            sign = s.charAt(i) == '-' ? -1 : 1;
            i++;
        }
        long val = 0;
        while (i < n && Character.isDigit(s.charAt(i))) {
            val = val * 10 + (s.charAt(i) - '0');
            if (sign == 1 && val > Integer.MAX_VALUE) return Integer.MAX_VALUE;
            if (sign == -1 && -val < Integer.MIN_VALUE) return Integer.MIN_VALUE;
            i++;
        }
        return (int) (sign * val);
    }
}

class ValidPalindrome {
    public boolean isPalindrome(String s) {
        int l = 0, r = s.length() - 1;
        while (l < r) {
            while (l < r && !Character.isLetterOrDigit(s.charAt(l))) l++;
            while (l < r && !Character.isLetterOrDigit(s.charAt(r))) r--;
            if (Character.toLowerCase(s.charAt(l)) != Character.toLowerCase(s.charAt(r))) return false;
            l++;
            r--;
        }
        return true;
    }
}

class CountAndSay {
    public String countAndSay(int n) {
        var s = "1";
        for (var i = 2; i <= n; i++) {
            var sb = new StringBuilder();
            int count = 1;
            for (var j = 1; j <= s.length(); j++) {
                if (j < s.length() && s.charAt(j) == s.charAt(j - 1)) count++;
                else {
                    sb.append(count).append(s.charAt(j - 1));
                    count = 1;
                }
            }
            s = sb.toString();
        }
        return s;
    }
}

class GroupAnagrams {
    public List<List<String>> groupAnagrams(String[] strs) {
        var map = new HashMap<String, List<String>>();
        for (var s : strs) {
            var arr = s.toCharArray();
            Arrays.sort(arr);
            var key = new String(arr);
            map.computeIfAbsent(key, k -> new ArrayList<>()).add(s);
        }
        return new ArrayList<>(map.values());
    }
}

class LongestCommonPrefix {
    public String longestCommonPrefix(String[] strs) {
        if (strs == null || strs.length == 0) return "";
        var prefix = strs[0];
        for (var i = 1; i < strs.length; i++) {
            while (!strs[i].startsWith(prefix)) {
                prefix = prefix.substring(0, prefix.length() - 1);
                if (prefix.isEmpty()) return "";
            }
        }
        return prefix;
    }
}

class StringCompression {
    public int compress(char[] chars) {
        int write = 0, read = 0;
        while (read < chars.length) {
            char c = chars[read];
            int start = read;
            while (read < chars.length && chars[read] == c) read++;
            chars[write++] = c;
            int count = read - start;
            if (count > 1) {
                var s = Integer.toString(count);
                for (var ch : s.toCharArray()) chars[write++] = ch;
            }
        }
        return write;
    }
}

/* =========================
   LINKED LISTS
   ========================= */

class ListNode {
    int val;
    ListNode next;
    ListNode(int v) { this.val = v; }
}

class ReverseLinkedList {
    public ListNode reverseList(ListNode head) {
        ListNode prev = null, cur = head;
        while (cur != null) {
            var nxt = cur.next;
            cur.next = prev;
            prev = cur;
            cur = nxt;
        }
        return prev;
    }

    public static ListNode build(int[] vals) {
        ListNode dummy = new ListNode(0), cur = dummy;
        for (var v : vals) {
            cur.next = new ListNode(v);
            cur = cur.next;
        }
        return dummy.next;
    }
}

class DetectCycle {
    public boolean hasCycle(ListNode head) {
        var slow = head;
        var fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
            if (slow == fast) return true;
        }
        return false;
    }
}

class MergeTwoSortedLists {
    public ListNode mergeTwoLists(ListNode l1, ListNode l2) {
        ListNode dummy = new ListNode(0), cur = dummy;
        while (l1 != null && l2 != null) {
            if (l1.val < l2.val) {
                cur.next = l1;
                l1 = l1.next;
            } else {
                cur.next = l2;
                l2 = l2.next;
            }
            cur = cur.next;
        }
        cur.next = (l1 != null) ? l1 : l2;
        return dummy.next;
    }
}

class MiddleOfLinkedList {
    public ListNode middleNode(ListNode head) {
        var slow = head;
        var fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        return slow;
    }
}

class RemoveNthFromEnd {
    public ListNode removeNthFromEnd(ListNode head, int n) {
        ListNode dummy = new ListNode(0);
        dummy.next = head;
        var fast = dummy;
        var slow = dummy;
        for (var i = 0; i < n; i++) fast = fast.next;
        while (fast.next != null) {
            fast = fast.next;
            slow = slow.next;
        }
        slow.next = slow.next.next;
        return dummy.next;
    }
}

/* =========================
   STACKS & QUEUES
   ========================= */

class InfixToPostfix {
    public String toPostfix(String s) {
        var sb = new StringBuilder();
        var stack = new ArrayDeque<Character>();
        var prec = Map.of('+', 1, '-', 1, '*', 2, '/', 2);
        for (var c : s.toCharArray()) {
            if (Character.isLetterOrDigit(c)) sb.append(c);
            else if (c == '(') stack.push(c);
            else if (c == ')') {
                while (!stack.isEmpty() && stack.peek() != '(') sb.append(stack.pop());
                stack.pop();
            } else {
                while (!stack.isEmpty() && stack.peek() != '(' &&
                        prec.getOrDefault(stack.peek(), 0) >= prec.getOrDefault(c, 0)) {
                    sb.append(stack.pop());
                }
                stack.push(c);
            }
        }
        while (!stack.isEmpty()) sb.append(stack.pop());
        return sb.toString();
    }
}

class NextGreaterElement {
    public int[] nextGreaterElements(int[] nums) {
        int n = nums.length;
        var res = new int[n];
        Arrays.fill(res, -1);
        var st = new ArrayDeque<Integer>();
        for (var i = 0; i < n; i++) {
            while (!st.isEmpty() && nums[i] > nums[st.peek()]) {
                res[st.pop()] = nums[i];
            }
            st.push(i);
        }
        return res;
    }
}

class MinStack {
    private final Deque<Integer> stack = new ArrayDeque<>();
    private final Deque<Integer> minStack = new ArrayDeque<>();

    public void push(int x) {
        stack.push(x);
        if (minStack.isEmpty() || x <= minStack.peek()) minStack.push(x);
    }

    public void pop() {
        int x = stack.pop();
        if (x == minStack.peek()) minStack.pop();
    }

    public int top() {
        return stack.peek();
    }

    public int getMin() {
        return minStack.peek();
    }
}

class LargestRectangleHistogram {
    public int largestRectangleArea(int[] heights) {
        var st = new ArrayDeque<Integer>();
        int max = 0;
        for (var i = 0; i <= heights.length; i++) {
            int h = (i == heights.length) ? 0 : heights[i];
            while (!st.isEmpty() && h < heights[st.peek()]) {
                int height = heights[st.pop()];
                int left = st.isEmpty() ? -1 : st.peek();
                max = Math.max(max, height * (i - left - 1));
            }
            st.push(i);
        }
        return max;
    }
}

class ReverseFirstKQueue {
    public void reverseFirstK(Queue<Integer> q, int k) {
        var st = new ArrayDeque<Integer>();
        for (var i = 0; i < k; i++) st.push(q.remove());
        while (!st.isEmpty()) q.add(st.pop());
        int size = q.size();
        for (var i = 0; i < size - k; i++) q.add(q.remove());
    }
}

/* =========================
   TREES
   ========================= */

class TreeNode {
    int val;
    TreeNode left, right;
    TreeNode(int v) { this.val = v; }
}

class LevelOrderTraversal {
    public List<List<Integer>> levelOrder(TreeNode root) {
        var res = new ArrayList<List<Integer>>();
        if (root == null) return res;
        var q = new ArrayDeque<TreeNode>();
        q.add(root);
        while (!q.isEmpty()) {
            int size = q.size();
            var level = new ArrayList<Integer>();
            for (var i = 0; i < size; i++) {
                var node = q.remove();
                level.add(node.val);
                if (node.left != null) q.add(node.left);
                if (node.right != null) q.add(node.right);
            }
            res.add(level);
        }
        return res;
    }
}

class MirrorTrees {
    public boolean isMirror(TreeNode a, TreeNode b) {
        if (a == null && b == null) return true;
        if (a == null || b == null) return false;
        return a.val == b.val &&
               isMirror(a.left, b.right) &&
               isMirror(a.right, b.left);
    }
}

class LowestCommonAncestorBST {
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        var cur = root;
        while (cur != null) {
            if (p.val < cur.val && q.val < cur.val) cur = cur.left;
            else if (p.val > cur.val && q.val > cur.val) cur = cur.right;
            else return cur;
        }
        return null;
    }
}

class SerializeDeserializeBinaryTree {
    public String serialize(TreeNode root) {
        if (root == null) return "";
        var sb = new StringBuilder();
        var q = new ArrayDeque<TreeNode>();
        q.add(root);
        while (!q.isEmpty()) {
            var node = q.remove();
            if (node == null) {
                sb.append("null,");
            } else {
                sb.append(node.val).append(",");
                q.add(node.left);
                q.add(node.right);
            }
        }
        return sb.toString();
    }

    public TreeNode deserialize(String data) {
        if (data == null || data.isEmpty()) return null;
        var parts = data.split(",");
        if (parts[0].equals("null")) return null;
        var root = new TreeNode(Integer.parseInt(parts[0]));
        var q = new ArrayDeque<TreeNode>();
        q.add(root);
        int i = 1;
        while (!q.isEmpty() && i < parts.length) {
            var node = q.remove();
            if (!parts[i].equals("null")) {
                node.left = new TreeNode(Integer.parseInt(parts[i]));
                q.add(node.left);
            }
            i++;
            if (i < parts.length && !parts[i].equals("null")) {
                node.right = new TreeNode(Integer.parseInt(parts[i]));
                q.add(node.right);
            }
            i++;
        }
        return root;
    }
}

class ValidateBST {
    public boolean isValidBST(TreeNode root) {
        return helper(root, null, null);
    }

    private boolean helper(TreeNode node, Integer low, Integer high) {
        if (node == null) return true;
        if (low != null && node.val <= low) return false;
        if (high != null && node.val >= high) return false;
        return helper(node.left, low, node.val) &&
               helper(node.right, node.val, high);
    }
}

/* =========================
   GRAPHS
   ========================= */

class TopologicalSort {
    public List<Integer> topoSort(int n, List<List<Integer>> adj) {
        var indeg = new int[n];
        for (var u = 0; u < n; u++)
            for (var v : adj.get(u)) indeg[v]++;

        var q = new ArrayDeque<Integer>();
        for (var i = 0; i < n; i++) if (indeg[i] == 0) q.add(i);

        var res = new ArrayList<Integer>();
        while (!q.isEmpty()) {
            var u = q.remove();
            res.add(u);
            for (var v : adj.get(u)) {
                if (--indeg[v] == 0) q.add(v);
            }
        }
        return res;
    }
}

class DetectCycleDirected {
    public boolean hasCycle(int n, List<List<Integer>> adj) {
        var state = new int[n]; // 0=unvisited,1=visiting,2=done
        for (var i = 0; i < n; i++) {
            if (state[i] == 0 && dfs(i, adj, state)) return true;
        }
        return false;
    }

    private boolean dfs(int u, List<List<Integer>> adj, int[] state) {
        state[u] = 1;
        for (var v : adj.get(u)) {
            if (state[v] == 1) return true;
            if (state[v] == 0 && dfs(v, adj, state)) return true;
        }
        state[u] = 2;
        return false;
    }
}

class NumberOfIslands {
    public int numIslands(char[][] grid) {
        int m = grid.length, n = grid[0].length;
        int count = 0;
        for (var i = 0; i < m; i++) {
            for (var j = 0; j < n; j++) {
                if (grid[i][j] == '1') {
                    count++;
                    dfs(grid, i, j);
                }
            }
        }
        return count;
    }

    private void dfs(char[][] g, int i, int j) {
        if (i < 0 || j < 0 || i >= g.length || j >= g[0].length || g[i][j] == '0') return;
        g[i][j] = '0';
        dfs(g, i + 1, j);
        dfs(g, i - 1, j);
        dfs(g, i, j + 1);
        dfs(g, i, j - 1);
    }
}

class ShortestPathUnweighted {
    public int[] bfsShortestPath(int n, List<List<Integer>> adj, int src) {
        var dist = new int[n];
        Arrays.fill(dist, -1);
        var q = new ArrayDeque<Integer>();
        dist[src] = 0;
        q.add(src);
        while (!q.isEmpty()) {
            var u = q.remove();
            for (var v : adj.get(u)) {
                if (dist[v] == -1) {
                    dist[v] = dist[u] + 1;
                    q.add(v);
                }
            }
        }
        return dist;
    }
}

class BipartiteCheck {
    public boolean isBipartite(int n, List<List<Integer>> adj) {
        var color = new int[n];
        Arrays.fill(color, -1);
        for (var i = 0; i < n; i++) {
            if (color[i] == -1) {
                if (!bfs(i, adj, color)) return false;
            }
        }
        return true;
    }

    private boolean bfs(int start, List<List<Integer>> adj, int[] color) {
        var q = new ArrayDeque<Integer>();
        q.add(start);
        color[start] = 0;
        while (!q.isEmpty()) {
            var u = q.remove();
            for (var v : adj.get(u)) {
                if (color[v] == -1) {
                    color[v] = color[u] ^ 1;
                    q.add(v);
                } else if (color[v] == color[u]) return false;
            }
        }
        return true;
    }
}

class TravelingSalesman {
    private static final int INF = 1_000_000_000;

    public int tsp(int[][] dist) {
        int n = dist.length;
        int fullMask = (1 << n) - 1;
        int[][] dp = new int[n][1 << n];

        for (var i = 0; i < n; i++)
            Arrays.fill(dp[i], INF);

        dp[0][1] = 0;

        for (var mask = 1; mask <= fullMask; mask++) {
            for (var u = 0; u < n; u++) {
                if ((mask & (1 << u)) == 0) continue;
                for (var v = 0; v < n; v++) {
                    if ((mask & (1 << v)) != 0) continue;
                    int nextMask = mask | (1 << v);
                    dp[v][nextMask] = Math.min(dp[v][nextMask],
                            dp[u][mask] + dist[u][v]);
                }
            }
        }

        int best = INF;
        for (var u = 1; u < n; u++) {
            best = Math.min(best, dp[u][fullMask] + dist[u][0]);
        }
        return best;
    }
}

class ConnectedCitiesShortestPath {
    static class Edge {
        int to;
        int weight;
        Edge(int t, int w) { to = t; weight = w; }
    }

    public int[] dijkstra(int n, List<List<Edge>> graph, int src) {
        var dist = new int[n];
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[src] = 0;

        var pq = new PriorityQueue<int[]>(Comparator.comparingInt(a -> a[1]));
        pq.add(new int[]{src, 0});

        while (!pq.isEmpty()) {
            var cur = pq.poll();
            int u = cur[0], d = cur[1];
            if (d > dist[u]) continue;
            for (var e : graph.get(u)) {
                int v = e.to, w = e.weight;
                if (dist[u] != Integer.MAX_VALUE && dist[u] + w < dist[v]) {
                    dist[v] = dist[u] + w;
                    pq.add(new int[]{v, dist[v]});
                }
            }
        }
        return dist;
    }
}

/* =========================
   DP
   ========================= */

class Knapsack01 {
    public int knapSack(int W, int[] wt, int[] val) {
        int n = wt.length;
        var dp = new int[n + 1][W + 1];
        for (var i = 1; i <= n; i++) {
            for (var w = 0; w <= W; w++) {
                dp[i][w] = dp[i - 1][w];
                if (wt[i - 1] <= w) {
                    dp[i][w] = Math.max(dp[i][w],
                            val[i - 1] + dp[i - 1][w - wt[i - 1]]);
                }
            }
        }
        return dp[n][W];
    }
}

class LongestIncreasingSubsequence {
    public int lengthOfLIS(int[] nums) {
        var tails = new int[nums.length];
        int size = 0;
        for (var x : nums) {
            int i = 0, j = size;
            while (i < j) {
                int m = (i + j) >>> 1;
                if (tails[m] < x) i = m + 1;
                else j = m;
            }
            tails[i] = x;
            if (i == size) size++;
        }
        return size;
    }
}

class CoinChangeMinCoins {
    public int coinChange(int[] coins, int amount) {
        var dp = new int[amount + 1];
        Arrays.fill(dp, amount + 1);
        dp[0] = 0;
        for (var c : coins) {
            for (var a = c; a <= amount; a++) {
                dp[a] = Math.min(dp[a], dp[a - c] + 1);
            }
        }
        return dp[amount] > amount ? -1 : dp[amount];
    }
}

class WordBreak {
    public boolean wordBreak(String s, List<String> wordDict) {
        var set = new HashSet<>(wordDict);
        var dp = new boolean[s.length() + 1];
        dp[0] = true;
        for (var i = 1; i <= s.length(); i++) {
            for (var j = 0; j < i; j++) {
                if (dp[j] && set.contains(s.substring(j, i))) {
                    dp[i] = true;
                    break;
                }
            }
        }
        return dp[s.length()];
    }
}

class ClimbingStairs {
    public int climbStairs(int n) {
        if (n <= 2) return n;
        int a = 1, b = 2;
        for (var i = 3; i <= n; i++) {
            int c = a + b;
            a = b;
            b = c;
        }
        return b;
    }
}

/* =========================
   GREEDY
   ========================= */

class JobSequencing {
    static class Job {
        int id, deadline, profit;
        Job(int i, int d, int p) { id = i; deadline = d; profit = p; }
    }

    public int maxProfit(Job[] jobs) {
        Arrays.sort(jobs, (a, b) -> b.profit - a.profit);
        int maxDeadline = 0;
        for (var j : jobs) maxDeadline = Math.max(maxDeadline, j.deadline);
        var slot = new boolean[maxDeadline + 1];
        int profit = 0;
        for (var j : jobs) {
            for (var d = j.deadline; d > 0; d--) {
                if (!slot[d]) {
                    slot[d] = true;
                    profit += j.profit;
                    break;
                }
            }
        }
        return profit;
    }
}

class MinimumPlatforms {
    public int findPlatform(int[] arr, int[] dep) {
        Arrays.sort(arr);
        Arrays.sort(dep);
        int i = 0, j = 0, plat = 0, maxPlat = 0;
        while (i < arr.length && j < dep.length) {
            if (arr[i] <= dep[j]) {
                plat++;
                maxPlat = Math.max(maxPlat, plat);
                i++;
            } else {
                plat--;
                j++;
            }
        }
        return maxPlat;
    }
}

class HuffmanEncoding {
    static class Node {
        char ch;
        int freq;
        Node left, right;
        Node(char c, int f) { ch = c; freq = f; }
        Node(int f, Node l, Node r) { freq = f; left = l; right = r; }
    }

    public Map<Character, String> buildCodes(Map<Character, Integer> freq) {
        var pq = new PriorityQueue<Node>(Comparator.comparingInt(a -> a.freq));
        for (var e : freq.entrySet()) {
            pq.add(new Node(e.getKey(), e.getValue()));
        }
        while (pq.size() > 1) {
            var a = pq.poll();
            var b = pq.poll();
            pq.add(new Node(a.freq + b.freq, a, b));
        }
        var root = pq.poll();
        var map = new HashMap<Character, String>();
        dfs(root, "", map);
        return map;
    }

    private void dfs(Node node, String path, Map<Character, String> map) {
        if (node.left == null && node.right == null) {
            map.put(node.ch, path);
            return;
        }
        dfs(node.left, path + "0", map);
        dfs(node.right, path + "1", map);
    }
}

class ActivitySelection {
    public int maxActivities(int[] start, int[] end) {
        int n = start.length;
        var idx = new Integer[n];
        for (var i = 0; i < n; i++) idx[i] = i;
        Arrays.sort(idx, Comparator.comparingInt(i -> end[i]));
        int count = 0, lastEnd = -1;
        for (var i : idx) {
            if (start[i] >= lastEnd) {
                count++;
                lastEnd = end[i];
            }
        }
        return count;
    }
}

class MinCostConnectRopes {
    public int minCost(int[] ropes) {
        var pq = new PriorityQueue<Integer>();
        for (var r : ropes) pq.add(r);
        int cost = 0;
        while (pq.size() > 1) {
            int a = pq.poll();
            int b = pq.poll();
            int sum = a + b;
            cost += sum;
            pq.add(sum);
        }
        return cost;
    }
}

/* =========================
   HEAPS
   ========================= */

class KLargestElements {
    public int[] kLargest(int[] nums, int k) {
        var pq = new PriorityQueue<Integer>();
        for (var x : nums) {
            pq.add(x);
            if (pq.size() > k) pq.poll();
        }
        var res = new int[k];
        for (var i = k - 1; i >= 0; i--) res[i] = pq.poll();
        return res;
    }
}

class MedianFinder {
    private final PriorityQueue<Integer> lower = new PriorityQueue<>(Comparator.reverseOrder());
    private final PriorityQueue<Integer> higher = new PriorityQueue<>();

    public void addNum(int num) {
        lower.add(num);
        higher.add(lower.poll());
        if (higher.size() > lower.size()) lower.add(higher.poll());
    }

    public double findMedian() {
        if (lower.size() > higher.size()) return lower.peek();
        return (lower.peek() + higher.peek()) / 2.0;
    }
}

class MergeKSortedArrays {
    static class Node {
        int val, arrIdx, idx;
        Node(int v, int a, int i) { val = v; arrIdx = a; idx = i; }
    }

    public int[] mergeKArrays(int[][] arrays) {
        var pq = new PriorityQueue<Node>(Comparator.comparingInt(a -> a.val));
        int total = 0;
        for (var i = 0; i < arrays.length; i++) {
            if (arrays[i].length > 0) {
                pq.add(new Node(arrays[i][0], i, 0));
                total += arrays[i].length;
            }
        }
        var res = new int[total];
        int k = 0;
        while (!pq.isEmpty()) {
            var node = pq.poll();
            res[k++] = node.val;
            int nextIdx = node.idx + 1;
            if (nextIdx < arrays[node.arrIdx].length) {
                pq.add(new Node(arrays[node.arrIdx][nextIdx], node.arrIdx, nextIdx));
            }
        }
        return res;
    }
}

class MinCostConnectRopesHeap {
    public int minCost(int[] ropes) {
        var pq = new PriorityQueue<Integer>();
        for (var r : ropes) pq.add(r);
        int cost = 0;
        while (pq.size() > 1) {
            int a = pq.poll();
            int b = pq.poll();
            int sum = a + b;
            cost += sum;
            pq.add(sum);
        }
        return cost;
    }
}

/* =========================
   BIT MANIPULATION
   ========================= */

class CountBits {
    public int hammingWeight(int n) {
        int count = 0;
        while (n != 0) {
            n &= (n - 1);
            count++;
        }
        return count;
    }
}

class MissingNumber {
    public int missingNumber(int[] nums) {
        int xor = 0, n = nums.length;
        for (var i = 0; i <= n; i++) xor ^= i;
        for (var x : nums) xor ^= x;
        return xor;
    }
}

class ReverseBits {
    public int reverseBits(int n) {
        int res = 0;
        for (var i = 0; i < 32; i++) {
            res <<= 1;
            res |= (n & 1);
            n >>>= 1;
        }
        return res;
    }
}

class XorAllSubsets {
    public int xorOfAllSubsets(int[] nums) {
        if (nums.length == 1) return nums[0];
        return 0;
    }
}

class PowerOfTwo {
    public boolean isPowerOfTwo(int n) {
        return n > 0 && (n & (n - 1)) == 0;
    }
}

/* =========================
   TRIES
   ========================= */

class TrieNode {
    TrieNode[] children = new TrieNode[26];
    boolean isEnd;
}

class Trie {
    private final TrieNode root = new TrieNode();

    public void insert(String word) {
        var cur = root;
        for (var c : word.toCharArray()) {
            int idx = c - 'a';
            if (cur.children[idx] == null) cur.children[idx] = new TrieNode();
            cur = cur.children[idx];
        }
        cur.isEnd = true;
    }

    public boolean search(String word) {
        var cur = root;
        for (var c : word.toCharArray()) {
            int idx = c - 'a';
            if (cur.children[idx] == null) return false;
            cur = cur.children[idx];
        }
        return cur.isEnd;
    }

    public boolean startsWith(String prefix) {
        var cur = root;
        for (var c : prefix.toCharArray()) {
            int idx = c - 'a';
            if (cur.children[idx] == null) return false;
            cur = cur.children[idx];
        }
        return true;
    }

    public TrieNode getRoot() {
        return root;
    }
}

class Autocomplete {
    public List<String> autocomplete(TrieNode root, String prefix) {
        var cur = root;
        for (var c : prefix.toCharArray()) {
            int idx = c - 'a';
            if (cur.children[idx] == null) return List.of();
            cur = cur.children[idx];
        }
        var res = new ArrayList<String>();
        dfs(cur, new StringBuilder(prefix), res);
        return res;
    }

    private void dfs(TrieNode node, StringBuilder sb, List<String> res) {
        if (node.isEnd) res.add(sb.toString());
        for (var i = 0; i < 26; i++) {
            if (node.children[i] != null) {
                sb.append((char) ('a' + i));
                dfs(node.children[i], sb, res);
                sb.deleteCharAt(sb.length() - 1);
            }
        }
    }
}

class LongestPrefixMatch {
    public String longestPrefix(TrieNode root, String s) {
        var cur = root;
        int lastMatch = -1;
        for (var i = 0; i < s.length(); i++) {
            int idx = s.charAt(i) - 'a';
            if (cur.children[idx] == null) break;
            cur = cur.children[idx];
            if (cur.isEnd) lastMatch = i;
        }
        return lastMatch == -1 ? "" : s.substring(0, lastMatch + 1);
    }
}
