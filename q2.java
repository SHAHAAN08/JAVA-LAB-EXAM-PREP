// PUBLIC/PRIVATE access Modifires
class bankaccount{
    private double balance;
    public void setBalance(double b){
        balance = b;
    }
    public double getBalance(){
        return balance;
    }
    public void deposit(double ammount){
        if (ammount>0) {
            balance+=ammount;
        }
    }
    public void withdraw(double ammount){
        if (ammount>0 && ammount<=balance) {
            balance-=ammount;
        }
    }
}
// PART b
public class q2 {
    public static void main(String[] args) {
        
        bankaccount a1 = new bankaccount();
        a1.setBalance(70000);
        System.out.println(a1.getBalance());
        a1.deposit(100000);
        System.out.println(a1.getBalance());
        a1.withdraw(50000);
        System.out.println(a1.getBalance());

        
        
    }
}
