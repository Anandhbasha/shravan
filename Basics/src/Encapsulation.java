public class Encapsulation {
    public static void main(String[] args) {
        BankAccount bal = new BankAccount();
        bal.deposit(1500);
        System.out.println(bal.getBalance());
    }
}

class BankAccount{
    private double balance =0;

    public void deposit(double amount){
        if(amount>0){
            balance=balance+amount;
        }
    }
    double getBalance(){
        return balance;
    }
}