package testing;

import eu.ase.poly.Auto;
import org.junit.Assert;
import org.junit.Test;

public class JUnitEvaluation {
    @Test
    public void testAutoSetDoorsNoLt0() throws Exception {
        Auto a = new Auto();
        try{
            a.setDoorsNo(-5); // daca ii dau -5 intra direct in catch
            Assert.fail("setDoorNo accepts negative values");
        }
        catch(Exception e){
            // OK!
            System.out.println("OK!");
        }
    }

    @Test
    public void testSetDoorsNo(){
        Auto a = new Auto();
        try{
            a.setDoorsNo(4);
            Assert.assertEquals(4,a.getDoorsNo());
        }
        catch(Exception e){
            throw new RuntimeException(e);
        }
    }
}
