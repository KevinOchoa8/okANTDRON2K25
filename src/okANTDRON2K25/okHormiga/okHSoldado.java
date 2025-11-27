package okANTDRON2K25.okHormiga;

public class okHSoldado implements IokHormiga  { //Refactorización (clase implemenatada)

    private String okEstadoVida; 

    public okHSoldado() {
        this.okEstadoVida = "Inicial";
    }
    
    @Override
    public boolean okComer(okAlimento okAlimento) {
        
        if (okAlimento instanceof okCarnivoro) {
            this.okEstadoVida = "VIVE";
            System.out.println("HSoldado ha comido " + okAlimento.okGetNombreAlimento() + ". Estado: VIVE.");
            return true;
        } else {
            this.okEstadoVida = "MUERE";
            System.out.println("HSoldado ha comido " + okAlimento.okGetNombreAlimento() + ". Estado: MUERE.");
            return false;
        }
    }

    public String okGetEstadoVida() {
        return okEstadoVida;
    }
}
