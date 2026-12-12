package olsevskis;

public class ElektriskaisP extends Pokemons {
	private int spriegums;

	public ElektriskaisP(String vards, String trenerisVards, int limenis) {
		super(vards, trenerisVards, limenis);
        this.spriegums = 10 + limenis * 2;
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
            return pretinieks.getVards() + " izvairījās no Thunder Shock!";
        }
        int bojajumi = spriegums + getLimenis() * 3 + (int) (Math.random() * 6);
        pretinieks.sanemtBojajumus(bojajumi);
        String rezultats = getVards() + " izmanto Thunder Shock un nodara " + bojajumi + " bojājumus!";
        if (Math.random() < 0.3) {
            pretinieks.setParalizets(true);
            rezultats = rezultats + " " + pretinieks.getVards() + " ir paralizēts!";
        }
        return rezultats;
    }
}
