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
        // TODO 1: Toplamı hesapla (double result = a + b).
        // TODO 2: addHistory ile "a + b = result" biçiminde kaydı geçmişe ekle.
        // TODO 3: result'u döndür.
        return 0; // TODO: bu satırı güncelle
    }

    /**
     * Birinci sayıdan ikinciyi çıkarır ve sonucu geçmişe ekler.
     *
     * @param a Birinci sayı
     * @param b İkinci sayı
     * @return Fark
     */
    public double subtract(double a, double b) {
        // TODO 4: Farkı hesapla (double result = a - b).
        // TODO 5: addHistory ile "a - b = result" biçiminde kaydı geçmişe ekle.
        // TODO 6: result'u döndür.
        return 0; // TODO: bu satırı güncelle
    }

    /**
     * İki sayıyı çarpar ve sonucu geçmişe ekler.
     *
     * @param a Birinci sayı
     * @param b İkinci sayı
     * @return Çarpım
     */
    public double multiply(double a, double b) {
        // TODO 7: Çarpımı hesapla (double result = a * b).
        // TODO 8: addHistory ile "a * b = result" biçiminde kaydı geçmişe ekle.
        // TODO 9: result'u döndür.
        return 0; // TODO: bu satırı güncelle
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
        // TODO 10: b == 0 ise System.out.println ile "Sıfıra bölme yapılamaz!" yaz
        //          ve 0 döndür. (addHistory ÇAĞIRMA.)
        // TODO 11: Bölümü hesapla (double result = a / b).
        // TODO 12: addHistory ile "a / b = result" biçiminde kaydı geçmişe ekle.
        // TODO 13: result'u döndür.
        return 0; // TODO: bu satırı güncelle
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
        // TODO 14: historyCount < HISTORY_SIZE ise:
        //          history[historyCount] = entry yap ve historyCount'u 1 artır.
        // TODO 15: Dizi doluysa (historyCount >= HISTORY_SIZE) FIFO kaydırma yap:
        //          for (int i = 1; i < history.length; i++) history[i - 1] = history[i];
        //          Ardından history[HISTORY_SIZE - 1] = entry ata.
        //          historyCount zaten HISTORY_SIZE olduğu için değiştirme.
    }

    /**
     * Geçmiş işlemleri konsola numaralı biçimde yazdırır.
     * Geçmiş boşsa bilgi mesajı yazar.
     */
    public void printHistory() {
        // TODO 16: historyCount == 0 ise "Henüz işlem yapılmadı." yaz ve metoddan çık.
        // TODO 17: 0'dan historyCount'a kadar döngü kur.
        //          Her kaydı "(i+1). history[i]" biçiminde System.out.println ile yazdır.
    }
}
