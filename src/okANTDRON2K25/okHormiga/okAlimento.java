package okANTDRON2K25.okHormiga;

public abstract class okAlimento {
    
        protected String okNombreAlimento;

        public okAlimento() {
    
        }
        
        public String okGetNombreAlimento() {
            return okNombreAlimento;
        }

        @Override
        public abstract String toString();
}

