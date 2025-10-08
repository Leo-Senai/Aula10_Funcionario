package aula10Funcionario;

public class Jornada extends Funcionario {
	 private double salarioHora;
	    private int horasTrabalhadas;

	    public Jornada(long id, String nome, String telefone, int matricula, String endereco,
	                   double salarioHora, int horasTrabalhadas) {
	        super(id, nome, telefone, matricula, endereco);
	        this.salarioHora = salarioHora;
	        this.horasTrabalhadas = horasTrabalhadas;
	    }

	    public double getSalarioHora() { return salarioHora; }
	    public void setSalarioHora(double salarioHora) { this.salarioHora = salarioHora; }

	    public int getHorasTrabalhadas() { return horasTrabalhadas; }
	    public void setHorasTrabalhadas(int horasTrabalhadas) { this.horasTrabalhadas = horasTrabalhadas; }

	    public double calculaSalario() {
	        return salarioHora * horasTrabalhadas;
	    }
}
