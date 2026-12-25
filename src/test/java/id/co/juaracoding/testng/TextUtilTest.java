package id.co.juaracoding.testng;

import id.co.juaracoding.util.TextUtil;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;

import java.time.LocalDateTime;

public class TextUtilTest {
    @BeforeClass
    public void siapkanSekaliUntukSeluruhKelas() {
        System.out.println("\n[@BeforeClass] dijalankan SEKALI sebelum semua @Test di kelas ini\n");
    }

    // @BeforeMethod Jalan sebelum SETIAP @Test: objek baru, supaya tiap test mulai
    // dari keadaan bersih
    @BeforeMethod
    public void setUp() {
        System.out.println("=== Mulai test pada " + LocalDateTime.now() + " ===");
    }

    @Test
    public void p_palindrome() {
        System.out.println("positif test palindrome");
        // TextUtil.isPalindrome("racecar");
        boolean hasil = TextUtil.isPalindrome("katak");
        Assert.assertTrue(hasil, "kata 'katak' adalah palindrome");
        // System.out.println("Hasil test positif palindrome: " + hasil);
    }

    @Test
    public void n_palindrome() {
        System.out.println("negatif test palindrome, muncul error");
        boolean hasil = TextUtil.isPalindrome("null");
        Assert.assertTrue(hasil, "inputan tidak boleh 'null'");
    }

    @Test
    public void p_countvowels() {
        System.out.println("positif test countvowels");
        int hasil = TextUtil.countVowels("ayam bakar");
        Assert.assertEquals(hasil, 4, "jumlah huruf vokal pada 'ayam bakar' seharusnya 4");
    }

    // Jalan sesudah SETIAP @Test: membuang objek yang tadi dipakai
    @AfterMethod
    public void tearDown() {
        System.out.println("=== Selesai test ===\n");
    }

    @AfterClass
    public void bersihkanSekaliUntukSeluruhKelas() {
        System.out.println("[@AfterClass] dijalankan SEKALI setelah semua @Test di kelas ini");
    }
}
