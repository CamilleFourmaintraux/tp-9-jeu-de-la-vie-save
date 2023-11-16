package main;

import javafx.application.Application;
import javafx.scene.Group;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;

public class JeuDeLaVieIHM extends Application{
	boolean enCours=true;
	int cptGeneration=1;
	
	public static void main(String[] args) {
		launch(args);
	}

	@Override
	public void start(Stage stage) throws Exception {
		Terrain terrain = new Terrain(10,10);
		int[][] initCells = new int[][] {{1,2},{4,5},{3,2},{2,0},{1,1},{0,4},{3,3},{4,1}};
		boolean[][] previousGen = new boolean[10][10];
		terrain.initCells(initCells);
		
		Group group = new Group();
		BorderPane bp = new BorderPane(group);
		bp.setTop(new Label("Jeu de la vie:"));
		
		for (int idxRow = 0; idxRow < terrain.plateau.length; idxRow++) {
			for (int idxCol = 0; idxCol < terrain.plateau[idxRow].length; idxCol++) {
				Rectangle r = new Rectangle(idxRow*50, idxCol*50, 50, 50);
				if(terrain.getStatus(idxRow, idxCol)) {
					r.setFill(Color.RED);
				}else {
					r.setFill(Color.BLACK);
				}
				group.getChildren().add(r);
				
			}
		}
		
		
		
		Scene scene = new Scene(bp);
		stage.setScene(scene);
		stage.show();
		
		scene.setOnMouseClicked(e->{
			enCours=((!terrain.sameGeneration(previousGen)) && cptGeneration<10);
			if(enCours) {
				System.out.println("Generation "+cptGeneration+" : ");
				System.out.println(terrain);
				terrain.copyGeneration(previousGen);
				terrain.updatePlateau(previousGen);
				cptGeneration++;
				for(Node n : group.getChildren()) {
					Rectangle r = (Rectangle)n;
					int row=(int)r.getY()/50;
					int col=(int)r.getX()/50;
					if(terrain.getStatus(row, col)) {
						r.setFill(Color.RED);
					}else {
						r.setFill(Color.BLACK);
					}
				}
			}else {
				stage.close();
			}
			
		});
		
	}
}
