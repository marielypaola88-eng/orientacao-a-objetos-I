public class Exemplo5 {
    public static void main(String args[]) {
        OperacoesMatematicas opMat = new OperacoesMatematicas();

        System.out.println("67 * 44 = "
             + opMat.multiplicar(67, 44));

        System.out.println("22 * 8 = "
          + opMat.multiplicar(22, 8));

        System.out.println("50 + 44 = "
             + opMat.somar(50, 44));

        System.out.println("88 - 54 = "
             + opMat.subtrair(88, 54));

        System.out.println("100 * 10 = "
             + opMat.dividir(100, 10));
    }
}
