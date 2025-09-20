package Polimorfismo;

public class Main {
    public static void main(String[] args) {

        Funcionario gerente = new Gerente();
        Funcionario subgerente = new Subgerente();

        gerente.setSalario(4500.0);
        subgerente.setSalario(2500.0);

        gerente.calcularBonus();
        subgerente.calcularBonus();

    }
}
