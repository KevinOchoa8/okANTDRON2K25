package okANTDRON2K25;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import okANTDRON2K25.okAtaqueArsenal.okAntCiberDron;
import okANTDRON2K25.okUtility.okAFDAnalizador;
import okANTDRON2K25.okUtility.okTools;


public class okAppEstrategiaRusia {
    
    private static final String okNombre    = "Kevin Ochoa";
    private static final String okCedula    = "1726941279"; 
    private static final String okRutaCvs   = "src\\okANTDRON2K25\\OchoaKevin.cvs";
    private static final String okSeparador = ";";

    public void okEstrategiaRusia() {

        System.out.println("========== INFORMACIÓN ==========");
        System.out.println("Nombre: " + okNombre);
        System.out.println("Cédula: " + okCedula);
        System.out.println("================================================\n");

        okAFDAnalizador afd = new okAFDAnalizador();
        okAntCiberDron dron = new okAntCiberDron();

        List<String> lineas = new ArrayList<>();


        try (BufferedReader br = new BufferedReader(new FileReader(okRutaCvs))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                if (!linea.trim().isEmpty()) {
                    lineas.add(linea);
                }
            }
        } catch (IOException e) {
            System.err.println("Error al leer el archivo: " + e.getMessage());
            e.printStackTrace();
            return;
        }

        boolean cedulaUltimoImpar = false;
        try {
            char ultimo = okCedula.charAt(okCedula.length() - 1);
            int dig = Character.getNumericValue(ultimo);
            cedulaUltimoImpar = (dig % 2 != 0);
        } catch (Exception ex) {
            cedulaUltimoImpar = false;
        }

        int okindice = 0;
        for (String l : lineas) {
            okindice++;
            System.out.printf("=== Procesando línea %d ===\n", okindice);
            if (cedulaUltimoImpar) {
                mostrarLoadingAnimado();
            } else {
                System.out.println("Loading: saltado (último dígito de cédula es par)");
            }

            System.out.println(l);

            String[] okcampos = l.split(okSeparador);
            if (okcampos.length >= 2) {
                String okgeoposicion = okcampos[0].trim();
                String oktipoArsenal = okcampos[okcampos.length - 1].trim();

                afd.procesarLinea(l.replace("\r", "").replace("\n", ""));

                boolean okExplotar = dron.okBuscar(oktipoArsenal, okgeoposicion);
                if (!okExplotar) {
                    System.out.println("  Coordenada no válida o arsenal rechazado");
                }
            }

            System.out.println();
        }
    }

    private static void mostrarLoadingAnimado() {
        okTools.okLoading();
    }

}
