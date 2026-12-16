package olsevskis;

// Apakšklase mantošana no Pokemons
public class UdensP extends Pokemons {
	private int spiediens;

	public UdensP(String vards, int limenis) {
		super(vards, limenis);
		this.spiediens = 10 + limenis * 2;
	}

	public int getSpiediens() {
		return spiediens;
	}

	// Polimorfisms pārrakstām abstraktās metodes ūdens tipam
	@Override
	public String getAbilityNosaukums() {
		return "Water Gun";
	}

	@Override
	public int getAbilityDmg() {
		return spiediens + getLimenis() * 3;
	}

	@Override
	public String runat() {
		return getVards() + ": Blup blup!";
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
		return getVards() + " izmanto " + getAbilityNosaukums() + " (Ability) un nodara " + bojajumi + " dmg!";
	}
}