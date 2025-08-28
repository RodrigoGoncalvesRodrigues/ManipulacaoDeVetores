package Semi;

public class Main {
    public static void main(String[] args) {
        Vetor nomes = new Vetor();
        nomes.inserir("Kimberly",40);
        nomes.inserir("Rodrigo",20);
        nomes.inserir("Filipe",30);
        nomes.inserir("Sabrina",88);
        nomes.inserir("Gabriel",5);
        nomes.inserir("Jessica",1);
        nomes.inserir("Beatriz",90);
        nomes.inserir("Higor",20);
        nomes.inserir("Abby",63);
        nomes.inserir("Ellie",70);
        nomes.inserir("Michelle",90);

        nomes.listarAlunos();
//        nomes.maiorNota();
//        nomes.menorNota();
//        nomes.mediaNota();
//        nomes.procurarAluno("Filipe");
//        nomes.removerAluno("Rodrigo");
//        nomes.listarAlunos();
//        nomes.alunosRegistrados();
    }
}
