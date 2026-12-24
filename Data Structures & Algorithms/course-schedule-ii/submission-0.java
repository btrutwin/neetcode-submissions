class Solution {
    HashSet<Integer> possible = new HashSet<>();
    HashSet<Integer> visiting = new HashSet<>();
    HashMap<Integer, ArrayList<Integer>> map = new HashMap<>();
    public ArrayList<Integer> ordering = new ArrayList<>();

    public int[] findOrder(int numCourses, int[][] prerequisites) {
        int[] result = new int[numCourses];
        for (int i = 0; i < prerequisites.length; i++) {
            int course = prerequisites[i][0];
            int prereq = prerequisites[i][1];

            map.putIfAbsent(course, new ArrayList<>());
            map.get(course).add(prereq);
        }
        // now have a loaded up HashMap

        for (int i = 0; i < numCourses; i++) {
            if (map.containsKey(i)) {
                continue;
            }
            possible.add(i);
            ordering.add(i);
        }

        for (int course : map.keySet()) {
            // now looping through each course in the Set from the HashMap
            // first course at 0 might be {1,2}, so we need to loop through 1 then 2 and check the
            // prereqs for each
            if (dfs(course, ordering) == false) {
                return new int[0];
            }
        }

        for (int i = 0; i < ordering.size(); i++) {
            result[i] = ordering.get(i);
        }

        return result;

        // if we get to here, we have to have a valid combination of courses. Convert our list into
        // array and return

        // need to do same thing as course schedule, but create an array of a valid ordering of
        // courses to take course has to be after its prereqs for it to be a valid ordering - base
        // case puts it in front
    }

    private boolean dfs(int course, ArrayList<Integer> ordering) {
        if (visiting.contains(course)) {
            return false; // cycle detected
        }
        if (possible.contains(course)) {
            // since we've found a possible path with this course, we need to go back up a layer and
            // place the course after this prereq. Just return?
            return true; // don't need to add here since this course should already be in the list
        }
        // course now has a prereq and hasn't been explored before. Need to explore all paths from
        // here
        visiting.add(course);
        // I got to here before having to look back at Course Schedule 1

        for (int prereq : map.get(course)) {
            if (!dfs(prereq, ordering)) {
                return false;
            }
        }
        // getting here means dfs was always true. Can now add course, remove from visiting, then
        // add to possible
        ordering.add(course);
        visiting.remove(course);
        possible.add(course);

        return true;
    }
}
