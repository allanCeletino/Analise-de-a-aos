package modell;

public class Imposto {

    public double calcularIOF(double lucro, int dias) {

        if (dias < 30) {
            return lucro * 0.01;
        }

        return 0;
    }

    public double impostoRenda(double lucro) {

        if (lucro > 0) {
            return lucro * 0.15;
        }

        return 0;
    }
}