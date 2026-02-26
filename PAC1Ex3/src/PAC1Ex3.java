public class PAC1Ex3 {

    public static final int MAX_ROWS = 10;
    public static final int MAX_COLUMNS = 10;
    public static final int SECTOR_SIZE = 50;
    public static final double BASE_OUTPUT = 1200.0;
    public static int lengthSector = MAX_COLUMNS * SECTOR_SIZE;
    public static int widthSector = MAX_ROWS * SECTOR_SIZE;

    private static final int[][] PANEL_MODELS = {
            {0, 0, 1, 1, 2, 2, 1, 1, 0, 0},
            {0, 1, 1, 2, 2, 2, 2, 1, 1, 0},
            {1, 1, 2, 2, 3, 3, 2, 2, 1, 1},
            {1, 2, 2, 3, 3, 3, 3, 2, 2, 1},
            {2, 2, 3, 3, 3, 3, 3, 3, 2, 2},
            {2, 2, 3, 3, 3, 3, 3, 3, 2, 2},
            {1, 2, 2, 3, 3, 3, 3, 2, 2, 1},
            {1, 1, 2, 2, 3, 3, 2, 2, 1, 1},
            {0, 1, 1, 2, 2, 2, 2, 1, 1, 0},
            {0, 0, 1, 1, 2, 2, 1, 1, 0, 0}
    };

    private static final double[] MODEL_PERFORMANCE = {0.65, 0.80, 0.92, 0.99};

    public static boolean isValidCoordinate(int x, int y) {
        // TODO
        //int lengthSector = MAX_COLUMNS * SECTOR_SIZE;
        //int widthSector = MAX_ROWS * SECTOR_SIZE;

        /*if( (x >= 0 && x < widthSector) && (y >= 0 && y < lengthSector) )
            return true;
        else //if( x == widthSector || y == lengthSector)
            return false;*/

        //return true;
        return (x >= 0 && x < widthSector) && (y >= 0 && y < lengthSector);
    }

    public static int getPanel(int x, int y) {
        // TODO
        if( isValidCoordinate(y,x) == true ){
            return PANEL_MODELS[(int)(y/SECTOR_SIZE)][(int)(x/SECTOR_SIZE)];
        }

        return -1;
    }

    public static double getEfficiencyAt(int x, int y) {
        // TODO
        //int panelId;
        //panelId = getPanel(y,x);

        if( (getPanel(y,x) > MODEL_PERFORMANCE.length) || (getPanel(y,x)<0) )
            return 0.0;

        return MODEL_PERFORMANCE[(getPanel(y,x))];
        //return 0.0;
    }

    public static double calculateWeatherFactor(double cloudDensity) {
        // TODO
        return ( cloudDensity > 0.8 ) ? 0.1 : 1.0 - cloudDensity;
    }

    public static double calculateTotalProduction(int x, int y, double cloudDensity) {
        // TODO
        return (isValidCoordinate(x,y)) ? (
                BASE_OUTPUT * getEfficiencyAt(x,y) * calculateWeatherFactor(cloudDensity)
                ) : 0.0;
    }

}