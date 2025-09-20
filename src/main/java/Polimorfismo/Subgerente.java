package Polimorfismo;

public class Subgerente extends Funcionario {

    @Override
    public void calcularBonus(){

        double bonus = 0.3;
        double salarioTotal = super.getSalario() + (super.getSalario() * bonus);

        System.out.printf("Valor do bonus foi de: %.2f e o salario total foi de : %.2f \n", bonus, salarioTotal);
    }

}
