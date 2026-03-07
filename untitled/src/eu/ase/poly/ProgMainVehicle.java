package eu.ase.poly;

public class ProgMainVehicle {
    public static void main(String[]args){
        Auto a = null;
        try{
            a = new Auto(1200,5);
            System.out.println(a.display());
        }
        catch(Exception e){
            throw new RuntimeException(e);
        }
        Vehicle v = null;
        Plane p = new Plane(15000,12,2);
        v=a; //auto este si un vehicle - upcasting, este implicit si nu este nevoie sa scriem asta
        System.out.println(v.display());//dynamic binding
        v = p;
        System.out.println(v.display());//afiseaza plane

        Vehicle v0 =null;
        p = (Plane)v0; // downcast - nu orice Vehicle este un Plane
       // p = a; - NU SE POATE!! - ClassCostException

        Movement m = null;
        try{
            m = new Auto (1900, 4);//new Auto - obiect salvat in heap, m-variabila in stack
        }
        catch(Exception e){
            throw new RuntimeException(e);
        }
        m.startEngine();
        m.stopEngine();

    }

}
