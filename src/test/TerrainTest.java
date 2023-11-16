package test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertThrows;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

import main.Terrain;

public class TerrainTest {
	Terrain terrain;
	int[][] cells_for_test = new int[][] {{1,2},{4,5},{3,2},{2,0}};
	
	@Test
	public void test_constructor_Terrain(){
		terrain = new Terrain(10,10);
		
		assertEquals(terrain.plateau.length,10);
		assertEquals(terrain.plateau[0].length,10);
	}
	
	@Test
	public void test_getter_status_dead(){
		terrain = new Terrain(10,10);
		
		assertFalse(terrain.getStatus(1,2));
	}
	
	@Test
	public void test_getter_exception() {
		terrain = new Terrain(10,10);
		
		assertThrows(IndexOutOfBoundsException.class, () -> terrain.getStatus(12,11));
	}
	
	@Test
	public void test_getter_status_alive(){
		terrain = new Terrain(10,10);
		terrain.setStatus(1,2,true);
		
		assertTrue(terrain.getStatus(1,2));
	}
	
	@Test
	public void test_set_status() {
		terrain = new Terrain(10,10);
		terrain.setStatus(4,5,true);
		terrain.setStatus(1, 2, false);
		
		assertTrue(terrain.getStatus(4, 5));
		assertFalse(terrain.getStatus(1,2));
	}
	
	@Test
	public void test_init_cells() {
		terrain = new Terrain(10,10);
		terrain.initCells(cells_for_test);
		
		assertTrue(terrain.getStatus(4, 5));
		assertTrue(terrain.getStatus(1, 2));
		assertTrue(terrain.getStatus(3, 2));
	}
	
	@Test
	public void test_number_of_alive_neighbor() {
		terrain = new Terrain(10,10);
		terrain.initCells(cells_for_test);
		boolean[][] previousGen = new boolean[10][10];
		terrain.copyGeneration(previousGen);
		
		assertEquals(2,terrain.numberOfAliveNeighbor(2,2,previousGen));
		assertEquals(0,terrain.numberOfAliveNeighbor(9,9,previousGen));
		assertThrows(IndexOutOfBoundsException.class, () -> terrain.numberOfAliveNeighbor(12,11,previousGen));
	}
	
	@Test
	public void test_to_string() {
		terrain = new Terrain(3,3);
		terrain.initCells(new int[][] {{0,0},{1,1},{2,2}});
		
		String display = terrain.toString();
		String expected = "X . . \n" + ". X . \n" + ". . X \n";
		
		assertEquals(expected,display);
	}
	
	@Test
	public void test_update_Cell_status() {
		terrain = new Terrain(10,10);
		terrain.initCells(cells_for_test);
		boolean[][] previousGen = new boolean[10][10];
		terrain.copyGeneration(previousGen);
		
		terrain.updateCellStatus(2,1,previousGen);
		assertTrue(terrain.getStatus(2,1));
		terrain.updateCellStatus(4,5,previousGen);
		assertFalse(terrain.getStatus(4, 5));
	}
	
	@Test
	public void test_update_Plateau() {
		terrain = new Terrain(10,10);
		terrain.initCells(new int[][] {{1,2},{4,5},{3,2},{2,0},{1,1},{0,4},{3,3},{4,1}});
		boolean[][] previousGen = new boolean[10][10];
		terrain.copyGeneration(previousGen);
		terrain.updatePlateau(previousGen);
		assertTrue(terrain.getStatus(2, 3));
		assertFalse(terrain.getStatus(4, 5));
		assertTrue(terrain.getStatus(3, 1));
		assertFalse(terrain.getStatus(0, 4));
	}
	
	
}
