package olsevskis;

// Apakšklase mantošana no Pokemons
public class ElektriskaisP extends Pokemons {
	private int spriegums;

	public ElektriskaisP(String vards, int limenis) {
		super(vards, limenis);
		this.spriegums = 10 + limenis * 2;
	}

	// Polimorfisms — pārrakstām abstraktās metodes tieši elektriskajam tipam
	@Override
	public String getAbilityNosaukums() {
		return "Thunder Shock";
	}

	@Override
	public int getAbilityDmg() {
		return spriegums + getLimenis() * 3;
	}

	@Override
	public String runat() {
		return getVards() + ": Pika Pika!";
	}

	@Override
	public String uzbrukt(Pokemons pretinieks) {
		if (izlaistGajienu()) {
			return getVards() + " ir paralizēts un izlaiž gājienu!";
		}
		if (pretinieks.izvairities()) {
			return pretinieks.getVards() + " izvairījās no " + getAbilityNosaukums() + "!";
		}
		int bojajumi = getAbilityDmg();
		pretinieks.sanemtBojajumus(bojajumi);
		String rezultats = getVards() + " izmanto " + getAbilityNosaukums() + " (Ability) un nodara " + bojajumi
				+ " dmg!";
		// Elektriskā īpatnība — iespēja paralizēt pretinieku
		if (Math.random() < 0.3) {
			pretinieks.setParalizets(true);
			rezultats = rezultats + " " + pretinieks.getVards() + " ir paralizēts!";
		}
		return rezultats;
	}
}