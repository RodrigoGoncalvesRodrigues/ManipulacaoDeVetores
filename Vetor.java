package Semi;

import java.util.Arrays;

public class Vetor {
    private int tamanho;
    private Aluno[] alunos;


    public Vetor() {
        this.tamanho = 0;
        this.alunos = new Aluno[10];

    }
    public int tamanho() {
        return this.tamanho;
    }


    public void inserir(String aluno,int nota) {
        if(tamanho == alunos.length) {
            aumentarCapacidade();
        }
            this.alunos[tamanho] = new Aluno(aluno, nota);
            this.tamanho++;
    }

    public void listarAlunos(){
        if (tamanho > 0) {
            for (int i = 0; i < tamanho; i++){
                System.out.println(alunos[i]);;
            }
        }
        else {
            System.out.println("Nenhum aluno encontrado");
        }
    }
    public void aumentarCapacidade() {
        Aluno[] novoArray = new Aluno[alunos.length *2];
        for (int i = 0; i < alunos.length; i++) {
            novoArray[i] = alunos[i];

        }
        alunos = novoArray;
    }
    public void maiorNota(){
        if(tamanho > 0){
            int maiorNota = 0;
            for(int i = 0; i < tamanho; i++){
                if(alunos[i].nota > alunos[maiorNota].nota){
                    maiorNota = i;



                }

            }
            System.out.println("O aluno com maior Nota é :" +alunos[maiorNota]);
        }

    }
    public void menorNota(){
        if(tamanho > 0){
            int  menorNota = 0;
            for (int i =0; i < tamanho; i++){
                if(alunos[i].nota < alunos[menorNota].nota){
                    menorNota = i;
                }

            }
            System.out.println("O aluno/a com menor nota é : " + alunos[menorNota]);
        }
    }
    public void mediaNota(){
        int contador = 0;
        double media = 0;
        for (int i = 0; i < tamanho; i++){
            contador ++;
            media += alunos[i].nota;

        }
        double soma = media / contador;
        System.out.println(" A media de notas é: " + soma);
    }

    public boolean procurarAluno(String nome){
        for (int i = 0; i < tamanho; i++){
            if(nome.equals(alunos[i].nome)){
                System.out.println(alunos[i]);
                return true;
            }
        }
        System.out.println("Nenhum aluno encontrado");
        return false;


    }

    public void removerAluno(String nome){
        for (int i = 0; i < tamanho; i++){
            if(nome.equals(alunos[i].nome)){
                this.alunos[i] = alunos[tamanho -1];
                tamanho --;

            }
        }
        System.out.println("Aluno removido com sucesso");
    }

    public  void alunosRegistrados(){
        int contador = 0;
        for (int i =0; i< tamanho; i++){
            contador ++;


        }
        System.out.println("O total de Alunos registrados é: " + contador);
    }





}
