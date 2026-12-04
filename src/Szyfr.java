public class Szyfr {
    public static String szyfrujCezarem2(String slowo , int klucz){
        String zaszyfrowana = "";
        klucz = klucz%26;
        for(int i = 0; i < slowo.length(); i++){
            char litera = slowo.charAt(i);
            int kod = (int)litera+klucz;
            if(kod>(int)'z'){
                kod = kod -26;
            }
            if(kod < (int)'a'){
                kod = kod + 26;
            }
            if(litera == ' '){
                zaszyfrowana = zaszyfrowana + " ";
            }
            else {
                zaszyfrowana = zaszyfrowana + (char) kod;
            }

        }
        return zaszyfrowana;
    }
    public static String szyfrujCezara(String slowo , int klucz){
        String zaszyfrowane = "";
        String alfabet = "abcdefghijklmnopqrstuvwxyz";
        klucz = klucz %26;
        String alfberPrzesunienty;
        if(klucz > 0){
            alfberPrzesunienty = alfabet.substring(klucz)+alfabet.substring(0 , klucz);
        }
        else{
            klucz = -klucz;
            alfberPrzesunienty = alfabet.substring(alfabet.length()-klucz)+alfabet.substring(0 , alfabet.length()-klucz);
        }
        for(int i = 0; i < slowo.length(); i++){
            char litera = slowo.charAt(i);
            if(litera == ' '){
                zaszyfrowane = zaszyfrowane + ' ';
            }
            else{
                int indeks = alfabet.indexOf(litera);
                zaszyfrowane = zaszyfrowane + alfberPrzesunienty.charAt(indeks);
            }

        }
        return zaszyfrowane;
    }
}
