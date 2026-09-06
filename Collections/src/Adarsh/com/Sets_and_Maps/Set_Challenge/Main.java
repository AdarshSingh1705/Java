package Adarsh.com.Sets_and_Maps.Set_Challenge;

import java.util.*;

public class Main {

    public static void main(String[] args) {

        Set<Task> tasks =  TaskData.getTasks("all");
        sortAndPrint("All Tasks", tasks);

        Comparator<Task> sortByPriority = Comparator.comparing(Task::getPriority);
        Set<Task> annsTasks = TaskData.getTasks("Ann");
        sortAndPrint("Ann's Tasks", annsTasks, sortByPriority);

        Set<Task> bobsTasks = TaskData.getTasks("Bob");
        Set<Task> carolsTask = TaskData.getTasks("Carol");
        List<Set<Task>> sets = List.of(annsTasks, bobsTasks, carolsTask);

        Set<Task> assignedTasks = getUnion(sets);
        sortAndPrint("Assigned Tasks", assignedTasks);

        Set<Task> everyTask = getUnion(List.of(tasks, assignedTasks));
        sortAndPrint("The True All Tasks", everyTask);

        Set<Task> missingTask = getDifference(everyTask, tasks);
        sortAndPrint("Missing Tasks", missingTask);

        Set<Task> unassignedTasks = getDifference(tasks, assignedTasks);
        sortAndPrint("Unassigned Tasks", unassignedTasks, sortByPriority);

         Set<Task> overlap = getUnion(List.of(
                 getIntersection(annsTasks, bobsTasks),
                 getIntersection(carolsTask, bobsTasks),
                 getIntersection(annsTasks, carolsTask)
         ));
         sortAndPrint("Assigned to Multiples", overlap, sortByPriority);

         List<Task> overlapping = new ArrayList<>();
         for(Set<Task> set : sets){
             Set<Task> dupes = getIntersection(set, overlap);
             overlapping.addAll(dupes);
         }
         Comparator<Task> priortyNatural = sortByPriority.thenComparing(
                 Comparator.naturalOrder());
        sortAndPrint("Overlapping", overlapping, priortyNatural);

    }

    private static void sortAndPrint(String header, Collection<Task> collection){
        sortAndPrint(header, collection, null);
    }

    private static void sortAndPrint(String header, Collection<Task> collection,
                                     Comparator<Task> sorter){
        String lineSeparator = ("=".repeat(43));
        System.out.println(lineSeparator);
        System.out.println(header);
        System.out.println(lineSeparator);

        List<Task> list = new ArrayList<>(collection);
        list.sort(sorter);
        list.forEach(System.out::println);
    }

    private  static Set<Task> getUnion(List<Set<Task>> set){

        Set<Task> union  = new HashSet<>();
        for(var taskSet : set){
            union.addAll(taskSet);
        }
        return union;
    }

    private static Set<Task> getIntersection(Set<Task> a, Set<Task> b) {
        Set<Task> intersect = new HashSet<>(a);
        intersect.retainAll(b);
        return intersect;
    }

    private static Set<Task> getDifference(Set<Task> a, Set<Task> b) {
        Set<Task> result = new HashSet<>(a);
        result.removeAll(b);
        return result;
    }

}
