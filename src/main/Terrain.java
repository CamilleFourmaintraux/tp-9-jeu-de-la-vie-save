package main;

public class Terrain {
	public boolean[][] plateau;
	
	public Terrain(int height, int lentgh) {
		this.plateau = new boolean[height][lentgh];
	}
	
	public boolean getStatus(int row, int col) {
		return plateau[row][col];
	}

	public void setStatus(int row, int col, boolean newStatus) {
		this.plateau[row][col]=newStatus;
	}

	public void initCells(int[][] is) {
		for (int i = 0; i < is.length; i++) {
			this.setStatus(is[i][0], is[i][1], true);
		}
	}
}
