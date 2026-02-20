public class LibraryBook {
    private String BookTitle= "Unknown";
    private String author="Unknown";
    private int pages =1;
    public int getpages () {
        return this.pages;
    }
    public void setpages(int pages) {
        if (pages>1) this.pages=pages;
    }
    public String getBookTitle (){
        return this.BookTitle;
    }
    public void setBookTitle (String BookTitle) {
        this.BookTitle=BookTitle;
    }
    public String getAuthor (){
        return this.author;
    }
    public void setAuthor (String author) {
        this.author=author;
    }
    public boolean isThick(int pages) {
        return pages > 500;
    }
}
