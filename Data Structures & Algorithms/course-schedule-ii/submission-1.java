class Solution {
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        Map<Integer, Set<Integer>> adjMatrix = new HashMap<>();
        List<Integer> courses = new ArrayList<>();
        for (int [] pair : prerequisites){
            int a = pair[0];
            int b = pair[1];
            adjMatrix.computeIfAbsent(a, k -> new HashSet<>()).add(b);
        }
        for (int course = 0; course < numCourses; course++){
            if (!adjMatrix.containsKey(course)){
                courses.add(course);
            }
        }

        for (int course = 0; course < numCourses; course++){
            boolean res = dfs(adjMatrix, new HashSet<>(), course, courses);
            if (!res){
                return new int[]{};
            }
        }
    
        int[] res = new int[courses.size()];
        for (int i = 0; i < courses.size(); i++) {
            res[i] = courses.get(i);
        }
        return res;
    }

    public boolean dfs(Map<Integer, Set<Integer>> adjMatrix, Set<Integer> seen, int course, List<Integer> courses){
        if (seen.contains(course)){
            return false;
        }

        if (!adjMatrix.containsKey(course)){
            return true;
        }
        seen.add(course);

        for (int prereq : adjMatrix.get(course)){
            boolean res = dfs(adjMatrix, seen, prereq, courses);
            if (!res){
                return false;
            }
            
        }
        adjMatrix.remove(course);
        seen.remove(course);
        courses.add(course);
        return true;
    }
}