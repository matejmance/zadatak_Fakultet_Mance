public class Profesor extends  Osoba{
    private String predmet;
    private double placa;

    public Profesor(String ime, int godine, String prezime, String predmet, double placa) {
        super(ime, godine, prezime);
        this.predmet = predmet;
        this.placa = placa;
    }

    public String getPredmet() {
        return predmet;
    }

    public void setPredmet(String predmet) {
        this.predmet = predmet;
    }

    public double getPlaca() {
        return placa;
    }

    public void setPlaca(double placa) {
        this.placa = placa;
    }

    @Override
    public String predstaviSe() {
         super.predstaviSe();
         return "Ja sam profesor " + getIme() + " " + getPrezime() + ", predajem " + predmet + ".";
    }
}
