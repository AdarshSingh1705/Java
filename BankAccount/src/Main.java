public class Main {
    public static void main(String[] args){

        Account AdarshAcc = new Account();

//        Account AdarshAcc = new Account("12345", 500.00, "Adarsh Singh", "myEmail@gmail.com", "(+91) 123-456-7890" );

        System.out.println(AdarshAcc.getNumber());
        System.out.println(AdarshAcc.getBalance());
//        AdarshAcc.setNumber("12345");
//        AdarshAcc.setBalance(1000.00);
//        AdarshAcc.setCustomerName("Adarsh Singh");
//        AdarshAcc.setCustomerEmail("myemial@gmail.com");
//        AdarshAcc.setCustomerPhone("(+91) 123-456-1234");

        AdarshAcc.withdrawFunds(100.00);
        AdarshAcc.depositFunds(250);
        AdarshAcc.withdrawFunds(50);

        AdarshAcc.withdrawFunds(200);

        AdarshAcc.depositFunds(100);
        AdarshAcc.withdrawFunds(45.55);
        AdarshAcc.withdrawFunds(54.56);

        AdarshAcc.withdrawFunds(54.45);



    }
}
