
class Solution {

    List<Integer> list = new ArrayList<>();
    boolean vis[];
    boolean pathVis[];

    boolean dfs(int i, List<List<Integer>> adj) {

        vis[i] = true;
        pathVis[i] = true;

        for(int ele : adj.get(i)) {

            if(!vis[ele]) {
                if(!dfs(ele, adj)) {
                    return false;
                }
            }
            else if(pathVis[ele]) {
                return false;
            }
        }

        pathVis[i] = false;
        list.add(i);

        return true;
    }

    public int[] findOrder(int numCourses, int[][] prerequisites) {

        list.clear();

        List<List<Integer>> adj = new ArrayList<>();

        for(int i = 0; i < numCourses; i++) {
            adj.add(new ArrayList<>());
        }

        for(int i = 0; i < prerequisites.length; i++) {

            int u = prerequisites[i][1];
            int v = prerequisites[i][0];

            adj.get(u).add(v);
        }

        vis = new boolean[numCourses];
        pathVis = new boolean[numCourses];

        for(int i = 0; i < numCourses; i++) {

            if(!vis[i]) {

                if(!dfs(i, adj)) {
                    return new int[0];
                }
            }
        }

        Collections.reverse(list);

        int ans[] = new int[numCourses];

        for(int i = 0; i < numCourses; i++) {
            ans[i] = list.get(i);
        }

        return ans;
    }
}
