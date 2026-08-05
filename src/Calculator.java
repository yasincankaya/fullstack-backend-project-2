/**
 * Hesap makinesi işlemlerini yürüten sınıf.
 * Dört temel aritmetik işlemi destekler ve son 10 işlemi geçmişte tutar.
 */
public class Calculator {

    // -------------------------------------------------------------------------
    // Sabit ve instance alanlar
    // -------------------------------------------------------------------------

    /** Tutulacak maksimum geçmiş kaydı sayısı. */
    private static int HISTORY_SIZE = 10;

    /** Son işlemleri tutan sabit boyutlu dizi. */
    private String[] history = new String[HISTORY_SIZE];

    /** Geçmişe eklenmiş kayıt sayısı (maksimum HISTORY_SIZE). */
    private int historyCount = 0;

    // -------------------------------------------------------------------------
    // Public aritmetik metodlar
    // -------------------------------------------------------------------------

    /**
     * İki sayıyı toplar ve sonucu geçmişe ekler.
     *
     * @param a Birinci sayı
     * @param b İkinci sayı
     * @return Toplam
     */
    public double add(double a, double b) {
        double result = a + b;
        addHistory(a + " + " + b + " = " + result);
        return result;
    }

    /**
     * Birinci sayıdan ikinciyi çıkarır ve sonucu geçmişe ekler.
     *
     * @param a Birinci sayı
     * @param b İkinci sayı
     * @return Fark
     */
    public double subtract(double a, double b) {
        double result = a - b;
        addHistory(a + " - " + b + " = " + result);
        return result;
    }

    /**
     * İki sayıyı çarpar ve sonucu geçmişe ekler.
     *
     * @param a Birinci sayı
     * @param b İkinci sayı
     * @return Çarpım
     */
    public double multiply(double a, double b) {
        double result = a * b;
        addHistory(a + " * " + b + " = " + result);
        return result;
    }

    /**
     * Birinci sayıyı ikinciye böler ve sonucu geçmişe ekler.
     * Sıfıra bölme durumunda hata mesajı yazar ve 0 döndürür;
     * bu durumda geçmişe kayıt EKLENMEMELİDİR.
     *
     * @param a Bölünen
     * @param b Bölen
     * @return Bölüm, ya da b == 0 ise 0
     */
    public double divide(double a, double b) {
        if (b == 0) {
            System.out.println("Sıfıra bölme yapılamaz!");
            return 0;
        }
        double result = a / b;
        addHistory(a + " / " + b + " = " + result);
        return result;
    }

    // -------------------------------------------------------------------------
    // Geçmiş metodları
    // -------------------------------------------------------------------------

    /**
     * Geçmişe yeni bir kayıt ekler.
     * Dizi doluysa FIFO mantığıyla en eski kaydı siler ve sona ekler.
     *
     * @param entry Eklenecek kayıt dizesi (örn: "3.0 + 4.0 = 7.0")
     */
    private void addHistory(String entry) {
        if (historyCount < HISTORY_SIZE) {
            history[historyCount] = entry;
            historyCount++;
        } else {
            for (int i = 1; i < history.length; i++) {
                history[i - 1] = history[i];
            }
            history[HISTORY_SIZE - 1] = entry;
        }
    }

    /**
     * Geçmiş işlemleri konsola numaralı biçimde yazdırır.
     * Geçmiş boşsa bilgi mesajı yazar.
     */
    public void printHistory() {
        if (historyCount == 0) {
            System.out.println("Henüz işlem yapılmadı.");
            return;
        }
        for (int i = 0; i < historyCount; i++) {
            System.out.println((i + 1) + ") " + history[i]);
        }
    }
}