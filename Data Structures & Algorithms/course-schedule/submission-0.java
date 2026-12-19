class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        List<List<Integer>> adj = new ArrayList<>();
        for(int i=0;i<numCourses;i++){
            adj.add(new ArrayList<>());
        }

        for(int[] pre : prerequisites){
            adj.get(pre[0]).add(pre[1]);
        }

        Set<Integer> visiting = new HashSet<>();

        for(int course=0;course<numCourses;course++){
            if(!dfs(course, adj, visiting)){
                return false;
            }
        }
        return true;
    }


    private boolean dfs(int course, List<List<Integer>> adj, Set<Integer> visiting){
        if(visiting.contains(course)){
            return false;
        }

        if(adj.get(course).isEmpty()){
            return true;


        }

        visiting.add(course);
        for(int pre: adj.get(course)){
            if(!dfs(pre, adj, visiting)){
                return false;
            }
        }

        visiting.remove(course);

        adj.get(course).clear();
        return true;
    }
}
