/**
 * Demo: Calculator sınıfının nasıl kullanıldığını gösterir.
 *
 * Bu dosya HAZIR verildi — değiştirmene gerek yok. Calculator.java'daki TODO'ları
 * tamamladıktan sonra bu programı çalıştır; metodlarının çalıştığını gör.
 * (Sabit değerlerle çalışır; konsoldan giriş istemez.)
 */
public class CalculatorApp {
    public static void main(String[] args) {
        Calculator calc = new Calculator();

        System.out.println("=== Basit Hesap Makinesi (Demo) ===\n");

        System.out.println("5 + 3  = " + calc.add(5, 3));
        System.out.println("10 - 4 = " + calc.subtract(10, 4));
        System.out.println("6 * 7  = " + calc.multiply(6, 7));
        System.out.println("8 / 2  = " + calc.divide(8, 2));

        System.out.println("\nSıfıra bölme denemesi:");
        calc.divide(5, 0); // "Sıfıra bölme yapılamaz!" yazar, geçmişe eklemez

        System.out.println("\n--- İşlem Geçmişi ---");
        calc.printHistory();
    }
}
