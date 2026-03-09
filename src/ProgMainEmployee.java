public class ProgMainEmployee {
    public static void main(String[]args){
        Employee[] employees=new Employee[2];
        employees[0]=new Programmer();
        employees[1]=new Manager();

        for(int i=0; i<employees.length;i++) {
            System.out.println("Employee: " + employees[i].display());

            if (employees[i] instanceof Programmer) {
                Programmer p = (Programmer) employees[i];
            }

            if (employees[i] instanceof Manager) {
                Manager m = (Manager) employees[i];
            }
        }

        Programmer p1=new Programmer("Ana",3000,10);
        Programmer p2=new Programmer("Maria", 2000, 10);

    if(p1==p2){
        System.out.println("p1==p2");
    }
    else {
        System.out.println("p1!=p2");
    }

    if (p1.equals(p2)) {
        System.out.println("p1 equals p2");
    } else {
        System.out.println("p1 not equals p2");
    }
    }
}
