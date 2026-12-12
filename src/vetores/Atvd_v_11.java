import java.util.Random;

public class Atvd_v_11 {
    public static final int TAM = 10;
    public static Random random = new Random(8);
    public static void main (String[] args) {
        int[] v = new int[TAM];

        preencherVetor(v);
        int qtdNegativos = buscarQtdNegativos(v);
        int somaPositivos = somarPositivos(v);
        imprimirArray(v);
        imprimirResultados(qtdNegativos, somaPositivos);

    }

    public static void preencherVetor(int[] v) {
        for (int i = 0; i < v.length; i += 1) {
            int min = -10;
            int max = 10;
            v[i] = random.nextInt(max - min + 1) + min;
        }
    }
    
    public static int buscarQtdNegativos(int[] v) {
        int qtdNegativos = 0;
        for (int i = 0; i < v.length; i += 1) {
            if (v[i] < 0) {
                qtdNegativos += 1;
                
            }
        }
        
        return qtdNegativos;
        
    }
    
    public static int somarPositivos(int[] v) {
        int somaPositivos = 0;
        for (int i = 0; i < v.length; i += 1) {
            if (v[i] > 0) {
                somaPositivos += v[i];
            }
        }
        
        return somaPositivos;
        
    }
    
    public static void imprimirArray (int [] v) {
        for (int i = 0; i < v.length; i += 1) {
            System.out.printf("%d, ", v[i]);
        }
        System.out.println(" ");
    }
    
    public static void imprimirResultados (int qtdNegativos, int somaPositivos) {
        System.out.printf("QUANTIDADE DE NÚMEROS NEGATIVOS: %d\n", qtdNegativos);
        System.out.printf("SOMA DOS NÚMEROS POSITIVOS: %d\n", somaPositivos);
        
    }
    


    
}
