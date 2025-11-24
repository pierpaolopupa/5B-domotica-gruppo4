public class messaggi{
    public String id;
    public String tipo;
    public String zona;
    public boolean valoreBoolean;
    public double valoreDouble;
    public String ora;

    @Override
    public String toString() {
        return tipo + " | id=" + id + 
               (zona != null ? " | zona=" + zona : "") +
               (tipo.equals("temperatura") ? " | valore=" + valoreDouble : " | valore=" + valoreBoolean);
    }
}
