import java.util.LinkedList;

public class FilaDeAtendimento {
    private LinkedList<Paciente> fila;

    public FilaDeAtendimento(){
        this.fila = new LinkedList<>();
    }

    public void adicionarPaciente(Paciente p){
        fila.addLast(p);
    }

    public Paciente atenderPaciente(){
        if (fila.isEmpty()){
            return null;
        }
        return fila.removeFirst();
    }

    public boolean estaVazia(){
        return fila.isEmpty();
    }

    public void mostrarFila(){
        if (fila.isEmpty()){
            System.out.println("Fila de atendimento vazia.");
            return;
        }

        for (int i = 0; i < fila.size(); i++){
            System.out.println((i + 1) + ". " + fila.get(i).exibirInfo());
        }
    }
}
