public class problem3 {
    public static void main(String[] args) {
        Professor p = new Professor("Mr Nurdaulet");
        Book b = new Book("War and Peace", "Lev Tolstoy");
        LibrarySystem l = new LibrarySystem();
        l.checkout(p,b);
    }

}