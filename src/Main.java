public class Main {
    public static void main(String[] arg) {
        int a =500;
        LibraryBook book = new LibraryBook();
        book.setpages(a);
        book.setBookTitle("lll");
        book.setAuthor("ll");
        System.out.println(book.getBookTitle());
        System.out.println(book.getAuthor());
        System.out.println(book.getpages());
        System.out.println(book.isThick(a));
    }
}