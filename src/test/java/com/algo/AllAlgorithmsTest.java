package com.algo;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Test;

public class AllAlgorithmsTest {

    @Test
    void testTwoSum() {
        var ts = new TwoSum();
        assertArrayEquals(new int[]{0,1}, ts.twoSum(new int[]{2,7,11,15}, 9));
    }

    @Test
    void testLongestSubstringNoRepeat() {
        var ls = new LongestSubstringNoRepeat();
        assertEquals(3, ls.lengthOfLongestSubstring("abcabcbb"));
    }

    @Test
    void testReverseLinkedList() {
        var head = ReverseLinkedList.build(new int[]{1,2,3});
        var rev = new ReverseLinkedList().reverseList(head);
        assertEquals(3, rev.val);
        assertEquals(2, rev.next.val);
        assertEquals(1, rev.next.next.val);
    }

    @Test
    void testMinStack() {
        var ms = new MinStack();
        ms.push(3);
        ms.push(1);
        ms.push(2);
        assertEquals(1, ms.getMin());
        ms.pop();
        assertEquals(1, ms.getMin());
        ms.pop();
        assertEquals(3, ms.getMin());
    }

    @Test
    void testValidateBST() {
        var root = new TreeNode(2);
        root.left = new TreeNode(1);
        root.right = new TreeNode(3);
        assertTrue(new ValidateBST().isValidBST(root));
    }

    @Test
    void testNumberOfIslands() {
        var grid = new char[][]{
            {'1','1','0'},
            {'0','1','0'},
            {'1','0','1'}
        };
        assertEquals(3, new NumberOfIslands().numIslands(grid));
    }

    @Test
    void testTravelingSalesman() {
        int[][] dist = {
            {0,10,15,20},
            {10,0,35,25},
            {15,35,0,30},
            {20,25,30,0}
        };
        assertEquals(80, new TravelingSalesman().tsp(dist));
    }

    @Test
    void testConnectedCitiesShortestPath() {
        int n = 5;
        List<List<ConnectedCitiesShortestPath.Edge>> graph = new ArrayList<>();
        for (var i = 0; i < n; i++) graph.add(new ArrayList<>());

        graph.get(0).add(new ConnectedCitiesShortestPath.Edge(1, 2));
        graph.get(1).add(new ConnectedCitiesShortestPath.Edge(0, 2));

        graph.get(1).add(new ConnectedCitiesShortestPath.Edge(2, 4));
        graph.get(2).add(new ConnectedCitiesShortestPath.Edge(1, 4));

        graph.get(0).add(new ConnectedCitiesShortestPath.Edge(3, 1));
        graph.get(3).add(new ConnectedCitiesShortestPath.Edge(0, 1));

        graph.get(3).add(new ConnectedCitiesShortestPath.Edge(4, 7));
        graph.get(4).add(new ConnectedCitiesShortestPath.Edge(3, 7));

        graph.get(2).add(new ConnectedCitiesShortestPath.Edge(4, 1));
        graph.get(4).add(new ConnectedCitiesShortestPath.Edge(2, 1));

        var dijkstra = new ConnectedCitiesShortestPath();
        int[] dist = dijkstra.dijkstra(n, graph, 0);

        assertArrayEquals(new int[]{0,2,6,1,7}, dist);
    }

    @Test
    void testCoinChange() {
        var cc = new CoinChangeMinCoins();
        assertEquals(3, cc.coinChange(new int[]{1,2,5}, 11));
        assertEquals(-1, cc.coinChange(new int[]{2}, 3));
    }

    @Test
    void testMinCostConnectRopesGreedy() {
        var m = new MinCostConnectRopes();
        assertEquals(29, m.minCost(new int[]{4,3,2,6}));
    }

    @Test
    void testKLargest() {
        var k = new KLargestElements();
        assertArrayEquals(new int[]{5,11,12}, k.kLargest(new int[]{3,1,5,12,2,11}, 3));
    }

    @Test
    void testPowerOfTwo() {
        var p = new PowerOfTwo();
        assertTrue(p.isPowerOfTwo(16));
        assertFalse(p.isPowerOfTwo(18));
    }

    @Test
    void testTrie() {
        var trie = new Trie();
        trie.insert("apple");
        assertTrue(trie.search("apple"));
        assertFalse(trie.search("app"));
        assertTrue(trie.startsWith("app"));
    }
}
