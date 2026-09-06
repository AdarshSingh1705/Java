public class Main {
    public static void main(String[] args) {

        Employee tim = new Employee("Tim", "11/11/1985", "01/01/2020");
        System.out.println(tim);
        System.out.println("Age = " + tim.getAge());
        System.out.println("Pay = " + tim.collectPay());

        SalariedEmployee Joe = new SalariedEmployee("Joy", "12/12/1999", "11/11/2022", 35000);
        System.out.println(Joe);
        System.out.println("Joe's pay check = " + Joe.collectPay());

        Joe.retire();
        System.out.println("Joe's Pension check = $" + Joe.collectPay());

        HourlyEmployee Mary = new HourlyEmployee("Mary", "05/05/1970", "03/03/2021", 15);
        System.out.println(Mary);
        System.out.println("Mary's Paycheck = $" + Mary.collectPay());
        System.out.println("Mary's Holiday Pay = $" + Mary.getDoublePay()) ;
    }
}
