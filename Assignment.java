class Employee{
    protected String name;
     protected int employeeId;
     protected double salary;

    Employee(String name,int employeeId,double salary){
       this.name=name;
       this.employeeId=employeeId;
       this.salary=salary;
    }

    void displayDetails(){
        System.out.println("Name:"+name);
        System.out.println("ID:"+employeeId);
    }

    void calculateSalary(){
        System.out.println("Salary:"+salary);
    }
}
class FullTimeEmployee extends Employee{
    private double bonus;

    FullTimeEmployee(String name,int id,double salary,double bonus){
       super(name,id,salary);
       this.bonus=bonus;
    }

    @Override
    void calculateSalary(){
        double totalSalary=salary+bonus;
        System.out.println("Total Salary (Full-time): "+totalSalary);
    }
}
class PartTimeEmployee extends Employee{
    private int hoursWorked;
    private double hourlyRate;

    PartTimeEmployee(String name,int id,int hoursWorked,double hourlyRate){
        super(name,id,0);
        this.hoursWorked=hoursWorked;
        this.hourlyRate=hourlyRate;
    }

    @Override
    void calculateSalary(){
        double pay=hoursWorked*hourlyRate;
        System.out.println("Total Pay(Part-Time):"+pay);
    }
}


public class Assignment {
    public static void main(String[] args) {
        FullTimeEmployee f1=new FullTimeEmployee("Sonu", 101, 30000, 50000);
        PartTimeEmployee p1=new PartTimeEmployee("Riya", 102, 20, 200);

        System.out.println("Full-Time Employee:");
        f1.displayDetails();
        f1.calculateSalary();

        System.out.println("\nPart-time Employee:");
        p1.displayDetails();
        p1.calculateSalary();
    }

}


