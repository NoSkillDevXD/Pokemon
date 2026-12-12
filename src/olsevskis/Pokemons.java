package olsevskis;

public abstract class Pokemons {
    private String vards;
    private String treneris;
    private int limenis;
    private int hp;
    private int maxHp;
    private boolean paralizets;

    public Pokemons(String vards, String treneris, int limenis) {
        this.vards = vards;
        this.treneris = treneris;
        this.limenis = limenis;
        this.maxHp = 50 + limenis * 10;
        this.hp = this.maxHp;
        this.paralizets = false;
    }

    // abstraktās metodes - katra apakšklase tās realizē savādāk
    public abstract String uzbrukt(Pokemons pretinieks);
    public abstract String runat();

    public boolean izvairities() {
        return Math.random() < 0.20;
    }

    public void sanemtBojajumus(int bojajumi) {
        setHp(hp - bojajumi);
    }

    public String dziedet() {
        int vecaisHp = hp;
        setHp(hp + 20);
        return vards + " izdziedēja " + (hp - vecaisHp) + " HP.";
    }

    public String attistit() {
        limenis++;
        maxHp += 10;
        hp = maxHp;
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

    public String getTreneris() {
        return treneris;
    }

    public int getLimenis() {
        return limenis;
    }

    public int getHp() {
        return hp;
    }

    public void setHp(int hp) {
        if (hp < 0) {
            this.hp = 0;
        } else if (hp > maxHp) {
            this.hp = maxHp;
        } else {
            this.hp = hp;
        }
    }

    public boolean isDzivs() {
        return hp > 0;
    }

    public boolean isParalizets() {
        return paralizets;
    }

    public void setParalizets(boolean paralizets) {
        this.paralizets = paralizets;
    }

    @Override
    public String toString() {
        return vards + " (treneris: " + treneris + ", līmenis " + limenis
                + ", HP " + hp + "/" + maxHp + ")";
    }
}
