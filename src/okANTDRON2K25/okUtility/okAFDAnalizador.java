package okANTDRON2K25.okUtility;

import java.util.ArrayList;
import java.util.List;

public class okAFDAnalizador { //Refactoización (Clase faltante agregada)

    private List<String> lineasProcesadas;

    public okAFDAnalizador() {
        this.lineasProcesadas = new ArrayList<>();
    }

    public void procesarLinea(String linea) {
        if (linea == null || linea.isEmpty()) return;

        String[] partes = linea.split(";");
        if (partes.length >= 1) {
            if (partes.length > 1) {
                String arsenal = partes[partes.length - 1].trim();
                if (!arsenal.isEmpty()) {

                }
            }

            lineasProcesadas.add(linea);
        }
    }
}
