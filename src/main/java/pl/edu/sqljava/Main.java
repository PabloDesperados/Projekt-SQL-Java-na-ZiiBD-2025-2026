package pl.edu.sqljava;
import pl.edu.sqljava.dao.AuthorDao;
import pl.edu.sqljava.dao.BookDao;
import pl.edu.sqljava.dao.LoanDao;
import pl.edu.sqljava.dao.ReaderDao;
import pl.edu.sqljava.models.Author;
import pl.edu.sqljava.models.Book;
import pl.edu.sqljava.models.Loan;
import pl.edu.sqljava.models.Reader;
// import pl.edu.sqljava.OracleConnection;

import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;
// import java.sql.Connection;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);

    // static {
    //     try {
    //         OracleConnection.getConnection(); // or assign to a static field
    //     } catch (Exception e) {
    //         throw new ExceptionInInitializerError(e);
    //     }
    // }

    public static void main(String[] args) {
        try {
            OracleConnection.getConnection(); // or assign to a static field
        } catch (Exception e) {
            throw new ExceptionInInitializerError(e);
        }
        // Print identity information so you can confirm which Main is running
        System.out.println("SQL-Java console demo");
        System.out.println("Running: " + Main.class.getName());
        System.out.println("Working dir: " + System.getProperty("user.dir"));
        ReaderDao readerDao = new ReaderDao();
        AuthorDao authorDao = new AuthorDao();
        BookDao bookDao = new BookDao();
        LoanDao loanDao = new LoanDao();

        while (true) {
            printMenu();
            String opt = scanner.nextLine().trim();
            try {
                switch (opt) {
                    case "1": // add reader
                        addReader(readerDao);
                        break;
                    case "2": // find reader
                        findReader(readerDao);
                        break;
                    case "3": // delete reader
                        deleteReader(readerDao);
                        break;
                    case "4": // add author
                        addAuthor(authorDao);
                        break;
                    case "5": // add book
                        addBook(bookDao);
                        break;
                    case "6": // loan book
                        loanBook(loanDao);
                        break;
                    case "7": // list loans
                        listLoans(loanDao);
                        break;
                    case "0":
                        System.out.println("Bye");
                        return;
                    default:
                        System.out.println("Unknown option");
                }
            } catch (SQLException e) {
                System.err.println("Database error: " + e.getMessage());
                e.printStackTrace();
            } catch (Exception e) {
                System.err.println("Error: " + e.getMessage());
                e.printStackTrace();
            }
        }
    }

    private static void printMenu() {
        System.out.println("\nChoose action:");
        System.out.println("1) Add reader");
        System.out.println("2) Find reader by id");
        System.out.println("3) Delete reader by id");
        System.out.println("4) Add author");
        System.out.println("5) Add book");
        System.out.println("6) Loan book");
        System.out.println("7) List loans");
        System.out.println("0) Exit");
        System.out.print("> ");
    }

    private static void addReader(ReaderDao dao) throws SQLException {
        System.out.print("Reader id: ");
        int id = Integer.parseInt(scanner.nextLine().trim());
        System.out.print("Imie: ");
        String imie = scanner.nextLine().trim();
        System.out.print("Nazwisko: ");
        String nazwisko = scanner.nextLine().trim();
        System.out.print("Email: ");
        String email = scanner.nextLine().trim();
        Reader r = new Reader(id, imie, nazwisko, email);
        dao.insert(r);
        System.out.println("Inserted reader: " + r);
    }

    private static void findReader(ReaderDao dao) throws SQLException {
        System.out.print("Reader id: ");
        int id = Integer.parseInt(scanner.nextLine().trim());
        Reader r = dao.findById(id);
        if (r == null) System.out.println("Not found"); else System.out.println(r);
    }

    private static void deleteReader(ReaderDao dao) throws SQLException {
        System.out.print("Reader id to delete: ");
        int id = Integer.parseInt(scanner.nextLine().trim());
        boolean ok = dao.deleteById(id);
        System.out.println(ok ? "Deleted" : "Not found / not deleted");
    }

    private static void addAuthor(AuthorDao dao) throws SQLException {
        System.out.print("Author id: ");
        int id = Integer.parseInt(scanner.nextLine().trim());
        System.out.print("Imie: ");
        String imie = scanner.nextLine().trim();
        System.out.print("Nazwisko: ");
        String nazwisko = scanner.nextLine().trim();
        Author a = new Author(id, imie, nazwisko);
        dao.insert(a);
        System.out.println("Inserted author: " + a);
    }

    private static void addBook(BookDao dao) throws SQLException {
        System.out.print("Book id: ");
        int id = Integer.parseInt(scanner.nextLine().trim());
        System.out.print("Tytul: ");
        String tytul = scanner.nextLine().trim();
        System.out.print("Rok wydania (or empty): ");
        String rok = scanner.nextLine().trim();
        System.out.print("Id autora (or empty): ");
        String ida = scanner.nextLine().trim();
        Integer rokInt = rok.isEmpty() ? null : Integer.parseInt(rok);
        Integer idAut = ida.isEmpty() ? null : Integer.parseInt(ida);
        Book b = new Book(id, tytul, rokInt, idAut);
        dao.insert(b);
        System.out.println("Inserted book: " + b);
    }

    private static void loanBook(LoanDao dao) throws SQLException {
        System.out.print("Loan id: ");
        int id = Integer.parseInt(scanner.nextLine().trim());
        System.out.print("Reader id: ");
        int rid = Integer.parseInt(scanner.nextLine().trim());
        System.out.print("Book id: ");
        int bid = Integer.parseInt(scanner.nextLine().trim());
        Loan l = new Loan(id, rid, bid);
        dao.insert(l);
        System.out.println("Inserted loan: " + l);
    }

    private static void listLoans(LoanDao dao) throws SQLException {
        List<Loan> all = dao.findAll();
        all.forEach(System.out::println);
    }
}
