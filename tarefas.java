import static java.lang.IO.*;

void main() {

    List<String> tarefas = new ArrayList<>();

    println("--- Cadastro de Tarefas ---");
    println("Digite 'fim' para encerrar o programa.\n");

    while (true) {
        String tarefa = readln("Digite uma tarefa: ");

        if (tarefa.trim().equalsIgnoreCase("fim")) {
            break;
        }

        tarefas.add(tarefa);

    }

    println("\nLista de tarefas final:");

    println(tarefas);
}
