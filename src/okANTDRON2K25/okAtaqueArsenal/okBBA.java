package okANTDRON2K25.okAtaqueArsenal;

public class okBBA { //Refactorización (Clase agregada)

    private int     okEstadoActual;
    private String  okArsenalProcesado;
    private boolean okDestruido;
    private String  okCoordenada;

    public okBBA() {
        this.okEstadoActual = 0; 
        this.okArsenalProcesado = "";
        this.okDestruido = false;
        this.okCoordenada = "";
    }

    public boolean okDestruirArsenal(String oktipoArsenal, String okcoordenada) {
        this.okArsenalProcesado = oktipoArsenal;
        this.okCoordenada = okcoordenada;
        this.okEstadoActual = 0; 

        for (char simbolo : oktipoArsenal.toCharArray()) {
            okEstadoActual = okFuncionDelta(okEstadoActual, simbolo);

            if (okEstadoActual == 5) {
                this.okDestruido = false;
                return false;
            }
        }

        // Aceptar estados q2 (ab), q3 (abc+ para Coord-07) y q4 (abc+d+ para Coord-09)
        this.okDestruido = (okEstadoActual == 2 || okEstadoActual == 3 || okEstadoActual == 4);


        return this.okDestruido;
    }

 
    private int okFuncionDelta(int estado, char simbolo) {
        switch (estado) {
            case 0: 
                if (simbolo == 'a') return 1; 
                break;

            case 1: 
                if (simbolo == 'b') return 2; 
                break;

            case 2: 
                if (simbolo == 'c') return 3; 
                break;

            case 3: 
                if (simbolo == 'c') return 3; 
                if (simbolo == 'd') return 4; 
                break;

            case 4: 
                if (simbolo == 'd') return 4; 
                break;
        }
        return 5; 
    }

    public boolean okesDestruido() {
        return okDestruido;
    }

    public int okObtenerEstadoFinal() {
        return okEstadoActual;
    }

    public String okObtenerArsenal() {
        return okArsenalProcesado;
    }

    public String okObtenerCoordenada() {
        return okCoordenada;
    }
}
