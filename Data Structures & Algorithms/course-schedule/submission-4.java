class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        Map<Integer, Set<Integer>> adjMatrix = new HashMap<>();
        for (int [] pair : prerequisites){
            int a = pair[0];
            int b = pair[1];
            adjMatrix.computeIfAbsent(a, k -> new HashSet<>()).add(b);
        }
        for (int course = 0; course < numCourses; course++){
            boolean res = dfs(adjMatrix, new HashSet<>(), course);
            if (!res){
                return false;
            }
        }

        return true;
    }

    public boolean dfs(Map<Integer, Set<Integer>> adjMatrix, Set<Integer> seen, int course){
        if (seen.contains(course)){
            return false;
        }

        if (!adjMatrix.containsKey(course)){
            return true;
        }
        seen.add(course);

        for (int prereq : adjMatrix.get(course)){
            boolean res = dfs(adjMatrix, seen, prereq);
            if (!res){
                return false;
            }
            
        }
        adjMatrix.remove(course);
        seen.remove(course);

        return true;
    }
}
 