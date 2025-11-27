package okANTDRON2K25.okUtility;

public class okTools {

    public static final String COLOR_RESET = "\u001B[0m";
    public static final String COLOR_RED = "\u001B[31m";
    public static final String COLOR_GREEN = "\u001B[32m";
    public static final String COLOR_YELLOW = "\u001B[33m";
    public static final String COLOR_BLUE = "\u001B[34m";
    public static final String COLOR_PURPLE = "\u001B[35m";
    public static final String COLOR_CYAN = "\u001B[36m";
    public static final String[] COLORS = {
        COLOR_RED,
        COLOR_GREEN,
        COLOR_YELLOW,
        COLOR_BLUE,
        COLOR_PURPLE,
        COLOR_CYAN 
    };

    public static String okLoading(){
        int okindex;
        String okcolor;
        String okanimation = "\\|/-|";

        for (int i = 0; i <= 100; i++) {
            okindex = i % okanimation.length();
            okcolor = COLORS[i % COLORS.length];
            
            System.out.print("\r" + okcolor + okanimation.charAt(okindex) + "  " + i + "%");
            
            try {
                Thread.sleep(30);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
        
        System.out.println("\n");
        return COLOR_RESET;
    }
}

