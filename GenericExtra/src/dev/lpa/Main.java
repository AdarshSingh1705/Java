import dev.lpa.model.LPAStudent;
import dev.lpa.model.LPAStudentComparator;
import dev.lpa.util.QueryList;

import java.util.Comparator;
import java.util.List;

public class Main {

    public static void main(String[] args){

        QueryList<LPAStudent> queryList = new QueryList<>();
        for(int i=0; i<25; i++){
            queryList.add(new LPAStudent());
        }

        System.out.println("Ordered");
        queryList.sort(Comparator.naturalOrder());
        printList(queryList);

        System.out.println("MAtches");
        var match = queryList
                .getMatches("PercentComplete", "50")
                        .getMatches("Course", "Python");
        match.sort(new LPAStudentComparator());
        printList(match);

        System.out.println("Ordered");
        match.sort(null);
        printList(match);
    }


    public static void printList(List<?> students){

        for (var student : students){
            System.out.println(student);
        }
    }
}


















//package dev.lpa;
//
//import com.sun.tools.javac.Main;
//import dev.lpa.model.LPAStudent;
//import dev.lpa.model.Student;
//import dev.lpa.util.QueryItem;
//import dev.lpa.util.QueryList;
//
//import java.util.ArrayList;
//import java.util.List;
//
//record Employee(String name) implements QueryItem {
//
//    @Override
//    public boolean matchFieldValue(String filedName, String value){
//        return false;
//    }
//}
//
//public class Main {
//    public static void main(String[] args) {
//
//        int studentCount = 10;
//        List<Student> students = new ArrayList<>();
//        for(int i=0; i<studentCount; i++){
//            students.add(new Student());
//        }
////        printList(students);
//        printMoreList(students);
//
//        List<LPAStudent> lpaStudents = new ArrayList<>();
//        for(int i=0; i<studentCount; i++){
//            lpaStudents.add(new LPAStudent());
//        }
////        printList(lpaStudents);
//        printMoreList(lpaStudents);
//        testList(new ArrayList<>(List.of("Able", "Barry", "Charlie")));
//        testList(new ArrayList<>(List.of(1, 2, 3)));
//
//        var queryList = new QueryList<>(lpaStudents);
//        var matches = queryList.getMatches(
//                "Course", "Java");
//
//        printMoreList(matches);
//
//        var student2021 =
//                QueryList.getMatches(students, "YearStarted", "2021");
//        printMoreList(student2021);
//
////        QueryList<Employee> employeeQueryList = new QueryList<>();
//
//    }
//
//    public static void printMoreList(List<? extends Student> students){
//
//        for(var student: students){
//            System.out.println(student.getYearStarted()+ " " + student);
//        }
//        System.out.println();
//    }
//
//    public static void testList(List<?> list){
//        for(var element : list){
//            if(element instanceof String s){
//                System.out.println("String: "+ s.toUpperCase());
//            }
//            else if(element instanceof  Integer i){
//                System.out.println("Integer: " + i.floatValue());
//            }
//        }
//    }
//
////    public static void testList(List<String> list){
////
////        for(var element : list){
////            System.out.println("String: " + element.toUpperCase());
////        }
////    }
////
////    public static void testList(List<Integer> list){
////
////        for(var element : list){
////            System.out.println("String: " + element.floatValue());
////        }
////    }
//
//    //  Generic methods here
////    public static <T extends Student> void printList(List<T> students){
////        for(var student: students){
////            System.out.println(student.getYearStarted()+ " " + student);
////        }
////        System.out.println();
////    }
//
//}
