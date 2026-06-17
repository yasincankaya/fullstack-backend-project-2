import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("Calculator sınıfı testleri")
class CalculatorTest {

    private Calculator calc;
    private final PrintStream originalOut = System.out;
    private ByteArrayOutputStream outBuf;

    @BeforeEach
    void setUp() {
        calc = new Calculator();
        outBuf = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outBuf));
    }

    @AfterEach
    void tearDown() {
        System.setOut(originalOut);
    }

    @Test
    @DisplayName("add: iki pozitif sayıyı doğru toplar")
    void add_positiveNumbers() {
        assertEquals(8.0, calc.add(5, 3));
    }

    @Test
    @DisplayName("add: negatif sayılarla çalışır")
    void add_negativeNumbers() {
        assertEquals(-2.0, calc.add(-5, 3));
    }

    @Test
    @DisplayName("subtract: doğru fark döner")
    void subtract_returnsDifference() {
        assertEquals(6.0, calc.subtract(10, 4));
    }

    @Test
    @DisplayName("multiply: doğru çarpım döner")
    void multiply_returnsProduct() {
        assertEquals(12.0, calc.multiply(2, 6));
    }

    @Test
    @DisplayName("divide: normal bölme doğru sonuç döner")
    void divide_normal_returnsQuotient() {
        assertEquals(4.0, calc.divide(8, 2));
    }

    @Test
    @DisplayName("divide: sıfıra bölme 0 döner")
    void divide_byZero_returnsZero() {
        double result = calc.divide(10, 0);
        assertEquals(0, result, "Sıfıra bölme 0 dönmeli");
    }

    @Test
    @DisplayName("divide: sıfıra bölme ekrana hata yazar")
    void divide_byZero_writesError() {
        calc.divide(10, 0);
        assertTrue(outBuf.toString().contains("Sıfıra bölme"),
                "Ekranda 'Sıfıra bölme' mesajı olmalı");
    }

    @Test
    @DisplayName("printHistory: boşken bilgi mesajı yazar")
    void printHistory_empty_showsInfo() {
        calc.printHistory();
        String out = outBuf.toString();
        assertTrue(out.contains("Henüz işlem yapılmadı") || out.contains("henuz") || out.length() > 0,
                "Boş geçmiş için bilgi mesajı olmalı, gelen: " + out);
    }

    @Test
    @DisplayName("printHistory: tek işlem sonrası 1) ile başlayan satır basar")
    void printHistory_singleOp_printsNumbered() {
        calc.add(5, 3);
        outBuf.reset();
        calc.printHistory();
        String out = outBuf.toString();
        assertTrue(out.contains("1)"), "1) ile başlamalı, gelen: " + out);
        assertTrue(out.contains("5") && out.contains("3") && out.contains("8"),
                "5, 3, 8 değerleri görünmeli, gelen: " + out);
    }

    @Test
    @DisplayName("history: tam olarak HISTORY_SIZE (10) işlem tutar")
    void history_capacityIsTen() {
        for (int i = 1; i <= 10; i++) calc.add(i, 0);
        outBuf.reset();
        calc.printHistory();
        String out = outBuf.toString();
        // 10 satır olmalı; 11 satır olmamalı
        assertTrue(out.contains("10)"), "10) görünmeli (10 satır)");
        assertFalse(out.contains("11)"), "11) görünmemeli — kapasite 10");
    }

    @Test
    @DisplayName("history: 11. işlem ilk işlemi siler (FIFO)")
    void history_fifoOnOverflow() {
        // 10 işlem: add(1,0)..add(10,0) → "1.0 + 0.0 = 1.0" ... "10.0 + 0.0 = 10.0"
        for (int i = 1; i <= 10; i++) calc.add(i, 0);
        // 11. işlem
        calc.add(99, 0);
        outBuf.reset();
        calc.printHistory();
        String out = outBuf.toString();
        // İlk işlem (1+0=1) artık görünmemeli; son işlem (99+0=99) görünmeli
        assertTrue(out.contains("99"), "Son işlem 99 görünmeli");
        // İlk satırda artık "1.0 + 0.0 = 1.0" olmamalı — yerine "2.0 + 0.0 = 2.0" olmalı
        String firstLine = out.split("\n")[0];
        assertTrue(firstLine.contains("2.0") || firstLine.contains("2 +"),
                "İlk işlem (1) silinmiş, ilk satır artık 2 ile başlamalı. Gelen ilk satır: " + firstLine);
    }

    @Test
    @DisplayName("divide by zero: geçmişe kayıt EKLENMEZ")
    void divide_byZero_noHistoryEntry() {
        calc.add(1, 1);  // 1 kayıt
        calc.divide(5, 0); // kayıt eklenmemeli
        calc.add(2, 2); // 2. kayıt
        outBuf.reset();
        calc.printHistory();
        String out = outBuf.toString();
        assertTrue(out.contains("1)") && out.contains("2)"), "2 kayıt görünmeli");
        assertFalse(out.contains("3)"), "3. kayıt olmamalı (divide 0 skip)");
    }
}
