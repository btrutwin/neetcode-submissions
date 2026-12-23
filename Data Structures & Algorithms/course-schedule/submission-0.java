class Solution {
    HashSet<Integer> possible = new HashSet<>();
    HashSet<Integer> visiting = new HashSet<>();
    HashMap<Integer, ArrayList<Integer>> map = new HashMap<>();
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        // need to take numCourses number of courses, and need to find valid path through courses
        // with prereqs. Add prereqs to Hashmap. Loop through the hashmap and see if you can find a
        // valid combination of classes to satisfy the prereqs (dfs). If you can, move on, if not,
        // return false. All prereqs must be met to return true

        for (int i = 0; i < prerequisites.length; i++) {
            int course = prerequisites[i][0];
            int prereq = prerequisites[i][1];

            map.putIfAbsent(course, new ArrayList<>());

            map.get(course).add(prereq);
        }
        // now have map filled with all of the prereqs
        // now need to loop through the prereqs to see if all prereqs can be met
        for (int course : map.keySet()) {
            if (dfs(course) == false) {
                return false;
            }

            // Can I successfully complete this course?
        }
        return true;
    }

    private boolean dfs(int course) {
        if (!map.containsKey(course)) {
            return true; // course doesn't exist in the map. No prereqs and can be taken
        }
        if (possible.contains(course)) {
            return true; // already found a valid path using this prereq. don't need to redo work
        }
        if (visiting.contains(course)) {
            return false; // cycle detected
        }
        visiting.add(course);
        // map contains this course, so need to see if the prereqs can be met
        ArrayList prereqs = map.get(course); // ArrayList of all prereqs. Loop through
        for (int prereq : map.get(course)) {
            if (!dfs(prereq)) {
                return false;
            }
        }
        visiting.remove(course);
        possible.add(course);

        return true;
    }
}
