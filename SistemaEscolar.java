import java.util.ArrayList;
import java.util.List;

public class SistemaEscolar {
    public static void main(string[] args) {
        scanner scanner = new scanner(system.in);
        double[] notas = new double[8];
        ("digite as 8 notas do aluno:");
        for (int i = 0; i < notas.length; i++) {
            print("nota " + (i + 1) + ": ");
            notas[i]
            bimestre1 =(notas [0] + notas [1]) / 2;
            bimestre2 =(notas [2] + notas [3]) / 2;
            bimestre3 =(notas [4] + notas [5]) / 2;
            bimestre4 =(notas [6] + notas [7]) / 2;
            semestre2 =(bimestre3 + bimestre4) / 2;
            mediaFinal =(semestre1 + semestre2) / 2;
        }
    }
}