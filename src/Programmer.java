public class Programmer extends Employee {
    private int overtimeHours;

    public Programmer(){
        super();
        this.overtimeHours=0;
    }
    public Programmer(String name, int baseSalary, int overtimeHours){
        super(name,baseSalary);
        this.overtimeHours=5;
    }

    @Override
    public double computeSalary(){
        return this.getBaseSalary()+overtimeHours*20;
    }

    @Override
    public String display(){
        return new String("Programmer: "+ this.getName() + ", overtimeHours: "+ this.overtimeHours + ", salary: " + this.computeSalary());
    }

}


