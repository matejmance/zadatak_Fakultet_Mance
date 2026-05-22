public class Osoba implements Comparable<Osoba> {
    private String ime ;
    private String prezime ;
    private int godine ;

    public Osoba(String ime, int godine, String prezime) {
        this.ime = ime;
        this.godine = godine;
        this.prezime = prezime;
    }

    public String getIme() {
        return ime;
    }

    public void setIme(String ime) {
        this.ime = ime;
    }

    public int getGodine() {
        return godine;
    }

    public void setGodine(int godine) {
        this.godine = godine;
    }

    public String getPrezime() {
        return prezime;
    }

    public void setPrezime(String prezime) {
        this.prezime = prezime;
    }

    public String predstaviSe(){
        return "Pozdrav, ja sam " + ime + " " + prezime + " i imam " + godine + " godina.";
    }
    @Override
    public int compareTo(Osoba drugaOsoba) {
        return Integer.compare(this.godine, drugaOsoba.godine);
    }
}
