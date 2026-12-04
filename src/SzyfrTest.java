import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SzyfrTest {
    @Test
    void szyfrujCezara2PusteSlowo() {
        Assertions.assertEquals("" , Szyfr.szyfrujCezarem2("" , 234));
    }
    @Test
    void szyfrujCezara2DanePodstawowe() {
        Assertions.assertEquals("def" , Szyfr.szyfrujCezarem2("abc" , 3));
    }
    @Test
    void szyfrujCezara2Zawijanie() {
        Assertions.assertEquals("abc" , Szyfr.szyfrujCezarem2("xyz" , 3));
    }
    @Test
    void szyfrujCezara2Odszyfrowywanie() {
        Assertions.assertEquals("abc" , Szyfr.szyfrujCezarem2("def" , -3));
    }
    @Test
    void szyfrujCezara2KluczWiekszyOdSzyfrowania() {
        Assertions.assertEquals("def" , Szyfr.szyfrujCezarem2("abc" , 29));
    }
    @Test
    void szyfrujCezara2SpacjewTekscie() {
        Assertions.assertEquals("cd ef" , Szyfr.szyfrujCezarem2("ab cd" , 2));
    }
}