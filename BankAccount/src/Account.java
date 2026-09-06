public class Account {
        private String number;
        private double balance;
        private String customerName;
        private String customerEmail;
        private String customerPhone;

        public Account(){
            this("56789", 2.50, "Default Name", "Default Address", "Default Phone");
            System.out.println("Empty constructor called");
        }

        public Account(String number, double balance, String customerName, String Email, String Phone){
            System.out.println("Parameterized constructor is called! ");
            this.number = number; // also possible getNumber(number); but donot use becaue there might be cases where getter or setter don't get call then it will create problem
            this.balance = balance;
            this.customerName = customerName;
            customerEmail = Email; // parameter name is not same as field -
            customerPhone = Phone; // - name that's why we are not using this
        }

        public  void depositFunds(double depositAmount){
            balance += depositAmount;
            System.out.println("Deposit of $" + depositAmount + "made. New balance is $" + this.balance);
        }

        public void withdrawFunds(double withdrawAmount){
            if(balance - withdrawAmount < 0){
                System.out.println("Insufficient Funds! You only hace $" + balance + " in your acocunt");
            }
            else{
                balance -= withdrawAmount;
                System.out.println("withdrawal of $" + withdrawAmount + "processed, Remaining balance = $"+ this.balance);
            }
        }

        public String getNumber() {
            return number;
        }
        public void setNumber(String number) {
            this.number = number;
        }
        public double getBalance() {
            return balance;
        }
        public void setBalance(double balance){
            this.balance = balance;
        }

        public String getCustomerName(){
            return customerName;
        }
        public void setCustomerName(String customerName){
            this.customerName = customerName;
        }

        public String getCustomerEmail(){
            return  customerEmail;
        }
        public void setCustomerEmail(String customerEmail){
            this.customerEmail = customerEmail;
        }

        public String getCustomerPhone(){
            return customerPhone;
        }
        public void setCustomerPhone(String customerPhone){
            this.customerPhone = customerPhone;
        }



}
