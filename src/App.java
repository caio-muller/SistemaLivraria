import classes.Book;
import java.util.ArrayList;
import java.util.Scanner;
public class App {
    public static void main(String[] args) throws Exception {

        ArrayList<Book> bookshelf = new ArrayList<>();

        Scanner scanner = new Scanner(System.in);

        int opt = 0;
        do {
            System.out.println("---------------------");
            System.out.println("Escolha uma opção:");
            System.out.println("[1] Adicionar");
            System.out.println("[2] Consultar");
            System.out.println("[3] Retirar");
            System.out.println("[4] Devolver");
            System.out.println("[5] Remover");
            System.out.println("[6] Finalizar");
            System.out.print("> ");
            opt = Integer.parseInt(scanner.nextLine());

        switch (opt) {
            case 1 -> {
                // add
                
                System.out.print("Nome do livro: ");
                String name = scanner.nextLine();
                System.out.print("N° de páginas: ");
                int npag = Integer.parseInt(scanner.nextLine());
                System.out.print("Preço: ");
                double price = Double.parseDouble(scanner.nextLine().replace(",", "."));
                System.out.print("Autor: ");
                String author = scanner.nextLine();
                bookshelf.add(new Book(name, npag, price, author));
                System.out.println("=== Livro adicionado ao sistema ===");
                }
            case 2 -> {
                // consultar
                
                System.out.print("Nome do livro: ");
                String search = scanner.nextLine();

                for (int i = 0; i < bookshelf.size(); i++) {
                    if (bookshelf.get(i).getName().equals(search)) {
                        Book bk = bookshelf.get(i);
                        System.out.println("");
                        System.out.println("Nome: " + bk.getName());
                        System.out.println("Páginas: " + bk.getPages());
                        System.out.println("Preço: " + String.valueOf(bk.getPrice()).replace(".", ","));
                        System.out.println("Autor: " + bk.getAuthor());
                        System.out.println("Disponível: " + (bk.getAvailable() ? "Sim" : "Não")); 
                        break;
                    }
                }
                }
            case 3 -> {
                // retirar
                
                System.out.print("Nome do livro: ");
                String bk3 = scanner.nextLine();

                for (int i = 0; i < bookshelf.size(); i++) {
                    if (bookshelf.get(i).getName().equals(bk3)) {
                        bookshelf.get(i).setAvailable(false);
                        System.out.println("");
                        System.out.println("=== Livro retirado ===");
                        break;
                    }
                }
                }
            case 4 -> {
                // devolução
                
                System.out.print("Nome do livro: ");
                String bk4 = scanner.nextLine();

                for (int i = 0; i < bookshelf.size(); i++) {
                    if (bookshelf.get(i).getName().equals(bk4)) {
                        bookshelf.get(i).setAvailable(true);
                        System.out.println("");
                        System.out.println("=== Livro devolvido ===");
                        break;
                    }
                }
                }
            case 5 -> {
                // delete
                
                System.out.print("Nome do livro: ");
                String bk5 = scanner.nextLine();

                for (int i = 0; i < bookshelf.size(); i++) {
                    if (bookshelf.get(i).getName().equals(bk5)) {
                        bookshelf.remove(i);
                        System.out.println("");
                        System.out.println("=== Livro deletado ===");
                        break;
                    }
                }
                }
        }
        } while (opt != 6); // finalizar o programa
        scanner.close();
    }
}
