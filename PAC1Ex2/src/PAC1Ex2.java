public class PAC1Ex2 {

    private static final double FOLLOWER_CONVERSION_RATE = 0.05;
    // Los índices del array son 0-3, pero los IDs son 1-4. Hay que restar 1 al acceder.
    private static final double[] PLATFORM_MULTIPLIERS = {1.0, 1.3, 2.5, 3.0};
    private static final int BASE_REACH = 500;

    public static final String MSG_RESULT = "Estimated campaign reach: %.0f views across %d valid posts.";
    public static final String MSG_ERROR = "[WARNING] %d invalid platforms detected.";

    // Validación de seguidores [1.000 - 10.000.000]
    public static boolean isValidFollowerCount(int followers) {
        // TODO
        return followers >= 1_000 && followers <= 10_000_000 ? true : false;
    }

    // Validación de ID de plataforma (1 a 4)
    public static boolean isValidPlatform(int platformId) {
        // TODO
        switch (platformId){
            case 1:
            case 2:
            case 3:
            case 4:
                return true;
            default:
                return false;
        }
    }

    // Obtener multiplicador según ID
    public static double getViralMultiplier(int platformId) {
        // TODO
        switch (platformId){
            case 1:
                return PLATFORM_MULTIPLIERS[0];
            case 2:
                return PLATFORM_MULTIPLIERS[1];
            case 3:
                return PLATFORM_MULTIPLIERS[2];
            case 4:
                return PLATFORM_MULTIPLIERS[3];
            default:
                return 0.0;
        }
    }

    // Cálculo de fórmula matemática
    public static double calculateReach(int followers, int platformId) {
       //  TODO
        //double reach = 0.0;
        /*if(PLATFORM_MULTIPLIERS[platformId] == platformId){
            return reach = BASE_REACH + (followers * 0.05 * PLATFORM_MULTIPLIERS[platformId] );
        }else {
            return 0.0;
        }*/
        return  BASE_REACH + (followers * 0.05 * getViralMultiplier(platformId));
    }

    // Proceso del array e impresión de resultados
    public static void predictCampaignTotal(int followers, int[] platformIds) {
        // TODO
        double total = 0.0;
        int unsupportedPLatform = 0, supportedPLatform = 0;
        for(int i=0; i<platformIds.length; i++) {
            //if(platformIds[i] == PLATFORM_MULTIPLIERS[platformIds[i]]) {
            if(isValidPlatform(platformIds[i])){
                total += calculateReach(followers, platformIds[i]);
                supportedPLatform++;
            }else{
                unsupportedPLatform++;
            }
        }
        String validtext = "Estimated campaign reach: " + (int)total + " views across " + supportedPLatform + " valid posts.\r\n";
        String invalidtext = "Estimated campaign reach: "+(int)total+" views across "+supportedPLatform+" valid posts.\r\n[WARNING] " +unsupportedPLatform+" invalid platforms detected.\r\n";

        //Se debe modificar la condicion para que entre con invalidPLatforms > 0 a la vez que validPLatforms > 0 tambien
        if( (supportedPLatform > 0 && unsupportedPLatform == 0) || (supportedPLatform == 0 && unsupportedPLatform == 0) ){
            System.out.print(validtext);
        }else if( (supportedPLatform > 0 && unsupportedPLatform > 0) || (supportedPLatform == 0 && unsupportedPLatform > 0) ) {
            System.out.print(invalidtext);
        }
    }
}// Class ends