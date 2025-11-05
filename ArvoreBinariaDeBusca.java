package ap2RA;
public class ArvoreBinariaDeBusca {
    No raiz;
    Integer ultimoInserido = null;
    void inserir(int valor) {
        if (ultimoInserido != null && ultimoInserido.equals(valor)) {
            return;
        }
        raiz = inserirRec(raiz, valor);
        ultimoInserido = valor;
    }
    No inserirRec(No atual, int valor) {
        if (atual == null) {
            return new No(valor);
        }
        if (valor < atual.valor) {
            atual.esquerda = inserirRec(atual.esquerda, valor);
        } else {
            atual.direita = inserirRec(atual.direita, valor);
        }
        return atual;
    }
    void mostrarEmOrdem(No atual) {
        if (atual != null) {
            mostrarEmOrdem(atual.esquerda);
            System.out.print(atual.valor + " ");
            mostrarEmOrdem(atual.direita);
        }
    }
    public static void main(String[] args) {
        ArvoreBinariaDeBusca arv = new ArvoreBinariaDeBusca();
        int[] ra = {2, 4, 0, 4, 0, 1, 9};
        for (int n : ra) {
            arv.inserir(n);
        }
        System.out.println("Percurso em ordem:");
        arv.mostrarEmOrdem(arv.raiz);
    }
}