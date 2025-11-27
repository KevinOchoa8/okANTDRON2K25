package okANTDRON2K25.okHormiga;

public class okCarnivoro extends okAlimento {
    
    public okCarnivoro() {
        super();
        this.okNombreAlimento = "Pollo"; 
    }

    @Override
    public String toString() {
        return "Alimento: " + okNombreAlimento; 
    }
}
