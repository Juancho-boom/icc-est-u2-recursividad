public class App {
    public static void main(String[] args) throws Exception {
        runEjemplo1();
        runEjemplo2();
    }

    /**
     * Contar los digitos
     * Vamos a llamar a un metodo recursivo
     * contarDigitos(num)
     * 
     * 7351 -> 4
     */

    private static void runEjemplo2() {
       int num = 99999951;
        int res = contarDigitos(num);
        
        System.out.println("La cantidad de digitos es " +num + " es "+ res);
        
    }

    private static int contarDigitos(int num) {
        if (num >=0 && num < 10) {
            return 1;
        }else{
            return 1 + contarDigitos(num/10);
        }
    }

    /**
     * Suma de enteros consecutivos
     * 
     * Vamos a llamar a un metodo recursivo
     * sumaEnteros(num)
     * 
     * 5-> 5+4+3+2+1 = 15
     */
    private static void runEjemplo1() {
        int num = 5;
        int res = sumaEnteros(num);
        
        System.out.println("La suma de enteros del numero " +num + " es "+ res);
        
    }

    private static int sumaEnteros(int num) {
        if (num ==1) 
            return 1;
        // int res = num +sumaEnteros(num-1);
        // System.out.println(res);
        return num + sumaEnteros(num -1);
    }
}
