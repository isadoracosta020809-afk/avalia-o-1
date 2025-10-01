import java.util.Scanner;

public class SistemaEscolar {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        double[] notas = new double[8]; // 8 notas anuais

        // Entrada das 8 notas
        System.out.println("Digite as 8 notas do aluno:");
        for (int i = 0; i < notas.length; i++) {
            System.out.print("Nota " + (i+1) + ": ");
            notas[i] = sc.nextDouble();
        }

        // Cálculo das médias bimestrais (4 bimestres com 2 notas cada)
        double[] mediasBimestrais = new double[4];
        for (int i = 0; i < 4; i++) {
            mediasBimestrais[i] = (notas[i*2] + notas[i*2 + 1]) / 2;
        }

        // Cálculo das médias semestrais (2 semestres com 2 bimestres cada)
        double[] mediasSemestrais = new double[2];
        mediasSemestrais[0] = (mediasBimestrais[0] + mediasBimestrais[1]) / 2;
        mediasSemestrais[1] = (mediasBimestrais[2] + mediasBimestrais[3]) / 2;

        // Cálculo da média final
        double mediaFinal = (mediasSemestrais[0] + mediasSemestrais[1]) / 2;

        // Saída formatada
        System.out.println("\n=== RESULTADOS ===");
        for (int i = 0; i < mediasBimestrais.length; i++) {
            System.out.printf("Média do %dº Bimestre: %.2f\n", (i+1), mediasBimestrais[i]);
        }
        System.out.printf("\nMédia do 1º Semestre: %.2f\n", mediasSemestrais[0]);
        System.out.printf("Média do 2º Semestre: %.2f\n", mediasSemestrais[1]);
        System.out.printf("\nMÉDIA FINAL: %.2f\n", mediaFinal);

        sc.close();
    }
}
