package olsevskis;

// Bāzes klase ar abstrakciju pati par sevi nav pilna dod kopīgo pamatu visiem Pokemoniem
public abstract class Pokemons {
	// Iekapsulētie lauki slēpti no ārpuses
	private String vards;
	private int limenis;
	private int dzivibas;
	private int maxDzivibas;
	private boolean paralizets;
	private boolean gatavsIzvairities;

	public Pokemons(String vards, int limenis) {
		this.vards = vards;
		this.limenis = limenis;
		this.maxDzivibas = 50 + limenis * 10;
		this.dzivibas = maxDzivibas;
		this.paralizets = false;
		this.gatavsIzvairities = false;
	}

	public int getParastaisDmg() {
		return 8 + limenis * 2;
	}

	// Abstraktās metodes katram Pokemonu tipam savs īpašais gājiens
	public abstract String getAbilityNosaukums();

	public abstract int getAbilityDmg();

	public String parastsSitiens(Pokemons pretinieks) {
		if (izlaistGajienu()) {
			return vards + " ir paralizēts un izlaiž gājienu!";
		}
		if (pretinieks.izvairities()) {
			return pretinieks.getVards() + " izvairījās no Hit!";
		}
		int bojajumi = getParastaisDmg();
		pretinieks.sanemtBojajumus(bojajumi);
		return vards + " veic Hit un nodara " + bojajumi + " dmg!";
	}

	public abstract String uzbrukt(Pokemons pretinieks);

	public abstract String runat();

	public boolean izvairities() {
		if (gatavsIzvairities) {
			gatavsIzvairities = false;
			return Math.random() < 0.75;
		}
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

	public int getLimenis() {
		return limenis;
	}

	public int getDzivibas() {
		return dzivibas;
	}

	public int getMaxDzivibas() {
		return maxDzivibas;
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

	public boolean isGatavsIzvairities() {
		return gatavsIzvairities;
	}

	public void setGatavsIzvairities(boolean gatavsIzvairities) {
		this.gatavsIzvairities = gatavsIzvairities;
	}

	public String getStatistikaRinda() {
		return "HP: " + dzivibas + "/" + maxDzivibas + " | Hit: " + getParastaisDmg() + " | Ability ("
				+ getAbilityNosaukums() + "): " + getAbilityDmg();
	}

	@Override
	public String toString() {
		return vards + " [Lv." + limenis + "] (" + getStatistikaRinda() + ")";
	}
}