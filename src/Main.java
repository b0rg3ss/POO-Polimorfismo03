public class Main {
    public static void main(String[] args) {
        Funcionario f1 = new Desenvolvedor(2000.00);
        Funcionario f2 = new Suporte(2000.00);

        System.out.println(f1.calcularSalarioFinal());
        System.out.println(f2.calcularSalarioFinal());
    }
}
