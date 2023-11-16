package main;

import java.util.Iterator;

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

	public int numberOfAliveNeighbor(int y, int x) {
		int cpt = 0;
		for(int i = y-1; i<y+2; i++) {
			for (int j = x-1; x < plateau.length; j++) {
				if(this.getStatus(y, x)) {
					cpt++;
				}
			}
		}
		return cpt;
	}
}
