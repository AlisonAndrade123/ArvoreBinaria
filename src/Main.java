public class Main {

    public static void main(String[] args) {
        Arvore minhaArvore = new Arvore();

        System.out.println("--- Inserindo Elementos ---");
        minhaArvore.inserir(50);
        minhaArvore.inserir(30);
        minhaArvore.inserir(70);
        minhaArvore.inserir(20);
        minhaArvore.inserir(40);
        minhaArvore.inserir(60);
        minhaArvore.inserir(80);
        minhaArvore.inserir(30);

        System.out.println("\n--- Percursos Iniciais ---");
        minhaArvore.percorrerEmOrdem();
        minhaArvore.percorrerPreOrdem();
        minhaArvore.percorrerPosOrdem();
        System.out.println("--------------------------\n");

        System.out.println("--- Teste de Busca ---");
        System.out.println("Buscando 40: " + minhaArvore.buscar(40));
        System.out.println("Buscando 90: " + minhaArvore.buscar(90));
        System.out.println("----------------------\n");

        System.out.println("--- Teste de Remoção ---");

        System.out.println("Removendo 20 (folha)...");
        minhaArvore.remover(20);
        minhaArvore.percorrerEmOrdem();
        System.out.println("Buscando 20: " + minhaArvore.buscar(20));

        System.out.println("\nRemovendo 70 (com 2 filhos)...");
        minhaArvore.remover(70);
        minhaArvore.percorrerEmOrdem();
        System.out.println("Buscando 70: " + minhaArvore.buscar(70));

        System.out.println("\nRemovendo 30 (com 1 filho)...");
        minhaArvore.remover(30);
        minhaArvore.percorrerEmOrdem();
        System.out.println("Buscando 30: " + minhaArvore.buscar(30));

        System.out.println("\nRemovendo 50 (raiz, com 2 filhos)...");
        minhaArvore.remover(50);
        minhaArvore.percorrerEmOrdem();
        System.out.println("Buscando 50: " + minhaArvore.buscar(50));

        System.out.println("\n--- Percursos Finais ---");
        minhaArvore.percorrerEmOrdem();
        minhaArvore.percorrerPreOrdem();
        minhaArvore.percorrerPosOrdem();
        System.out.println("--------------------------\n");
    }
}