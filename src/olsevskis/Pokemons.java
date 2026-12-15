package olsevskis;

public abstract class Pokemons {
    private String vards;
    private String trenerisVards;
    private int limenis;
    private int dzivibas;
    private int maxDzivibas;
    private boolean paralizets;

    public Pokemons(String vards, String trenerisVards, int limenis) {
        this.vards = vards;
        this.trenerisVards = trenerisVards;
        this.limenis = limenis;
        this.maxDzivibas = 50 + limenis * 10;
        this.dzivibas = maxDzivibas;
        this.paralizets = false;
    }

    public abstract String uzbrukt(Pokemons pretinieks);

    public abstract String runat();

    public boolean izvairities() {
        return Math.random() < 0.2;
    }

    public void sanemtBojajumus(int bojajumi) {
        setDzivibas(dzivibas - bojajumi);
    }

    public String dziedet() {
        int vecasDzivibas = dzivibas;
        setDzivibas(dzivibas + 20);
        return vards + " izdziedēja " + (dzivibas - vecasDzivibas) + " dzīvības.";
    }

    public String attistit() {
        limenis++;
        maxDzivibas += 10;
        dzivibas = maxDzivibas;
        return vards + " attīstījās! Jaunais līmenis: " + limenis;
    }

    public boolean izlaistGajienu() {
        if (paralizets) {
            paralizets = false;
            return true;
        }
        return false;
    }

    public String getVards() {
        return vards;
    }

    public String getTrenerisVards() {
        return trenerisVards;
    }

    public int getLimenis() {
        return limenis;
    }

    public int getDzivibas() {
        return dzivibas;
    }

    public void setDzivibas(int dzivibas) {
        if (dzivibas < 0) {
            this.dzivibas = 0;
        } else if (dzivibas > maxDzivibas) {
            this.dzivibas = maxDzivibas;
        } else {
            this.dzivibas = dzivibas;
        }
    }

    public boolean isDzivs() {
        return dzivibas > 0;
    }

    public boolean isParalizets() {
        return paralizets;
    }

    public void setParalizets(boolean paralizets) {
        this.paralizets = paralizets;
    }

    @Override
    public String toString() {
        return vards + " (treneris: " + trenerisVards + ", līmenis " + limenis
                + ", dzīvības " + dzivibas + "/" + maxDzivibas + ")";
    }
}