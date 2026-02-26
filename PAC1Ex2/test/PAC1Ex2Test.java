import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.junit.jupiter.api.Assertions.*;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class PAC1Ex2Test {

    private ByteArrayOutputStream outContent;
    private final PrintStream originalOut = System.out;

    @BeforeEach
    public void setUpStreams() {
        outContent = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outContent));
    }

    @AfterEach
    public void restoreStreams() {
        System.setOut(originalOut);
    }

    @Test
    @Order(1)
    @DisplayName("Validar rango de followers")
    public void testIsValidFollowerCount() {
        // Rango válido: [1.000, 10.000.000]
        Assertions.assertFalse(PAC1Ex2.isValidFollowerCount(0));
        assertFalse(PAC1Ex2.isValidFollowerCount(999));
        assertFalse(PAC1Ex2.isValidFollowerCount(-100));
        assertFalse(PAC1Ex2.isValidFollowerCount(10000001));
        assertFalse(PAC1Ex2.isValidFollowerCount(1));
        assertTrue(PAC1Ex2.isValidFollowerCount(1000));
        assertTrue(PAC1Ex2.isValidFollowerCount(50000));
        assertTrue(PAC1Ex2.isValidFollowerCount(10000000));
        assertTrue(PAC1Ex2.isValidFollowerCount(10000000));
    }

    @Test
    @Order(2)
    @DisplayName("Validar plataformas permitidas")
    public void testIsValidPlatform() {
        // IDs válidos: 1, 2, 3, 4
        assertFalse(PAC1Ex2.isValidPlatform(0));
        assertFalse(PAC1Ex2.isValidPlatform(5));
        assertFalse(PAC1Ex2.isValidPlatform(-1));
        assertFalse(PAC1Ex2.isValidPlatform(99));

        assertTrue(PAC1Ex2.isValidPlatform(1));
        assertTrue(PAC1Ex2.isValidPlatform(2));
        assertTrue(PAC1Ex2.isValidPlatform(3));
        assertTrue(PAC1Ex2.isValidPlatform(4));
        assertTrue(PAC1Ex2.isValidPlatform(4));
    }

    @Test
    @Order(3)
    @DisplayName("Obtener multiplicador viral por plataforma")
    public void testGetViralMultiplier() {
        assertEquals(1.0, PAC1Ex2.getViralMultiplier(1)); // Twitter
        assertEquals(1.3, PAC1Ex2.getViralMultiplier(2)); // Instagram
        assertEquals(2.5, PAC1Ex2.getViralMultiplier(3)); // TikTok
        assertEquals(3.0, PAC1Ex2.getViralMultiplier(4)); // YouTube
        assertEquals(0.0, PAC1Ex2.getViralMultiplier(0));
        assertEquals(0.0, PAC1Ex2.getViralMultiplier(5));
    }

    @Test
    @Order(4)
    @DisplayName("Calcular alcance por followers y plataforma")
    public void testCalculateReach() {
        // Fórmula: 500 + (Followers * 0.05 * Multiplier)

        // Caso 1: 2000 followers, Twitter (x1.0) -> 500 + (100) = 600.0
        assertEquals(600.0, PAC1Ex2.calculateReach(2000, 1));

        // Caso 2: 10000 followers, Instagram (x1.3) -> 500 + (500 * 1.3) = 500 + 650 = 1150.0
        assertEquals(1150.0, PAC1Ex2.calculateReach(10000, 2));

        // Caso 3: 5000 followers, TikTok (x2.5) -> 500 + (250 * 2.5) = 500 + 625 = 1125.0
        assertEquals(1125.0, PAC1Ex2.calculateReach(5000, 3));

        // Caso 4: 1000 followers, YouTube (x3.0) -> 500 + (50 * 3.0) = 500 + 150 = 650.0
        assertEquals(650.0, PAC1Ex2.calculateReach(1000, 4));

        // Caso 5: Plataforma inválida -> multiplicador 0.0, solo base
        assertEquals(500.0, PAC1Ex2.calculateReach(2500, 0));
    }

    @Test
    @Order(5)
    @DisplayName("Predecir alcance total de campaña")
    public void testPredictCampaignTotal() {
        // Caso 1: Todo válido
        // 2000 followers en Twitter (600) y TikTok (500 + (2000*0.05*2.5) = 750) = Total 1350
        PAC1Ex2.predictCampaignTotal(2000, new int[]{1, 3});
        assertEquals("Estimated campaign reach: 1350 views across 2 valid posts." + System.lineSeparator(), outContent.toString());

        outContent.reset();

        // Caso 2: Plataformas inválidas mezcladas
        // 10000 followers en Instagram (1150) + ID invalido (99)
        PAC1Ex2.predictCampaignTotal(10000, new int[]{2, 99});
        assertEquals("Estimated campaign reach: 1150 views across 1 valid posts." + System.lineSeparator() +
                "[WARNING] 1 invalid platforms detected." + System.lineSeparator(), outContent.toString());

        outContent.reset();

        // Caso 3: Múltiples válidos y múltiples inválidos
        // 1000 followers en:
        // YouTube (650)
        // Twitter (550) -> 500 + (1000*0.05*1.0)
        // Total = 1200
        // Invalidos: 0, 5, -1 (Total 3)
        PAC1Ex2.predictCampaignTotal(1000, new int[]{4, 0, 1, 5, -1});
        assertEquals("Estimated campaign reach: 1200 views across 2 valid posts." + System.lineSeparator() +
                "[WARNING] 3 invalid platforms detected." + System.lineSeparator(), outContent.toString());

        outContent.reset();

        // Caso 4: Solo inválidos
        PAC1Ex2.predictCampaignTotal(5000, new int[]{8, 9, 10});
        assertEquals("Estimated campaign reach: 0 views across 0 valid posts." + System.lineSeparator() +
                "[WARNING] 3 invalid platforms detected." + System.lineSeparator(), outContent.toString());

        outContent.reset();

        // Caso 5: Sin plataformas (array vacío)
        PAC1Ex2.predictCampaignTotal(1000, new int[]{});
        assertEquals("Estimated campaign reach: 0 views across 0 valid posts." + System.lineSeparator(), outContent.toString());
    }
}
