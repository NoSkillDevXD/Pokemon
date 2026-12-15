package olsevskis;

public class UdensP extends Pokemons {
	private int spiediens;

	public UdensP(String vards, String trenerisVards, int limenis) {
		super(vards, trenerisVards, limenis);
		this.spiediens = 10 + limenis * 2;
	}

	public int getSpiediens() {
		return spiediens;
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
			return pretinieks.getVards() + " izvairījās no Water Gun!";
		}
		int bojajumi = spiediens + getLimenis() * 3 + (int) (Math.random() * 6);
		pretinieks.sanemtBojajumus(bojajumi);
		return getVards() + " izmanto Water Gun un nodara " + bojajumi + " bojājumus!";
	}
}