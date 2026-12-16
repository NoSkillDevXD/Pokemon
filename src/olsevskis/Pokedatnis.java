package olsevskis;

import java.awt.Image;
import java.io.File;
import java.util.ArrayList;
import javax.swing.ImageIcon;
import javax.swing.JOptionPane;

public class Pokedatnis {

	public static void main(String[] args) {
		// Saraksts kurā glabājas visi izveidotie Pokemoni gan elektriskie gan ūdens
		ArrayList<Pokemons> pokemoni = new ArrayList<>();

		while (true) {
			String[] izvelne = { "Izveidot Pokemonu", "Aplūkot Pokemonus", "Izsaukt metodi", "Rīkot turnīru", "Iziet" };

			int izvele = JOptionPane.showOptionDialog(null, "Izvēlies darbību:", "Pokemons", JOptionPane.DEFAULT_OPTION,
					JOptionPane.PLAIN_MESSAGE, null, izvelne, izvelne[0]);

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
			default:
				JOptionPane.showMessageDialog(null, "Izvēlēta nepareiza darbība!", "Brīdinājums",
						JOptionPane.WARNING_MESSAGE);
				break;
			}
		}
	}

	// Izveido jaunu Pokemonu pārbauda ievadi un ieliek to sarakstā
	private static void izveidotPokemonu(ArrayList<Pokemons> pokemoni) {
		if (pokemoni == null) {
			JOptionPane.showMessageDialog(null, "Nav pieejams Pokemonu saraksts!", "Brīdinājums",
					JOptionPane.WARNING_MESSAGE);
			return;
		}

		String[] tipi = { "Elektriskais", "Ūdens" };
		int tips = JOptionPane.showOptionDialog(null, "Izvēlies Pokemona tipu:", "Jauns Pokemons",
				JOptionPane.DEFAULT_OPTION, JOptionPane.PLAIN_MESSAGE, null, tipi, tipi[0]);
		if (tips == -1) {
			JOptionPane.showMessageDialog(null, "Darbība atcelta: netika izvēlēts Pokemona tips!", "Brīdinājums",
					JOptionPane.WARNING_MESSAGE);
			return;
		}
		if (tips != 0 && tips != 1) {
			JOptionPane.showMessageDialog(null, "Nepareizs Pokemona tips!", "Brīdinājums", JOptionPane.WARNING_MESSAGE);
			return;
		}

		// Atkarībā no tipa piedāvājam atbilstošos Pokemonus
		String[] elektriskieVarianti = { "Pikachu", "Raichu", "Jolteon" };
		String[] udensVarianti = { "Squirtle", "Wartortle", "Psyduck" };
		String[] varianti = (tips == 0) ? elektriskieVarianti : udensVarianti;

		Object izv = JOptionPane.showInputDialog(null, "Izvēlies Pokemonu:", "Pokemona izvēle",
				JOptionPane.PLAIN_MESSAGE, null, varianti, varianti[0]);
		if (izv == null || izv.toString().trim().isEmpty()) {
			JOptionPane.showMessageDialog(null, "Netika izvēlēts korekts Pokemons!", "Brīdinājums",
					JOptionPane.WARNING_MESSAGE);
			return;
		}

		String vards = izv.toString().trim();

		// Paprasām līmeni tikai pozitīvu veselu skaitli
		Integer limenis = nolasitPozitivuSkaitli("Ievadi līmeni (vairāk nekā 0):");
		if (limenis == null) {
			return;
		}

		// Uztaisām īsto Pokemonu ElektriskaisP vai UdensP bet glabājam kā Pokemons
		Pokemons jaunais = (tips == 0) ? new ElektriskaisP(vards, limenis) : new UdensP(vards, limenis);

		// Pievienojam jauno Pokemonu kopējam sarakstam
		pokemoni.add(jaunais);

		String abilityApraksts = (tips == 0) ? "Thunder Shock (" + jaunais.getAbilityDmg() + " dmg, 30% paralizēt)"
				: "Water Gun (" + jaunais.getAbilityDmg() + " dmg)";

		String teksts = jaunais.getVards() + " [Lv." + jaunais.getLimenis() + "]\n" + "HP: " + jaunais.getDzivibas()
				+ "/" + jaunais.getMaxDzivibas() + "\n" + "Hit: " + jaunais.getParastaisDmg() + " dmg\n" + "Ability: "
				+ abilityApraksts;

		raditArIkonu(jaunais, teksts, "Pokemons izveidots");
	}

	// Ļauj apskatīt izveidoto Pokemonu datus un statusu
	private static void aplukotPokemonus(ArrayList<Pokemons> pokemoni) {
		if (pokemoni == null || pokemoni.isEmpty()) {
			JOptionPane.showMessageDialog(null, "Sarakstā nav neviena Pokemona!", "Brīdinājums",
					JOptionPane.WARNING_MESSAGE);
			return;
		}

		// Var skatīties vairākus Pokemonus pēc kārtasv līdz nospiež X
		while (true) {
			Pokemons izveletais = izveletiesPokemonu(pokemoni, "Izvēlies Pokemonu apskatei:");
			if (izveletais == null) {
				break;
			}

			String statuss = izveletais.isParalizets() ? "\nStatuss: paralizēts" : "";
			String teksts = izveletais.toString() + statuss;

			String[] pogas = { "Izvēlēties citu", "Aizvērt" };
			int atbilde = JOptionPane.showOptionDialog(null, teksts, "Pokemoni", JOptionPane.DEFAULT_OPTION,
					JOptionPane.PLAIN_MESSAGE, ieladetPokemonaIkonu(izveletais.getVards()), pogas, pogas[0]);

			if (atbilde != 0) {
				break;
			}
		}
	}

	// Izvēlas vienu Pokemonu un ļauj izsaukt tā metodes kamēr pats uzspied X
	private static void izsauktMetodi(ArrayList<Pokemons> pokemoni) {
		if (pokemoni == null || pokemoni.isEmpty()) {
			JOptionPane.showMessageDialog(null, "Sarakstā nav neviena Pokemona!", "Brīdinājums",
					JOptionPane.WARNING_MESSAGE);
			return;
		}

		Pokemons p = izveletiesPokemonu(pokemoni, "Izvēlies Pokemonu:");
		if (p == null) {
			return;
		}

		// Logs turpina rādīties pēc katras metodes kamēr neuzspied X
		while (true) {
			if (!pokemoni.contains(p)) {
				break;
			}

			String[] metodes = { "Runāt", "Hit", "Ability", "Izvairīties", "Dziedēt", "Attīstīt" };

			int m = JOptionPane.showOptionDialog(null, p.getVards() + " | " + p.getStatistikaRinda(),
					"Metodes izsaukums", JOptionPane.DEFAULT_OPTION, JOptionPane.PLAIN_MESSAGE,
					ieladetPokemonaIkonu(p.getVards()), metodes, metodes[0]);

			// uzspiests X izejam atpakaļ uz galveno izvēlni
			if (m == -1) {
				break;
			}

			// Izpildām izvēlēto darbību uz p katrs Pokemons pats zina kā runāt vai
			// uzbrukt
			if (m == 0) {
				raditArIkonu(p, p.runat(), "Rezultāts");
			} else if (m == 1 || m == 2) {
				// Uzbrukumam vajag vismaz 2 Pokemonus lai būtu pretinieks
				if (pokemoni.size() < 2) {
					JOptionPane.showMessageDialog(null, "Uzbrukumam nepieciešami vismaz 2 Pokemoni!", "Brīdinājums",
							JOptionPane.WARNING_MESSAGE);
					continue;
				}
				Pokemons pretinieks = izveletiesPokemonu(pokemoni, "Izvēlies pretinieku:");
				if (pretinieks == null) {
					continue;
				}
				if (pretinieks == p) {
					JOptionPane.showMessageDialog(null, "Pokemons nevar uzbrukt pats sev!", "Brīdinājums",
							JOptionPane.WARNING_MESSAGE);
					continue;
				}

				String uzbrukumaRezultats = (m == 1) ? p.parastsSitiens(pretinieks) : p.uzbrukt(pretinieks);

				StringBuilder pazinojums = new StringBuilder();
				pazinojums.append(uzbrukumaRezultats).append("\n");
				pazinojums.append(pretinieks.getVards()).append(" -> ").append(pretinieks.getStatistikaRinda());

				// Ja pretiniekam HP nokrīt līdz 0 izmetam viņu no saraksta
				if (!pretinieks.isDzivs()) {
					pokemoni.remove(pretinieks);
					pazinojums.append("\n\n").append(pretinieks.getVards())
							.append(" nomira un ir pazudis no saraksta!");
				}

				raditArIkonu(pretinieks, pazinojums.toString(), "Uzbrukuma rezultāts");

				if (pokemoni.isEmpty()) {
					break;
				}
			} else if (m == 3) {
				boolean izvairijas = p.izvairities();
				String teksts = p.getVards() + (izvairijas ? " veiksmīgi izvairījās." : " neizvairījās.") + "\n"
						+ p.getStatistikaRinda();
				raditArIkonu(p, teksts, "Rezultāts");
			} else if (m == 4) {
				raditArIkonu(p, p.dziedet() + "\n" + p.getStatistikaRinda(), "Rezultāts");
			} else if (m == 5) {
				raditArIkonu(p, p.attistit() + "\n" + p.getStatistikaRinda(), "Rezultāts");
			} else {
				JOptionPane.showMessageDialog(null, "Nepareiza metodes izvēle!", "Brīdinājums",
						JOptionPane.WARNING_MESSAGE);
			}
		}
	}

	// Parāda viena Pokemona gājiena izvēli turnīra laikā
	private static String veiktTurniraGajienu(Pokemons aktivais, Pokemons pretinieks) {
		String[] darbibas = { "Hit: " + aktivais.getParastaisDmg() + " dmg",
				"Ability - " + aktivais.getAbilityNosaukums() + " (" + aktivais.getAbilityDmg() + " dmg)",
				"Izvairīties", "Dziedēt (+20 HP)", "Padoties" };
		int izvele = JOptionPane.showOptionDialog(null,
				aktivais.getVards() + " (" + aktivais.getStatistikaRinda() + ")\n" + "Pretinieks: "
						+ pretinieks.getVards() + " (" + pretinieks.getStatistikaRinda() + ")\n" + "Izvēlies gājienu:",
				"Turnīra gājiens", JOptionPane.DEFAULT_OPTION, JOptionPane.PLAIN_MESSAGE,
				ieladetPokemonaIkonu(aktivais.getVards()), darbibas, darbibas[0]);
		if (izvele == -1) {
			JOptionPane.showMessageDialog(null, "Darbība atcelta: gājiens netika izvēlēts!", "Brīdinājums",
					JOptionPane.WARNING_MESSAGE);
			return null;
		}
		if (izvele == 0) {
			return aktivais.parastsSitiens(pretinieks);
		}
		if (izvele == 1) {
			return aktivais.uzbrukt(pretinieks);
		}
		// Ieslēdz sagatavošanos izvairīties uz nākamo pretinieka gājienu
		if (izvele == 2) {
			aktivais.setGatavsIzvairities(true);
			return aktivais.getVards() + " gatavojas izvairīties no nākamā uzbrukuma!";
		}
		if (izvele == 3) {
			return aktivais.dziedet();
		}
		return "PADODĀS";
	}

	// Vada cīņu pa raundiem starp diviem izvēlētiem Pokemoniem
	private static void rikotTurniru(ArrayList<Pokemons> pokemoni) {
		if (pokemoni == null || pokemoni.size() < 2) {
			JOptionPane.showMessageDialog(null, "Turnīram nepieciešami vismaz 2 Pokemoni!", "Brīdinājums",
					JOptionPane.WARNING_MESSAGE);
			return;
		}

		Pokemons p1 = izveletiesPokemonu(pokemoni, "Izvēlies 1. dalībnieku:");
		if (p1 == null) {
			return;
		}

		Pokemons p2 = izveletiesPokemonu(pokemoni, "Izvēlies 2. dalībnieku:");
		if (p2 == null) {
			return;
		}
		if (p1 == p2) {
			JOptionPane.showMessageDialog(null, "Jāizvēlas divi dažādi Pokemoni!", "Brīdinājums",
					JOptionPane.WARNING_MESSAGE);
			return;
		}

		StringBuilder gaita = new StringBuilder();
		Pokemons padevies = null;
		int raunds = 1;

		// Cīņa iet kamēr abi ir dzīvi un nav sasniegti 30 raundi
		while (p1.isDzivs() && p2.isDzivs() && raunds <= 30) {
			gaita.append("--- Raunds ").append(raunds).append(" ---\n");
			gaita.append(p1.getVards()).append(" (").append(p1.getStatistikaRinda()).append(")\n");
			gaita.append(p2.getVards()).append(" (").append(p2.getStatistikaRinda()).append(")\n");

			// 1. Pokemona gājiens
			String r1 = veiktTurniraGajienu(p1, p2);
			if (r1 == null) {
				return;
			}
			if ("PADODĀS".equals(r1)) {
				padevies = p1;
				gaita.append(p1.getVards()).append(" padevās!\n");
				break;
			}
			gaita.append(r1).append("\n");
			if (!p2.isDzivs()) {
				break;
			}

			// 2. Pokemona gājiens ja vēl ir dzīvs
			String r2 = veiktTurniraGajienu(p2, p1);
			if (r2 == null) {
				return;
			}
			if ("PADODĀS".equals(r2)) {
				padevies = p2;
				gaita.append(p2.getVards()).append(" padevās!\n");
				break;
			}
			gaita.append(r2).append("\n");
			raunds++;
		}

		// Nosakām uzvarētāju un izņemam zaudētāju no saraksta ja tas nomira cīņā
		Pokemons uzvaretajs = null;
		if (padevies == p1) {
			uzvaretajs = p2;
			gaita.append("\nUzvarētājs: ").append(p2.getVards()).append(" (").append(p1.getVards()).append(" padevās)");
		} else if (padevies == p2) {
			uzvaretajs = p1;
			gaita.append("\nUzvarētājs: ").append(p1.getVards()).append(" (").append(p2.getVards()).append(" padevās)");
		} else if (p1.isDzivs() && !p2.isDzivs()) {
			pokemoni.remove(p2);
			uzvaretajs = p1;
			gaita.append("\nUzvarētājs: ").append(p1.getVards());
			gaita.append("\n").append(p2.getVards()).append(" nomira un ir pazudis no saraksta!");
		} else if (p2.isDzivs() && !p1.isDzivs()) {
			pokemoni.remove(p1);
			uzvaretajs = p2;
			gaita.append("\nUzvarētājs: ").append(p2.getVards());
			gaita.append("\n").append(p1.getVards()).append(" nomira un ir pazudis no saraksta!");
		} else {
			gaita.append("\nCīņa beigusies bez izteikta uzvarētāja.");
		}

		if (uzvaretajs != null) {
			raditArIkonu(uzvaretajs, gaita.toString(), "Turnīra rezultāts");
		} else {
			JOptionPane.showMessageDialog(null, gaita.toString(), "Turnīra rezultāts", JOptionPane.PLAIN_MESSAGE);
		}
	}

	// Palīgfunkcija kas parāda sarakstu un atgriež izvēlēto Pokemonu
	private static Pokemons izveletiesPokemonu(ArrayList<Pokemons> pokemoni, String jautajums) {
		if (pokemoni == null || pokemoni.isEmpty()) {
			JOptionPane.showMessageDialog(null, "Nav neviena Pokemona, ko izvēlēties!", "Brīdinājums",
					JOptionPane.WARNING_MESSAGE);
			return null;
		}

		String[] varianti = new String[pokemoni.size()];
		for (int i = 0; i < pokemoni.size(); i++) {
			Pokemons p = pokemoni.get(i);
			varianti[i] = (i + 1) + ". " + p.getVards() + " (" + p.getStatistikaRinda() + ")";
		}

		Object izv = JOptionPane.showInputDialog(null, jautajums, "Pokemona izvēle", JOptionPane.PLAIN_MESSAGE, null,
				varianti, varianti[0]);

		if (izv == null) {
			JOptionPane.showMessageDialog(null, "Darbība atcelta: Pokemons netika izvēlēts!", "Brīdinājums",
					JOptionPane.WARNING_MESSAGE);
			return null;
		}

		for (int i = 0; i < varianti.length; i++) {
			if (varianti[i].equals(izv)) {
				return pokemoni.get(i);
			}
		}

		JOptionPane.showMessageDialog(null, "Izvēlēts nepareizs elements no saraksta!", "Brīdinājums",
				JOptionPane.WARNING_MESSAGE);
		return null;
	}

	// Nolasa līmeni un neļauj ievadīt tukšu lauku komatus/punktus nulli negatīvus skaitļus vai burtus
	private static Integer nolasitPozitivuSkaitli(String teksts) {
		while (true) {
			String ievade = JOptionPane.showInputDialog(null, teksts, "Līmeņa ievade", JOptionPane.PLAIN_MESSAGE);
			if (ievade == null) {
				JOptionPane.showMessageDialog(null, "Darbība atcelta: skaitlis netika ievadīts!", "Brīdinājums",
						JOptionPane.WARNING_MESSAGE);
				return null;
			}

			String tirs = ievade.trim();
			if (tirs.isEmpty()) {
				JOptionPane.showMessageDialog(null, "Ievades lauks nevar būt tukšs!", "Brīdinājums",
						JOptionPane.WARNING_MESSAGE);
				continue;
			}

			if (tirs.contains(",") || tirs.contains(".")) {
				JOptionPane.showMessageDialog(null, "Jāievada vesels skaitlis, nevis decimālskaitlis!", "Brīdinājums",
						JOptionPane.WARNING_MESSAGE);
				continue;
			}

			try {
				int skaitlis = Integer.parseInt(tirs);
				if (skaitlis <= 0) {
					JOptionPane.showMessageDialog(null, "Skaitlim jābūt lielākam par 0!", "Brīdinājums",
							JOptionPane.WARNING_MESSAGE);
					continue;
				}
				return skaitlis;
			} catch (NumberFormatException e) {
				JOptionPane.showMessageDialog(null, "Ievadīts nekorekts skaitlis vai teksts!", "Brīdinājums",
						JOptionPane.WARNING_MESSAGE);
			}
		}
	}

	// Parāda ziņojuma logu kopā ar Pokemona bildi
	private static void raditArIkonu(Pokemons p, String teksts, String virsraksts) {
		ImageIcon ikona = (p != null) ? ieladetPokemonaIkonu(p.getVards()) : null;
		JOptionPane.showMessageDialog(null, teksts, virsraksts, JOptionPane.PLAIN_MESSAGE, ikona);
	}

	// Meklē bildi mapē sprites un samazina uz 96x96 izmēru
	private static ImageIcon ieladetPokemonaIkonu(String vards) {
		if (vards == null || vards.trim().isEmpty()) {
			return null;
		}
		String base = "sprites/" + vards.trim().toLowerCase();
		String[] iespejamieFaili = { base + ".png.jpg", base + ".jpg", base + ".png" };

		for (String cels : iespejamieFaili) {
			File f = new File(cels);
			if (f.exists() && f.isFile()) {
				ImageIcon original = new ImageIcon(f.getPath());
				if (original.getIconWidth() > 0 && original.getIconHeight() > 0) {
					Image izmerotaBilde = original.getImage().getScaledInstance(96, 96, Image.SCALE_REPLICATE);
					return new ImageIcon(izmerotaBilde);
				}
			}
		}
		return null;
	}
}