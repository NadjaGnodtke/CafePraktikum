package business;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

import fileCreatorsGnodtke.ConcreteCsvReaderCreator;
import fileCreatorsGnodtke.ReaderCreatorGnodtke;
import fileCreatorsGnodtke.ReaderProductGnodtke;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.Scene;
import javafx.scene.control.Alert.AlertType;
import javafx.stage.Stage;
import ownUtil.MeldungsfensterAnzeiger;
import ownUtil.ObservableVonGnodtke;
import ownUtil.ObserverVonGnodtke;

public class CafesModel implements ObservableVonGnodtke {
	private Cafe cafe;
	// View Observer
	private static CafesModel theInstance;
	private ArrayList<ObserverVonGnodtke> observer = new ArrayList<ObserverVonGnodtke>();

	private CafesModel() {

	}

	public static CafesModel getInstance() {
		if (theInstance == null) {
			theInstance = new CafesModel();
			return theInstance;
		}
		return theInstance;
	}

	public void leseAusCsvDatei(String typ) throws IOException {
		ReaderCreatorGnodtke rc = new ConcreteCsvReaderCreator();
		ReaderProductGnodtke reader = rc.factoryMethod(typ);

		String[] zeile = reader.leseAusDatei();
		// this.cafe = new Cafe(zeile[0], Float.parseFloat(zeile[1]),
		// Float.parseFloat(zeile[2]), zeile[3], zeile[4].split("_"))

		this.cafe = new Cafe(zeile[0], zeile[1], (zeile[2]), zeile[3], zeile[4].split("_"));
		reader.schliesseDatei();
		notifyObserver();

	}

	public void leseAusTxtDatei(String typ) throws IOException {
		ReaderCreatorGnodtke rc = new ConcreteCsvReaderCreator();
		ReaderProductGnodtke reader = rc.factoryMethod(typ);

		String[] zeile = reader.leseAusDatei();
		// this.cafe = new Cafe(zeile[0], Float.parseFloat(zeile[1]),
		// Float.parseFloat(zeile[2]), zeile[3], zeile[4].split("_"))

		this.cafe = new Cafe(zeile[0], zeile[1], (zeile[2]), zeile[3], zeile[4].split("_"));
		reader.schliesseDatei();
		notifyObserver();

	}

	public void setCafe(Cafe cafe) {
		this.cafe = cafe;
		notifyObserver();
	}

	public Cafe getCafe() {
		return cafe;
	}

	public void schreibeCafesInCsvDatei() throws IOException {

		BufferedWriter aus = new BufferedWriter(new FileWriter("cafesAusgabe.csv", true));
		aus.write(this.cafe.gibCafeZurueck(';'));
		aus.close();
	}

	@Override
	public void addObserver(ObserverVonGnodtke obs) {
		// TODO Auto-generated method stub
		observer.add(obs);
	}

	@Override
	public void removeObserver(ObserverVonGnodtke obs) {
		// TODO Auto-generated method stub
		observer.remove(obs);
	}

	@Override
	public void notifyObserver() {
		// TODO Auto-generated method stub
		for (ObserverVonGnodtke o : observer) {
			o.update();
		}
	}

}

//BufferedReader ein = new BufferedReader(new FileReader("Cafe.csv"));
//	String[] zeile = ein.readLine().split(";");
//	this.cafe = new Cafe(zeile[0], 
//		zeile[1], 
//		zeile[2], 
//		zeile[3], 
//		zeile[4].split("_"));
//		ein.close();
// nur 3 Klassen 