package main;

public class Terrain {
	public boolean[][] plateau;
	
	public Terrain(int height, int lentgh) {
		this.plateau = new boolean[height][lentgh];
	}
	
	public boolean getStatus(int row, int col) {
		return plateau[row][col];
	}

	public void setStatus(int i, int j, boolean b) {
		// TODO Auto-generated method stub
		
	}
}
