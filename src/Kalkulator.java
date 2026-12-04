public class Kalkulator {
    public static int suma(int a , int b){
        return  a+b;
    }
    public static double podziel(int a , int b){
        return a/(double)b;
    }
    public static boolean czyPierwsza(int Liczba){
        if(Liczba == 1){
            return false;
        }
        int pierwiastek = (int)Math.sqrt(Liczba);
        for(int i = 2 ; i <= pierwiastek ; i++){
            if(Liczba % i == 0){
                return false;
            }
        }
        return true;
    }
}
