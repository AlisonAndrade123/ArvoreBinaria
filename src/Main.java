public class Main {

    public static void main(String[] args) {
        Arvore minhaArvore = new Arvore();

        minhaArvore.inserir(50);
        minhaArvore.inserir(30);
        minhaArvore.inserir(70);
        minhaArvore.inserir(20);
        minhaArvore.inserir(40);
        minhaArvore.inserir(60);
        minhaArvore.inserir(80);
        minhaArvore.inserir(30);

        System.out.println("Buscando 40: " + minhaArvore.buscar(40));
        System.out.println("Buscando 90: " + minhaArvore.buscar(90));

        System.out.println("Removendo 20...");
        minhaArvore.remover(20);
        System.out.println("Buscando 20: " + minhaArvore.buscar(20));

        System.out.println("Removendo 70...");
        minhaArvore.remover(70);
        System.out.println("Buscando 70: " + minhaArvore.buscar(70));

        System.out.println("Removendo 30...");
        minhaArvore.remover(30);
        System.out.println("Buscando 30: " + minhaArvore.buscar(30));

        System.out.println("Removendo 50...");
        minhaArvore.remover(50);
        System.out.println("Buscando 50: " + minhaArvore.buscar(50));
    }
}