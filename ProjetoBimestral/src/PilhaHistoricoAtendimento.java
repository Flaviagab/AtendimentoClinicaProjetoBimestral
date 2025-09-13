import java.util.Stack;

public class PilhaHistoricoAtendimento {

    private Stack<Paciente> historico;

    public PilhaHistoricoAtendimento(){
        this.historico = new Stack<>();
    }

    public void adicionarAoHistorico(Paciente p){
        historico.push(p);
        System.out.println("Paciente " + p.getNome() + " adicionado ao histórico.");
    }

    public Paciente verUltimoAtendimento(){
        if (historico.isEmpty()){
            return null;
        }
        return historico.peek();
    }

    public void mostrarHistorico(){
        if (historico.isEmpty()){
            System.out.println("Histórico vazio");
            return;
        }

        for (int i = historico.size() - 1; i >= 0; i --){
            System.out.println((historico.size() - i) + ". " + historico.get(i).exibirInfo());
        }
    }

}
