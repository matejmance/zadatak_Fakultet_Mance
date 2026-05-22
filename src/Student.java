public class Student extends  Osoba  {
    private String brojIndexa ;
    private int godinaStudija ;

    public Student(String ime, int godine, String prezime, String brojIndexa, int godinaStudija) {
        super(ime, godine, prezime);
        this.brojIndexa = brojIndexa;
        this.godinaStudija = godinaStudija;
    }

    public String getBrojIndexa() {
        return brojIndexa;
    }

    public void setBrojIndexa(String brojIndexa) {
        this.brojIndexa = brojIndexa;
    }

    public int getGodinaStudija() {
        return godinaStudija;
    }

    public void setGodinaStudija(int godinaStudija) {
        this.godinaStudija = godinaStudija;
    }

    @Override
    public String predstaviSe() {
         super.predstaviSe();
         return "Ja sam student " +getIme() + " " + getPrezime() +" s brojem indexa " + brojIndexa + " na " + godinaStudija + ". godini.";
    }
}
