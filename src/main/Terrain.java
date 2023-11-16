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

	public int numberOfAliveNeighbor(int row, int col) {
		int numberNeighbor = 0;
		
		for(int idxRow = row-1; idxRow<row+2; idxRow++) {
			for (int idxCol = col-1; idxCol < col+2; idxCol++) {
				try {
					if(this.getStatus(idxRow, idxCol)) {
						numberNeighbor++;
					}					
				} catch (IndexOutOfBoundsException e) {}
			}
		}
		return numberNeighbor;
	}
	
	@Override
	public String toString() {
		StringBuilder res = new StringBuilder(); 
		for (int i = 0; i < plateau.length; i++) {
			for (int j = 0; j < plateau.length; j++) {
				if(this.getStatus(i, j)) {
					res.append("X");
				}else {
					res.append(".");
				}
				res.append(" ");
			}
			res.append("\n");
		}
		return res.toString();
	}
}
