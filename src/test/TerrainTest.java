package test;

import static org.junit.Assert.assertEquals;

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
}
