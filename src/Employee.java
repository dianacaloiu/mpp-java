public class Employee implements Payable {
    private String name;
    private int baseSalary;

    public Employee(){
        this.name="Anonim";
        this.baseSalary=0;
    }
    public Employee(String name, int baseSalary){
        this.name=name;
        this.baseSalary=baseSalary;
    }

    public String getName(){
        return name;
    }

    public int getBaseSalary() {
        return baseSalary;
    }

    public String display(){
        return new String("Employee name: " + this.name + ", base salary: " + this.baseSalary);
    }

    @Override
    public double computeSalary(){
        return baseSalary;
    }
}
