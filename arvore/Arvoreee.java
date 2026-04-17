import java.util.*;

public class Arvoreee {

    static class No {
        int valor;
        No esquerda, direita;

        No(int valor) {
            this.valor = valor;
        }
    }

    static class BST {
        No raiz;
        void inserir(int valor) {
            raiz = inserirRec(raiz, valor);
        }

        private No inserirRec(No no, int valor) {
            if (no == null) return new No(valor);
            if (valor < no.valor)       no.esquerda = inserirRec(no.esquerda, valor);
            else if (valor > no.valor)  no.direita  = inserirRec(no.direita,  valor);
            // duplicatas são ignoradas
            return no;
        }

        void remover(int valor) {
            raiz = removerRec(raiz, valor);
        }

        private No removerRec(No no, int valor) {
            if (no == null) return null;
            if (valor < no.valor) {
                no.esquerda = removerRec(no.esquerda, valor);
            } else if (valor > no.valor) {
                no.direita = removerRec(no.direita, valor);
            } else {
                // Nó encontrado
                if (no.esquerda == null) return no.direita;
                if (no.direita  == null) return no.esquerda;
                // Substitui pelo menor da subárvore direita (sucessor in-ordem)
                No min = minNo(no.direita);
                no.valor = min.valor;
                no.direita = removerRec(no.direita, min.valor);
            }
            return no;
        }

        private No minNo(No no) {
            while (no.esquerda != null) no = no.esquerda;
            return no;
        }

        List<Integer> preOrdem() {
            List<Integer> lista = new ArrayList<>();
            preOrdemRec(raiz, lista);
            return lista;
        }

        private void preOrdemRec(No no, List<Integer> lista) {
            if (no == null) return;
            lista.add(no.valor);
            preOrdemRec(no.esquerda, lista);
            preOrdemRec(no.direita,  lista);
        }

        List<Integer> inOrdem() {
            List<Integer> lista = new ArrayList<>();
            inOrdemRec(raiz, lista);
            return lista;
        }

        private void inOrdemRec(No no, List<Integer> lista) {
            if (no == null) return;
            inOrdemRec(no.esquerda, lista);
            lista.add(no.valor);
            inOrdemRec(no.direita,  lista);
        }

        /** Pós-ordem: esquerda → direita → raiz */
        List<Integer> posOrdem() {
            List<Integer> lista = new ArrayList<>();
            posOrdemRec(raiz, lista);
            return lista;
        }

        private void posOrdemRec(No no, List<Integer> lista) {
            if (no == null) return;
            posOrdemRec(no.esquerda, lista);
            posOrdemRec(no.direita,  lista);
            lista.add(no.valor);
        }

        List<Integer> emNivel() {
            List<Integer> lista = new ArrayList<>();
            if (raiz == null) return lista;
            Queue<No> fila = new LinkedList<>();
            fila.add(raiz);
            while (!fila.isEmpty()) {
                No atual = fila.poll();
                lista.add(atual.valor);
                if (atual.esquerda != null) fila.add(atual.esquerda);
                if (atual.direita  != null) fila.add(atual.direita);
            }
            return lista;
        }
    }

    static void imprimirPercursos(BST arvore) {
        System.out.println("  1) Pré-ordem  : " + arvore.preOrdem());
        System.out.println("  2) In-ordem   : " + arvore.inOrdem());
        System.out.println("  3) Pós-ordem  : " + arvore.posOrdem());
        System.out.println("  4) Em nível   : " + arvore.emNivel());
    }

    static void separador(String titulo) {
        System.out.println("\n" + "═".repeat(55));
        System.out.println("  " + titulo);
        System.out.println("═".repeat(55));
    }

    public static void main(String[] args) {
        Random random = new Random();

        List<Integer> pool = new ArrayList<>();
        for (int i = 0; i <= 100; i++) pool.add(i);
        Collections.shuffle(pool, random);
        List<Integer> sorteados = pool.subList(0, 20);

        separador("SORTEIO");
        System.out.println("  Números sorteados (ordem de inserção):");
        System.out.println("  " + sorteados);

        BST arvore = new BST();
        for (int n : sorteados) arvore.inserir(n);

        separador("PERCURSOS — ÁRVORE COMPLETA (20 nós)");
        imprimirPercursos(arvore);

        List<Integer> disponiveis = new ArrayList<>(sorteados);
        Collections.shuffle(disponiveis, random);
        List<Integer> removidos = disponiveis.subList(0, 5);

        separador("REMOÇÃO DE 5 ELEMENTOS");
        System.out.println("  Elementos removidos: " + removidos);

        for (int n : removidos) arvore.remover(n);

        separador("PERCURSOS — APÓS REMOÇÃO (15 nós)");
        imprimirPercursos(arvore);

        System.out.println("\n" + "═".repeat(55) + "\n");
    }
}