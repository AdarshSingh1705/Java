public class Main {
    public  static void main(String[] args){

        for(int i=0; i<= 5; i++){
            LPAStudent s = new LPAStudent("s92300" + i,
                    switch (i){
                        case 1 -> "Mary";
                        case 2 -> "corol";
                        case 3 -> "Tim";
                        case 4 -> "HArry";
                        case 5 -> "Lisa";
                        default -> "Anonymous";
                    },
                    "05//11/1985",
                    "Java Masterclass"
                    );
            System.out.println(s);
        }

        Student pojoStudent = new Student("s923006", "Ann", "05/11/1985", "Java MasterClass");
        LPAStudent recordStudent = new LPAStudent("2923007", "Bill", "05/11/1986", "Java MasterClass");

        System.out.println(pojoStudent);
        System.out.println(recordStudent);

        pojoStudent.setClassList(pojoStudent.getClassList() + ", Java OCP Exam 829");

        System.out.println(pojoStudent.getName() + "is taking " + pojoStudent.getClassList());
        System.out.println(recordStudent.name() + "is taking " + recordStudent.classList());

    }
}
