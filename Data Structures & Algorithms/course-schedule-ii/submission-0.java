class Solution {
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        List<List<Integer>> adj = new ArrayList<>();

        for(int i=0;i<numCourses;i++){
            adj.add(new ArrayList<>());
        }

        int[] indegree = new int[numCourses];
        for(int[] prereq : prerequisites){
            int course = prereq[0];
            int dependency = prereq[1];

            adj.get(dependency).add(course);
            indegree[course]++;
        }

        Queue<Integer> queue = new LinkedList<>();

        for(int i=0;i<numCourses;i++){
            if(indegree[i] == 0){
                queue.offer(i);
            }
        }
        int[] order = new int[numCourses];
        int index = 0;


        while(!queue.isEmpty()){
            int current = queue.poll();
            order[index++] = current;

            for(int nextCourse : adj.get(current)){
                indegree[nextCourse]--;

                if(indegree[nextCourse] == 0){
                    queue.offer(nextCourse);
                }
            }
        }

        if(index == numCourses){
            return order;
        }
        return new int[0];
        
    }
}
