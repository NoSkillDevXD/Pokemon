package olsevskis;

import java.util.ArrayList;
import javax.swing.JOptionPane;

public class Pokedatnis {

	public static void main(String[] args) {
		ArrayList<Pokemons> pokemoni = new ArrayList<>();

		while (true) {
			String[] izvelne = {
				"Izveidot Pokemonu",
				"Aplūkot Pokemonus",
				"Izsaukt metodi",
				"Rīkot turnīru",
				"Iziet"
			};

			int izvele = JOptionPane.showOptionDialog(
				null,
				"Izvēlies darbību:",
				"Pokedatnis",
				JOptionPane.DEFAULT_OPTION,
				JOptionPane.PLAIN_MESSAGE,
				null,
				izvelne,
				izvelne[0]
			);

			if (izvele == -1 || izvele == 4) {
				break;
			}

			switch (izvele) {
				case 0:
					izveidotPokemonu(pokemoni);
					break;
				case 1:
					aplukotPokemonus(pokemoni);
					break;
				case 2:
					izsauktMetodi(pokemoni);
					break;
				case 3:
					rikotTurniru(pokemoni);
					break;
			}
		}
	}

	private static void izveidotPokemonu(ArrayList<Pokemons> pokemoni) {
		String[] tipi = { "ElektriskaisP", "UdensP" };
		int tips = JOptionPane.showOptionDialog(
			null,
			"Izvēlies Pokemona tipu:",
			"Jauns Pokemons",
			JOptionPane.DEFAULT_OPTION,
			JOptionPane.PLAIN_MESSAGE,
			null,
			tipi,
			tipi[0]
		);
		if (tips == -1) {
			return;
		}

		String vards = JOptionPane.showInputDialog(null, "Ievadi Pokemona vārdu:");
		if (vards == null || vards.trim().isEmpty()) {
			JOptionPane.showMessageDialog(null, "Nekorekts vārds.");
			return;
		}

		Integer limenis = nolasitPozitivuSkaitli("Ievadi līmeni (vesels skaitlis > 0):");
		if (limenis == null) {
			return;
		}

		Pokemons jaunais = (tips == 0)
			? new ElektriskaisP(vards.trim(), limenis)
			: new UdensP(vards.trim(), limenis);

		pokemoni.add(jaunais);
		JOptionPane.showMessageDialog(null, "Izveidots: " + jaunais.toString());
	}

	private static void aplukotPokemonus(ArrayList<Pokemons> pokemoni) {
		if (pokemoni.isEmpty()) {
			JOptionPane.showMessageDialog(null, "Sarakstā nav neviena Pokemona.");
			return;
		}

		StringBuilder sb = new StringBuilder();
		for (int i = 0; i < pokemoni.size(); i++) {
			Pokemons p = pokemoni.get(i);
			sb.append(i + 1).append(". ").append(p.toString());
			if (p.isParalizets()) {
				sb.append(" [paralizēts]");
			}
			sb.append("\n");
		}
		JOptionPane.showMessageDialog(null, sb.toString());
	}

	private static void izsauktMetodi(ArrayList<Pokemons> pokemoni) {
		if (pokemoni.isEmpty()) {
			JOptionPane.showMessageDialog(null, "Sarakstā nav neviena Pokemona.");
			return;
		}

		Pokemons p = izveletiesPokemonu(pokemoni, "Izvēlies Pokemonu:");
		if (p == null) {
			return;
		}

		String[] metodes = { "runat()", "uzbrukt()", "izvairities()", "dziedet()", "attistit()" };
		int m = JOptionPane.showOptionDialog(
			null,
			"Izvēlies metodi priekš " + p.getVards() + ":",
			"Metodes izsaukums",
			JOptionPane.DEFAULT_OPTION,
			JOptionPane.PLAIN_MESSAGE,
			null,
			metodes,
			metodes[0]
		);
		if (m == -1) {
			return;
		}

		if (m == 0) {
			JOptionPane.showMessageDialog(null, p.runat());
		} else if (m == 1) {
			if (pokemoni.size() < 2) {
				JOptionPane.showMessageDialog(null, "Uzbrukumam nepieciešami vismaz 2 Pokemoni.");
				return;
			}
			Pokemons pretinieks = izveletiesPokemonu(pokemoni, "Izvēlies pretinieku:");
			if (pretinieks == null || pretinieks == p) {
				JOptionPane.showMessageDialog(null, "Jāizvēlas cits Pokemons kā pretinieks.");
				return;
			}
			JOptionPane.showMessageDialog(null, p.uzbrukt(pretinieks) + "\n" + pretinieks.toString());
		} else if (m == 2) {
			boolean izvairijas = p.izvairities();
			JOptionPane.showMessageDialog(
				null,
				p.getVards() + (izvairijas ? " veiksmīgi izvairījās." : " neizvairījās.")
			);
		} else if (m == 3) {
			JOptionPane.showMessageDialog(null, p.dziedet() + "\n" + p.toString());
		} else if (m == 4) {
			JOptionPane.showMessageDialog(null, p.attistit() + "\n" + p.toString());
		}
	}

	private static void rikotTurniru(ArrayList<Pokemons> pokemoni) {
		if (pokemoni.size() < 2) {
			JOptionPane.showMessageDialog(null, "Turnīram nepieciešami vismaz 2 Pokemoni.");
			return;
		}

		Pokemons p1 = izveletiesPokemonu(pokemoni, "Izvēlies 1. dalībnieku:");
		if (p1 == null) {
			return;
		}

		Pokemons p2 = izveletiesPokemonu(pokemoni, "Izvēlies 2. dalībnieku:");
		if (p2 == null || p1 == p2) {
			JOptionPane.showMessageDialog(null, "Jāizvēlas divi dažādi Pokemoni.");
			return;
		}

		StringBuilder gaita = new StringBuilder();
		int raunds = 1;
		while (p1.isDzivs() && p2.isDzivs() && raunds <= 30) {
			gaita.append("--- Raunds ").append(raunds).append(" ---\n");
			gaita.append(p1.uzbrukt(p2)).append("\n");
			if (!p2.isDzivs()) {
				break;
			}
			gaita.append(p2.uzbrukt(p1)).append("\n");
			raunds++;
		}

		if (p1.isDzivs() && !p2.isDzivs()) {
			gaita.append("\nUzvarētājs: ").append(p1.getVards());
		} else if (p2.isDzivs() && !p1.isDzivs()) {
			gaita.append("\nUzvarētājs: ").append(p2.getVards());
		} else {
			gaita.append("\nCīņa beigusies bez izteikta uzvarētāja.");
		}

		JOptionPane.showMessageDialog(null, gaita.toString());
	}

	private static Pokemons izveletiesPokemonu(ArrayList<Pokemons> pokemoni, String jautajums) {
		String[] varianti = new String[pokemoni.size()];
		for (int i = 0; i < pokemoni.size(); i++) {
			Pokemons p = pokemoni.get(i);
			varianti[i] = (i + 1) + ". " + p.getVards() + " (HP: " + p.getDzivibas() + ")";
		}

		Object izv = JOptionPane.showInputDialog(
			null,
			jautajums,
			"Pokemona izvēle",
			JOptionPane.PLAIN_MESSAGE,
			null,
			varianti,
			varianti[0]
		);

		if (izv == null) {
			return null;
		}

		for (int i = 0; i < varianti.length; i++) {
			if (varianti[i].equals(izv)) {
				return pokemoni.get(i);
			}
		}
		return null;
	}

	private static Integer nolasitPozitivuSkaitli(String teksts) {
		String ievade = JOptionPane.showInputDialog(null, teksts);
		if (ievade == null) {
			return null;
		}
		try {
			int skaitlis = Integer.parseInt(ievade.trim());
			if (skaitlis <= 0) {
				JOptionPane.showMessageDialog(null, "Skaitlim jābūt lielākam par 0.");
				return null;
			}
			return skaitlis;
		} catch (NumberFormatException e) {
			JOptionPane.showMessageDialog(null, "Ievadiet korektu veselu skaitli.");
			return null;
		}
	}
}