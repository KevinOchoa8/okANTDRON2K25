package okANTDRON2K25.okAtaqueArsenal;

public class okAntCiberDron implements IokIA {

    private okBBA okBomba;
    private static final java.util.Set<Character> coordenadasValidas = java.util.Set.of('7', '9');
    
    public okAntCiberDron() {
        this.okBomba = new okBBA();
    }

    @Override
    public boolean okBuscar(String okTA, String okGeoposicion) {
        
        if (!esCoordenadaValida(okGeoposicion)) {
            return false; 
        }

        boolean okExplode = okBomba.okDestruirArsenal(okTA, okGeoposicion);

        if (okExplode) {
            System.out.println("\nCOORDENADAS DE UCRANIANAS A DESTRUIR:");
            System.out.printf("| %-12s | %-10s | %-15s |\n", "Geoposición", "Tipo Arsenal", "Acción");
            System.out.printf("| %-12s | %-10s | %-15s |\n", okGeoposicion, okTA, "Explotado");
        }

        return okExplode;
    }

    private boolean esCoordenadaValida(String okGeoposicion) {
        if (okGeoposicion == null || okGeoposicion.isEmpty()) {
            return false;
        }
        char okultimoChar = okGeoposicion.charAt(okGeoposicion.length() - 1);
        return coordenadasValidas.contains(okultimoChar);
    }
}
