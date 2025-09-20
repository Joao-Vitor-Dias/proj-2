package Polimorfismo;

public class Funcionario {

    private double salario;

    public void calcularBonus(){

        double bonus = 0.1;

        double salarioTotal = this.salario + this.salario * bonus;

        System.out.printf("Valor do bonus foi de: %.2f e o salario total foi de : %.2f \n",bonus, salarioTotal);


    }

    public double getSalario() {
        return salario;
    }

    public void setSalario(double salario){

        this.salario = salario;

    }
}
