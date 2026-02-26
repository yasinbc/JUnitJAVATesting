import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;
import static org.junit.jupiter.api.Assertions.*;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class PAC1Ex3Test {

    @Test
    @Order(1)
    @DisplayName("Validar coordenadas del mapa")
    public void testIsValidCoordinate() {
        assertTrue(PAC1Ex3.isValidCoordinate(0, 0));
        assertTrue(PAC1Ex3.isValidCoordinate(499, 499));
        assertFalse(PAC1Ex3.isValidCoordinate(500, 250));
        assertFalse(PAC1Ex3.isValidCoordinate(-1, 100));
        assertTrue(PAC1Ex3.isValidCoordinate(0, 499));
        assertFalse(PAC1Ex3.isValidCoordinate(500, 500));
    }

    @Test
    @Order(2)
    @DisplayName("Obtener id de modelo por coordenadas)")
    public void testGetPanel() {
        // Última coordenada dentro del sector [0,0]
        assertEquals(0, PAC1Ex3.getPanel(49, 49));

        // Cambio de columna (x pasa de 49 a 50) manteniendo fila 0
        // (50,49) -> row 0, col 1 -> modelo 0
        assertEquals(0, PAC1Ex3.getPanel(50, 49));

        // Cambio de fila (y pasa de 49 a 50) manteniendo columna 0
        // (49,50) -> row 1, col 0 -> modelo 0
        assertEquals(0, PAC1Ex3.getPanel(49, 50));

        // Cambio simultáneo a sector [1,1]
        // (50,50) -> row 1, col 1 -> modelo 1
        assertEquals(1, PAC1Ex3.getPanel(50, 50));

        // Esquina inferior derecha dentro del mapa
        assertEquals(0, PAC1Ex3.getPanel(499, 499));

        // Coordenadas representativas (punto interior de celda)
        // (10,10) -> row 0, col 0 -> modelo 0
        assertEquals(0, PAC1Ex3.getPanel(10, 10));

        // (225,110) -> row 2, col 4 -> modelo 3
        assertEquals(3, PAC1Ex3.getPanel(225, 110));

        // Borde superior derecho (y=0, x=499) -> row 0, col 9 -> modelo 0
        assertEquals(0, PAC1Ex3.getPanel(499, 0));

        // Borde inferior izquierdo (x=0, y=499) -> row 9, col 0 -> modelo 0
        assertEquals(0, PAC1Ex3.getPanel(0, 499));

        // Modelo 2 en [0,4]: cualquier coordenada con y en [0..49] y x en [200..249]
        assertEquals(2, PAC1Ex3.getPanel(200, 0));
        assertEquals(2, PAC1Ex3.getPanel(249, 49));

        // Modelo 3 en [2,4]: y en [100..149], x en [200..249]
        assertEquals(3, PAC1Ex3.getPanel(200, 100));
        assertEquals(3, PAC1Ex3.getPanel(249, 149));

        // Pruebas de bordes exactos de cambio de sector (x=99->col 1, x=100->col 2)
        // y=0 -> row 0
        assertEquals(0, PAC1Ex3.getPanel(99, 0));   // [0,1] -> 0
        assertEquals(1, PAC1Ex3.getPanel(100, 0));  // [0,2] -> 1

        // Pruebas de bordes exactos en y (y=99->row 1, y=100->row 2), x=0 -> col 0
        assertEquals(0, PAC1Ex3.getPanel(0, 99));   // [1,0] -> 0
        assertEquals(1, PAC1Ex3.getPanel(0, 100));  // [2,0] -> 1

        // Fuera del mapa
        assertEquals(-1, PAC1Ex3.getPanel(500, 0));
        assertEquals(-1, PAC1Ex3.getPanel(0, 500));
        assertEquals(-1, PAC1Ex3.getPanel(-1, 0));
        assertEquals(-1, PAC1Ex3.getPanel(0, -1));
    }

    @Test
    @Order(3)
    @DisplayName("Obtener eficiencia por coordenadas")
    public void testGetgetEfficiencyAt() {
        // Dentro del primer sector [0,0] (modelo 0 -> 0.65)
        assertEquals(0.65, PAC1Ex3.getEfficiencyAt(0, 0), 0.001);
        assertEquals(0.65, PAC1Ex3.getEfficiencyAt(49, 49), 0.001);

        // Cruce de columna: x=50 ya cae en col=1 (fila 0)
        // (50,0) -> sector [0,1] -> modelo 0 -> 0.65
        assertEquals(0.65, PAC1Ex3.getEfficiencyAt(50, 0), 0.001);

        // Cruce de fila: y=50 ya cae en row=1 (col 0)
        // (0,50) -> sector [1,0] -> modelo 0 -> 0.65
        assertEquals(0.65, PAC1Ex3.getEfficiencyAt(0, 50), 0.001);

        // Cruce doble: (50,50) -> sector [1,1] -> modelo 1 -> 0.80
        assertEquals(0.80, PAC1Ex3.getEfficiencyAt(50, 50), 0.001);

        // Zona con modelo 2: (200,0) -> sector [0,4] -> modelo 2 -> 0.92
        assertEquals(0.92, PAC1Ex3.getEfficiencyAt(200, 0), 0.001);

        // Zona con modelo 3: (200,100) -> sector [2,4] -> modelo 3 -> 0.99
        assertEquals(0.99, PAC1Ex3.getEfficiencyAt(200, 100), 0.001);

        // Esquinas del mapa
        assertEquals(0.65, PAC1Ex3.getEfficiencyAt(499, 0), 0.001);   // sector [0,9] -> modelo 0
        assertEquals(0.65, PAC1Ex3.getEfficiencyAt(0, 499), 0.001);   // sector [9,0] -> modelo 0
        assertEquals(0.65, PAC1Ex3.getEfficiencyAt(499, 499), 0.001); // sector [9,9] -> modelo 0

        // Coordenadas inválidas -> 0.0
        assertEquals(0.0, PAC1Ex3.getEfficiencyAt(-1, -1), 0.001);
        assertEquals(0.0, PAC1Ex3.getEfficiencyAt(-1, 10), 0.001);
        assertEquals(0.0, PAC1Ex3.getEfficiencyAt(10, -1), 0.001);
        assertEquals(0.0, PAC1Ex3.getEfficiencyAt(500, 10), 0.001);
        assertEquals(0.0, PAC1Ex3.getEfficiencyAt(10, 500), 0.001);
        assertEquals(0.0, PAC1Ex3.getEfficiencyAt(500, 500), 0.001);
    }

    @Test
    @Order(4)
    @DisplayName("Calcular factor por nubosidad")
    public void testCalculateWeatherFactor() {
        assertEquals(1.0, PAC1Ex3.calculateWeatherFactor(0.0), 0.001);
        assertEquals(0.5, PAC1Ex3.calculateWeatherFactor(0.5), 0.001);
        assertEquals(0.2, PAC1Ex3.calculateWeatherFactor(0.8), 0.001);
        assertEquals(0.1, PAC1Ex3.calculateWeatherFactor(0.85), 0.001); // Caso crítico
        assertEquals(0.1, PAC1Ex3.calculateWeatherFactor(1.0), 0.001);  // Caso crítico
    }

    @Test
    @Order(5)
    @DisplayName("Calcular produccion total por coordenadas y nubes")
    public void testCalculateTotalProduction() {
        // Coordenada inválida
        assertEquals(0.0, PAC1Ex3.calculateTotalProduction(-10, 0, 0.0), 0.01);
        assertEquals(0.0, PAC1Ex3.calculateTotalProduction(500, 499, 0.0), 0.01);

        // Caso normal: X=10, Y=10 (Sector [0,0], Mod 0 -> 0.65), Nubes 0.2 (Factor 0.8)
        // 1200 * 0.65 * 0.8 = 624.0
        assertEquals(624.0, PAC1Ex3.calculateTotalProduction(10, 10, 0.2), 0.01);

        // Caso nublado: X=225, Y=225 (Sector [4,4], Mod 3 -> 0.99), Nubes 0.9 (Factor 0.1)
        // 1200 * 0.99 * 0.1 = 118.8
        assertEquals(118.8, PAC1Ex3.calculateTotalProduction(225, 225, 0.9), 0.01);

        // Borde superior válido: X=499, Y=0 (Sector [0,9], Mod 0 -> 0.65), Nubes 0.0 (Factor 1.0)
        // 1200 * 0.65 * 1.0 = 780.0
        assertEquals(780.0, PAC1Ex3.calculateTotalProduction(499, 0, 0.0), 0.01);

        // Inicio de sector: X=50, Y=50 (Sector [1,1], Mod 1 -> 0.80), Nubes 0.5 (Factor 0.5)
        // 1200 * 0.8 * 0.5 = 480.0
        assertEquals(480.0, PAC1Ex3.calculateTotalProduction(50, 50, 0.5), 0.01);

        // Borde superior válido: X=499, Y=0 (Sector [0,9], Mod 0 -> 0.65), Nubes 0.0 (Factor 1.0)
        // 1200 * 0.65 * 1.0 = 780.0
        assertEquals(780.0, PAC1Ex3.calculateTotalProduction(499, 0, 0.0), 0.01);

        // Inicio de sector: X=50, Y=50 (Sector [1,1], Mod 1 -> 0.80), Nubes 0.5 (Factor 0.5)
        // 1200 * 0.8 * 0.5 = 480.0
        assertEquals(480.0, PAC1Ex3.calculateTotalProduction(50, 50, 0.5), 0.01);

        // Borde superior válido: X=499, Y=0 (Sector [0,9], Mod 0 -> 0.65), Nubes 0.0 (Factor 1.0)
        // 1200 * 0.65 * 1.0 = 780.0
        assertEquals(780.0, PAC1Ex3.calculateTotalProduction(499, 0, 0.0), 0.01);

        // Inicio de sector: X=50, Y=50 (Sector [1,1], Mod 1 -> 0.80), Nubes 0.5 (Factor 0.5)
        // 1200 * 0.8 * 0.5 = 480.0
        assertEquals(480.0, PAC1Ex3.calculateTotalProduction(50, 50, 0.5), 0.01);
    }
}
