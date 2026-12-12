import java.util.Random;

public class Atvd_v_12 {
    public static final int TAM = 5;
    public static Random random = new Random(8);
    public static void main (String[] args) {
        double[] v = new double[TAM];

        preencherVetor(v);
        double maior = acharMaior(v);
        double menor = acharMenor(v);
        double media = calcularMedia(v);
        imprimirResultados(v, maior, menor, media);

    }

    public static void preencherVetor(double[] v) {
        for (int i = 0; i < v.length; i += 1) {
            double min = -10;
            double max = 10;
            v[i] = random.nextDouble(max - min) + min;
        }
    }
    
    public static double acharMaior (double[] v) {
        double maior = v[0];
        for (int i = 1; i < v.length; i += 1) {
            if (maior < v[i]) {
                maior = v[i];
            }
        }
        return maior;
    }
    
    public static double acharMenor (double[] v) {
        double menor = v[0];
        for (int i = 1; i < v.length; i += 1) {
            if (menor > v[i]) {
                menor = v[i];
            }
        }
        return menor;
    }
    
    public static double calcularMedia (double[] v) {
        double soma = 0;
        
        for (int i = 0; i < v.length; i += 1) {
            soma += v[i];
        }
        double media = (soma/v.length);
        
        return media;
    }
    
    public static void imprimirResultados (double [] v, double maior, double menor, double media) {
        System.out.print("ARRAY: ");
        for (int i = 0; i < v.length; i += 1) {
            System.out.printf("%.2f", v[i]);
            if (i < v.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println(" ");
        
        System.out.printf("MAIOR: %.2f\n", maior);
        System.out.printf("MENOR: %.2f\n", menor);
        System.out.printf("MEDIA: %.2f\n", media);
    }
    

    

    
}