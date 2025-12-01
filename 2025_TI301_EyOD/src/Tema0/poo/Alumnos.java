
package Tema0.poo;

public class Alumnos  extends Usuario{

    public String CN;

    public Alumnos(String firstName, String lastName) {
        super(firstName, lastName);
    }

    public Alumnos(String CN, String firstName, String lastName) {
        super(firstName, lastName);
        this.CN = CN;
    }

    

    public String getCN() {
        return CN;
    }
    
    
    
}
