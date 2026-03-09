package pl.edu.sqljava.models;

public class Book {
    private int id;
    private String tytul;
    private Integer rokWydania;
    private Integer idAutora;

    public Book() {}

    public Book(int id, String tytul, Integer rokWydania, Integer idAutora) {
        this.id = id;
        this.tytul = tytul;
        this.rokWydania = rokWydania;
        this.idAutora = idAutora;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getTytul() { return tytul; }
    public void setTytul(String tytul) { this.tytul = tytul; }
    public Integer getRokWydania() { return rokWydania; }
    public void setRokWydania(Integer rokWydania) { this.rokWydania = rokWydania; }
    public Integer getIdAutora() { return idAutora; }
    public void setIdAutora(Integer idAutora) { this.idAutora = idAutora; }

    @Override
    public String toString() {
        return "Book{" +
                "id=" + id +
                ", tytul='" + tytul + '\'' +
                ", rokWydania=" + rokWydania +
                ", idAutora=" + idAutora +
                '}';
    }
}
