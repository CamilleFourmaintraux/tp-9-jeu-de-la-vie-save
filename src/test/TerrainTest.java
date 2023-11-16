package test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;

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
	
	
	
}
