import java.util.*;
class Solution {
    public int[][] validArrangement(int[][] pairs) {
        Map<Integer, Deque<Integer>> map=new HashMap<>();
        Map<Integer, Integer> degree=new HashMap<>();
        for (int[] p : pairs) 
        {
            map.putIfAbsent(p[0], new ArrayDeque<>());
            map.get(p[0]).add(p[1]);
            degree.put(p[0], degree.getOrDefault(p[0],0)+1);
            degree.put(p[1], degree.getOrDefault(p[1],0)-1);
        }
        int start=pairs[0][0];
        for (int key : degree.keySet()) 
        {
            if (degree.get(key)==1) 
            {
                start=key;
                break;
            }
        }
        Stack<Integer> stack=new Stack<>();
        List<Integer> result=new ArrayList<>();
        stack.push(start);
        while (!stack.isEmpty()) 
        {
            int node=stack.peek();
            if (map.containsKey(node) && !map.get(node).isEmpty()) 
            {
                stack.push(map.get(node).poll());
            } 
            else 
            {
                result.add(stack.pop());
            }
        }
        Collections.reverse(result);
        int[][] ans=new int[pairs.length][2];
        for (int i = 0; i < pairs.length; i++) 
        {
            ans[i][0]=result.get(i);
            ans[i][1]=result.get(i + 1);
        }
        return ans;
    }
}
