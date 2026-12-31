// Interface Abstract Class, Inheritance and method Overriding;
abstract class employee{
    abstract double calculatesalary();
}
interface printabale{
    void DisplaySalary();
}

class FulltimeEmployee extends employee implements printabale{
    private double salary;
    public void setSalary(double salary){
        this.salary = salary;
    }
    @Override
    public double calculatesalary(){
        return salary;
    }
    
    public void DisplaySalary(){
        System.out.println(calculatesalary());
    }
}
class CommisionEmployee extends employee implements printabale{
    private double totalSales;
    private double commissionRate; // e.g., 0.10 for 10%
    private double baseSalary;
    public void setSalary(double totalSales, double commissionRate, double baseSalary){
        this.baseSalary = baseSalary;
        this.commissionRate = commissionRate;
        this.totalSales = totalSales;
    }
    @Override
    public double calculatesalary() {
        return baseSalary + (totalSales * commissionRate);
    }
    public void DisplaySalary(){
        System.out.println(calculatesalary());
    }
}

public class q3 {
    public static void main(String[] args) {
        FulltimeEmployee fe1 = new FulltimeEmployee();
        fe1.setSalary(120000);
        fe1.DisplaySalary();
        CommisionEmployee ce1 = new CommisionEmployee();
        ce1.setSalary(50000, 0.10, 20000);
        ce1.DisplaySalary();
    }
}
