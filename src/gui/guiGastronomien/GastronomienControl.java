package gui.guiGastronomien;

import business.CafesModel;
import javafx.stage.Stage;

public class GastronomienControl {
	private GastronomienView gastronomienView;
	private CafesModel cafesModel;

	public GastronomienControl(Stage primaryStage) {
		this.cafesModel = CafesModel.getInstance();
		this.gastronomienView = new GastronomienView(this, primaryStage, cafesModel);
	}
}
