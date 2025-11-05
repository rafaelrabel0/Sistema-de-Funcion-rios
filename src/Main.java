import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        List<Funcionario> funcionarios = new ArrayList<>();

        funcionarios.add(new Gerente("Ana Silva", "G123", 8000.00, 2500.00));
        funcionarios.add(new Desenvolvedor("Bruno Costa", "D456", 6000.00, 5, "Java"));
        funcionarios.add(new Estagiario("Carlos Dias", "E789", 1200.00));
        funcionarios.add(new Desenvolvedor("Daniela Lima", "D457", 5000.00, 2, "Python"));

        System.out.println("--- Folha de Pagamento e Tarefas (Polimorfismo) ---");

        for (Funcionario f : funcionarios) {
            System.out.println("\nFuncionário: " + f.getNome());
            f.realizarTarefa();
            double salario = f.calcularSalario();
            System.out.printf("Salário a receber: R$ %.2f\n", salario);
            System.out.println("----------------------------------------------");
        }
    }
}