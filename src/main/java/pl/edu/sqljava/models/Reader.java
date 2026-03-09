package pl.edu.sqljava.models;

import java.sql.Date;

public class Reader {
    private int id;
    private String imie;
    private String nazwisko;
    private String email;
    private Date dataRejestracji;

    public Reader() {}

    public Reader(int id, String imie, String nazwisko, String email) {
        this.id = id;
        this.imie = imie;
        this.nazwisko = nazwisko;
        this.email = email;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getImie() { return imie; }
    public void setImie(String imie) { this.imie = imie; }
    public String getNazwisko() { return nazwisko; }
    public void setNazwisko(String nazwisko) { this.nazwisko = nazwisko; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public Date getDataRejestracji() { return dataRejestracji; }
    public void setDataRejestracji(Date dataRejestracji) { this.dataRejestracji = dataRejestracji; }

    @Override
    public String toString() {
        return "Reader{" +
                "id=" + id +
                ", imie='" + imie + '\'' +
                ", nazwisko='" + nazwisko + '\'' +
                ", email='" + email + '\'' +
                ", dataRejestracji=" + dataRejestracji +
                '}';
    }
}
