package main;

public class Terrain {
	
	final char ALIVE_CELL_CHAR = 'X';
	final char DEAD_CELL_CHAR = '.';
	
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

	public int numberOfAliveNeighbor(int row, int col,boolean[][] previousGen) {
		int numberNeighbor = 0;
		
		for(int idxRow = row-1; idxRow<row+2; idxRow++) {
			for (int idxCol = col-1; idxCol < col+2; idxCol++) {
				try {
					if(previousGen[idxRow][idxCol]) {
						numberNeighbor++;
					}					
				} catch (IndexOutOfBoundsException e) {
					//Outside the map, so no neighbor
				}
			}
		}
		
		if(this.getStatus(row, col)) {
			numberNeighbor--;
		}
		
		return numberNeighbor;
	}

	public void updateCellStatus(int row, int col,boolean[][] previousGen) {
		int nbAliveNeighbor = this.numberOfAliveNeighbor(row, col, previousGen);
		if(nbAliveNeighbor>=2 && nbAliveNeighbor<=3) {
			if(!previousGen[row][col]) {
				if(nbAliveNeighbor==3) {
					this.setStatus(row, col, true);
				}
			}
		}else {
			this.setStatus(row, col, false);
		}
	}

	public void updatePlateau(boolean[][] previousGen) {
		for (int idxRow = 0; idxRow < plateau.length; idxRow++) {
			for (int idxCol = 0; idxCol < plateau[idxRow].length; idxCol++) {
				this.updateCellStatus(idxRow, idxCol,previousGen);
			}
		}
	}
	
	@Override
	public String toString() {
		StringBuilder res = new StringBuilder(); 
		for (int idxRow = 0; idxRow < plateau.length; idxRow++) {
			for (int idwCol = 0; idwCol < plateau.length; idwCol++) {
				if(this.getStatus(idxRow, idwCol)) {
					res.append(ALIVE_CELL_CHAR);
				}else {
					res.append(DEAD_CELL_CHAR);
				}
				res.append(" ");
			}
			res.append("\n");
		}
		return res.toString();
	}
	
	public boolean sameGeneration(boolean[][] previousGen) {
		for (int idxRow = 0; idxRow < plateau.length; idxRow++) {
			for (int idxCol = 0; idxCol < plateau[idxRow].length; idxCol++) {
				if( this.plateau[idxRow][idxCol] != previousGen[idxRow][idxCol] ) {
					return false;
				}
			}
		}
		return true;
	}
	
	public void copyGeneration(boolean[][] previousGen) {
		for (int idxRow = 0; idxRow < plateau.length; idxRow++) {
			for (int idxCol = 0; idxCol < plateau[idxRow].length; idxCol++) {
				previousGen[idxRow][idxCol]=this.getStatus(idxRow, idxCol);
			}
		}
	}
	
}
