package edu.rocketseatjava.library;

import java.time.LocalDate;
import java.time.Month;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Library {
    private List<Author> authors = new ArrayList<>();
    private List<Book> books = new ArrayList<>();
    private List<BookCheckOut> checkouts = new ArrayList<>();

    public Library() {
        this.authors.add(new Author("Lygia Fagundes Telles", LocalDate.of(1918, Month.APRIL, 19)));
        this.authors.add(new Author("Jorge Amado", LocalDate.of(1912, Month.AUGUST, 10)));

        this.books.add(new Book("Antes do Baile Verde", this.authors.get(0)));
        this.books.add(new Book("Gabriela, Cravo e Canela", this.authors.get(1)));
        this.books.add(new Book("Dona Flor e Seus Dois Maridos", this.authors.get(1)));
    }

    private void showAvailableBooks() {
        String fmt = "| %-6.3s | %-30.30s | %-25.25s | %-10.10s | %-10.10s | %-10.10s |%n";
        String sep = "+-" + "-".repeat(6) + "-+-" + "-".repeat(30) + "-+-" + "-".repeat(25) + "-+-" + "-".repeat(10) + "-+-" + "-".repeat(10) + "-+-" + "-".repeat(10) + "-+";

        System.out.println(sep);
        System.out.printf(fmt, "Id", "Título", "Autor", "Disponível", "Criado em", "Editado em");
        System.out.println(sep);

        for (Book book : this.books) {
            if (book.isAvailable()) {
                System.out.printf(fmt, book.getId(), book.getTitle(), book.getAuthor().getName(), book.isAvailable() ? "Sim" : "Não", book.getCreatedAt(), book.getUpdatedAt() != null ? book.getUpdatedAt() : "-");
            }
        }

        System.out.println(sep);
    }

    public void checkOutBook(Integer bookId, String customer) {
        if (bookId <= 0)
            throw new IllegalArgumentException("Insira um Id para fazer o empréstimo.");
        if (customer == null || customer.isBlank())
            throw new IllegalArgumentException("Insira seu nome para fazer o empréstimo.");

        Book book = this.books.stream()
                .filter(b -> b.getId().equals(bookId))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Livro %s não existe.".formatted(bookId)));

        if (!book.isAvailable())
            throw new IllegalArgumentException("Livro %s indisponível para empréstimo".formatted(bookId));

        book.setAvailable(false);
        this.checkouts.add(new BookCheckOut(book, customer));
    }

    public static void main(String[] args) {
        Library library = new Library();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            try {
                System.out.print("Deseja buscar os livros disponíveis para empréstimo? (s/n): ");

                if (!scanner.next().equalsIgnoreCase("s")) {
                    System.out.println("Fechando processo de empréstimo...");
                    break;
                }

                library.showAvailableBooks();

                System.out.print("Selecione o livro por id: ");
                Integer bookId = Integer.parseInt(scanner.next());
                System.out.print("Digite seu nome: ");
                library.checkOutBook(bookId, scanner.next());

                System.out.println("Empréstimo realizado com sucesso!");

            } catch (NumberFormatException e) {
                System.out.println("Id do livro inválido.");
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }

    }
}
