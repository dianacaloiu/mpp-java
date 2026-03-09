public class Manager extends Employee {
    private int bonus;

    public Manager(){
        super();
        this.bonus=0;
    }

    @Override
    public double computeSalary(){
        return this.getBaseSalary()+bonus;
    }

    @Override
    public String display(){
        return new String("Manager: "+ this.getName() + ", bonus: "+ this.bonus + ", salary: " + this.computeSalary());
    }
}
