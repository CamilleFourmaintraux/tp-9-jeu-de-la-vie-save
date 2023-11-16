package test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

import main.Terrain;

public class TerrainTest {
	Terrain terrain;
	
	@Test
	public void test_constructor_Terrain(){
		terrain = new Terrain(10,10);
		assertEquals(terrain.plateau.length,10);
		assertEquals(terrain.plateau[0].length,10);
	}
	
	@Test
	public void test_getter_status_dead(){
		terrain = new Terrain(10,10);
		boolean status = terrain.getStatus(1,2);
		assertFalse(status);
	}
	
	@Test
	public void test_getter_status_alive(){
		terrain = new Terrain(10,10);
		terrain.setStatus(1,2,true);
		boolean status = terrain.getStatus(1,2);
		assertTrue(status);
	}
	
	@Test
	public void test_set_status() {
		terrain = new Terrain(10,10);
		terrain.setStatus(4,5,true);
		terrain.setStatus(1, 2, false);
		
		boolean statusAlive = terrain.getStatus(4, 5);
		assertTrue(statusAlive);
		
		boolean statusDead = terrain.getStatus(1,2);
		assertFalse(statusDead);
	}
	
	@Test
	public void test_init_cells() {
		terrain = new Terrain(10,10);
		terrain.initCells(new int[][] {{1,2},{4,5},{3,2}});
		boolean statusAlive = terrain.getStatus(4, 5);
		assertTrue(statusAlive);
		
		boolean statusDead = terrain.getStatus(1,2);
		assertFalse(statusDead);
	}
	
	
	
}
