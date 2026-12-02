class Solution {
    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n=s.length();
        int[] parent=new int[n];
        for (int i = 0; i < n; i++) 
        {
            parent[i]=i;
        }
        for (List<Integer> p : pairs) 
        {
            int a=p.get(0);
            int b=p.get(1);
            int pa=find(parent, a);
            int pb=find(parent, b);
            parent[pa]=pb;
        }
        Map<Integer, PriorityQueue<Character>> map = new HashMap<>();
        for (int i=0;i<n;i++) {
            int root=find(parent,i);
            map.putIfAbsent(root,new PriorityQueue<>());
            map.get(root).offer(s.charAt(i));
        }
        StringBuilder ans=new StringBuilder();
        for (int i=0;i<n;i++) 
        {
            int root=find(parent, i);
            ans.append(map.get(root).poll());
        }
        return ans.toString();
    }
    int find(int[] parent, int x) 
    {
        if (parent[x]!=x) {
            parent[x]=find(parent, parent[x]);
        }
        return parent[x];
    }
}
