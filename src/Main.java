public class Main {
    public static void main(String[] args) {
        Author remark = new Author("Erich Maria", "Remarque");
        Author bronte = new Author("Anne", "Bronte");
        Book westFront = new Book("All Quiet on the Western Front", remark, 1929);
        Book agnes = new Book("Agnes Grey", bronte, 1847);
        System.out.println("---Agnes Grey---");
        System.out.println(agnes.getTitle());
        System.out.println(agnes.getAuthor().getName() + " " + agnes.getAuthor().getSurname());
        System.out.println(agnes.getYear());
        System.out.println("---All Quiet on the Western Front---");
        System.out.println(westFront.getTitle());
        System.out.println(westFront.getAuthor().getName() + " " + westFront.getAuthor().getSurname());
        System.out.println(westFront.getYear());
        westFront.setYear(1930);
        System.out.println("New year of publication - " + westFront.getYear());
    }
}