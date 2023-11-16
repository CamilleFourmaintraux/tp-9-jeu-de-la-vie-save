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

	public void initCells(int[][] cells) {
		for (int iCell = 0; iCell < cells.length; iCell++) {
			this.setStatus(cells[iCell][0], cells[iCell][1], true);
		}
	}

	public int numberOfAliveNeighbor(int i, int j) {
		// TODO Auto-generated method stub
		return 0;
	}
}
