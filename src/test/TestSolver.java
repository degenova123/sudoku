package test;

//import static org.junit.Assert.assertThrows;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertNotSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.Arrays;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

// Make sure that the imports are correct.
import solver.Solver;
import solver.SudokuSolver;

public class TestSolver {
	private SudokuSolver solver;
	
	/**
	 * Runs before each test and creates a new instance of the solver class.
	 * */
	@BeforeEach public void setUp() {
		// Make sure you use the correct class of your solver.
		this.solver = new Solver();
	}
	
	/**
	 * Runs after each test and destorys the instance of the solver class.
	 */
	@AfterEach public void tearDown() {
		this.solver = null;
	}
	
	/**
	 * Tests that the setGrid method doesn't throw 
	 * an exception when everything is correct.
	 * */
	@Test public void testSetGridNotThrows() {
		int[][] board = new int[][] {
			{ 0, 0, 8, 0, 0, 9, 0, 6, 2 },
			{ 0, 0, 0, 0, 0, 0, 0, 0, 5 },
			{ 1, 0, 2, 5, 0, 0, 0, 0, 0 },
			{ 0, 0, 0, 2, 1, 0, 0, 9, 0 },
			{ 0, 5, 0, 0, 0, 0, 6, 0, 0 },
			{ 6, 0, 0, 0, 0, 0, 0, 2, 8 },
			{ 4, 1, 0, 6, 0, 8, 0, 0, 0 },
			{ 8, 6, 0, 0, 3, 0, 1, 0, 0 },
			{ 0, 0, 0, 0, 0, 0, 4, 0, 0 }
		};
			
		assertDoesNotThrow(
			() -> solver.setGrid(board),
			"Solver::setGrid shouldn't throw an exception if everything is in range [1..9]."
		);
	}
	
	/**
	 * Tests that the setGrid method does throw 
	 * an exception when something is wrong.
	 * */
	@Test public void testSetGridThrows() {
		int[][] board = new int[][] {
			{ 0, 0, 8, 0, 0, 9, 0, 6, 10 },
			{ 0, 0, 0, 0, 0, 0, 0, 4, 5 },
			{ 1, 0, 2, 5, 0, 0, 0, 0, 0 },
			{ 0, 0, 0, 2, 1, 0, 124, 9, 0 },
			{ 0, 5, 0, 0, 0, 0, 6, -3, 0 },
			{ 6, 0, 0, 0, 0, 0, 0, 2, 8 },
			{ 4, 1, 0, 6, 0, 8, 0, 0, 0 },
			{ 8, 6, 0, 0, 3, 0, 1, 0, 0 },
			{ 0, 0, 0, 0, 0, 0, 4, 0, 0 }
		};
			
		assertThrows(
			IllegalArgumentException.class, () -> solver.setGrid(board),
			"Solver::setGrid should thrown an exception if any number is out of bounds."
		);
			
		
		assertThrows(
			IllegalArgumentException.class, () -> solver.setGrid(new int[8][9]),
			"Solver::setGrid should thrown an exception if wrong dimension."
		);
			
		assertThrows(
			IllegalArgumentException.class, () -> solver.setGrid(new int[9][10]),
			"Solver::setGrid should thrown an exception if wrong dimension."
		);
	}
	
	/**
	 * Tests that solve doesn't modify the matrix that is
	 * provided to setGrid.
	 * */
	@Test public void testNoExternalModificationSet() {
		int[][] board = new int[][] {
			{ 0, 0, 8, 0, 0, 9, 0, 6, 2 },
			{ 0, 0, 0, 0, 0, 0, 0, 0, 5 },
			{ 1, 0, 2, 5, 0, 0, 0, 0, 0 },
			{ 0, 0, 0, 2, 1, 0, 0, 9, 0 },
			{ 0, 5, 0, 0, 0, 0, 6, 0, 0 },
			{ 6, 0, 0, 0, 0, 0, 0, 2, 8 },
			{ 4, 1, 0, 6, 0, 8, 0, 0, 0 },
			{ 8, 6, 0, 0, 3, 0, 1, 0, 0 },
			{ 0, 0, 0, 0, 0, 0, 4, 0, 0 }
		};
		
		int[][] board2 = new int[][] {
			{ 0, 0, 8, 0, 0, 9, 0, 6, 2 },
			{ 0, 0, 0, 0, 0, 0, 0, 0, 5 },
			{ 1, 0, 2, 5, 0, 0, 0, 0, 0 },
			{ 0, 0, 0, 2, 1, 0, 0, 9, 0 },
			{ 0, 5, 0, 0, 0, 0, 6, 0, 0 },
			{ 6, 0, 0, 0, 0, 0, 0, 2, 8 },
			{ 4, 1, 0, 6, 0, 8, 0, 0, 0 },
			{ 8, 6, 0, 0, 3, 0, 1, 0, 0 },
			{ 0, 0, 0, 0, 0, 0, 4, 0, 0 }
		};
		
		solver.setGrid(board);
		solver.solve();
		assertTrue(
			Arrays.deepEquals(board, board2),
			"Solver::setGrid should copy the elements of the board and not the references to the arrays. " +
			"After Solver:solve the provided board should stay the same."
		);
	}
	
	/**
	 * Test that setGrid and getGrid does a deep copy.
	 * */
	@Test public void testSetAndGetGrid() {
		int[][] board = new int[][] {
			{ 0, 0, 8, 0, 0, 9, 0, 6, 2 },
			{ 0, 0, 0, 0, 0, 0, 0, 0, 5 },
			{ 1, 0, 2, 5, 0, 0, 0, 0, 0 },
			{ 0, 0, 0, 2, 1, 0, 0, 9, 0 },
			{ 0, 5, 0, 0, 0, 0, 6, 0, 0 },
			{ 6, 0, 0, 0, 0, 0, 0, 2, 8 },
			{ 4, 1, 0, 6, 0, 8, 0, 0, 0 },
			{ 8, 6, 0, 0, 3, 0, 1, 0, 0 },
			{ 0, 0, 0, 0, 0, 0, 4, 0, 0 }
		};
		
		solver.setGrid(board);
		int[][] board2 = solver.getGrid();
		
		assertNotSame(board, board2, "Solver::getGrid and Solver::setGrid should do a deep copy of the matrix.");
		for (int i = 0; i < board.length; i++) {
			assertNotSame(
				board[i], board2[i],
				"Solver:getGrid and Solver:setGrid shoud do a deep copy of the matrix, meaning the internal arrays should also be copied."
			);
		}
	}
	
	/**
	 * Makes sure that consecutive calls to getGrid yields different copies of the board.
	 * */
	@Test public void getGridConsecutiveCalls() {
		int[][] board = new int[][] {
			{ 0, 0, 8, 0, 0, 9, 0, 6, 2 },
			{ 0, 0, 0, 0, 0, 0, 0, 0, 5 },
			{ 1, 0, 2, 5, 0, 0, 0, 0, 0 },
			{ 0, 0, 0, 2, 1, 0, 0, 9, 0 },
			{ 0, 5, 0, 0, 0, 0, 6, 0, 0 },
			{ 6, 0, 0, 0, 0, 0, 0, 2, 8 },
			{ 4, 1, 0, 6, 0, 8, 0, 0, 0 },
			{ 8, 6, 0, 0, 3, 0, 1, 0, 0 },
			{ 0, 0, 0, 0, 0, 0, 4, 0, 0 }
		};
		
		solver.setGrid(board);
		int[][] board2 = solver.getGrid();
		assertNotSame(board, board2, "Solver::getGrid and Solver::setGrid should do a deep copy of the matrix.");
		for (int i = 0; i < board.length; i++) {
			assertNotSame(
				board[i], board2[i],
				"Solver:getGrid and Solver:setGrid shoud do a deep copy of the matrix, meaning the internal arrays should also be copied."
			);
		}
		
		int[][] board3 = solver.getGrid();
		assertNotSame(board2, board3, "Solver::getGrid consecutive calls to getGrid should be copies and not the same copy.");
		for (int i = 0; i < board.length; i++) {
			assertNotSame(
				board2[i], board3[i],
				"Solver:getGrid consecutive calls should be deepcopies of the matrix."
			);
		}
	}
	
	/**
	 * Tests that the copies of the arrays from getGrid and setGrid 
	 * are correct.
	 * */
	@Test public void testCorrectCopies() {
		int[][] board = new int[][] {
			{ 0, 0, 8, 0, 0, 9, 0, 6, 2 },
			{ 0, 0, 0, 0, 0, 0, 0, 0, 5 },
			{ 1, 0, 2, 5, 0, 0, 0, 0, 0 },
			{ 0, 0, 0, 2, 1, 0, 0, 9, 0 },
			{ 0, 5, 0, 0, 0, 0, 6, 0, 0 },
			{ 6, 0, 0, 0, 0, 0, 0, 2, 8 },
			{ 4, 1, 0, 6, 0, 8, 0, 0, 0 },
			{ 8, 6, 0, 0, 3, 0, 1, 0, 0 },
			{ 0, 0, 0, 0, 0, 0, 4, 0, 0 }
		};
		
		solver.setGrid(board);
		assertTrue(Arrays.deepEquals(
			board, solver.getGrid()), "Solver::getGrid and Solver::setGrid should copy the elements."
		);
	}


	// egna tester	
	@Test public void testSetOutOfBounds() {
		assertThrows(IndexOutOfBoundsException.class, () -> solver.set(9,2,3));
		assertThrows(IndexOutOfBoundsException.class, () -> solver.set(2,9,3));		
		assertThrows(IndexOutOfBoundsException.class, () -> solver.set(-1,2,3));
		assertThrows(IndexOutOfBoundsException.class, () -> solver.set(2,-1,3));
	}
	
	@Test public void testSetInvalidDigit() {
		assertThrows(IllegalArgumentException.class, () -> solver.set(1,2,10));
		assertThrows(IllegalArgumentException.class, () -> solver.set(1,2,-1));		
	}

	@Test public void testGetOutOfBounds() {
		assertThrows(IndexOutOfBoundsException.class, () -> solver.get(9,1));
		assertThrows(IndexOutOfBoundsException.class, () -> solver.get(1,9));
		assertThrows(IndexOutOfBoundsException.class, () -> solver.get(-1,1));		
		assertThrows(IndexOutOfBoundsException.class, () -> solver.get(1,-1));
	}

	@Test public void testClear() {
		solver.set(1,2,3);
		solver.set(3,2,1);
		solver.clear(1,2);
		assertEquals(0, solver.get(1,2));
		assertEquals(1,solver.get(3,2));
	}

	@Test public void testClearOutOfBounds() {
		assertThrows(IndexOutOfBoundsException.class, () -> solver.clear(9,1));
		assertThrows(IndexOutOfBoundsException.class, () -> solver.clear(1,9));
	}

	@Test public void testAllClear() {
		solver.set(0,0,1);
		solver.set(0,8,1);
		solver.set(8,0,1);
		solver.set(8,8,3);

		solver.clearAll();

		for (int r = 0; r < 9; r++) {
			for (int c = 0; c < 9; c++) {
				assertEquals(0 , solver.get(r,c));
			}
		}
	}

	@Test public void testIsValidOutOfBounds() {
		assertThrows(IndexOutOfBoundsException.class, () -> solver.isValid(10,1));
		assertThrows(IndexOutOfBoundsException.class, () -> solver.isValid(1,10));
	}

	@Test public void testIsValidSameRegion() {
		solver.set(1,1,1);
		assertTrue(solver.isValid(1,1));
		solver.set(2,2,1);
		assertFalse(solver.isValid(1,1));		
		assertFalse(solver.isValid(2,2));
	}

	@Test public void testIsValidSameRow() {
		solver.set(0,0,1);
		assertTrue(solver.isValid(0,0));
		solver.set(0,8,1);
		assertFalse(solver.isValid(0,0));		
		assertFalse(solver.isValid(0,8));
	}

	@Test public void testIsValidSameCol() {
		solver.set(0,0,1);
		assertTrue(solver.isValid(0,0));
		solver.set(8,0,1);
		assertFalse(solver.isValid(0,0));		
		assertFalse(solver.isValid(8,0));
	}

	@Test public void testIsAllValidSameRegion() {
		solver.set(1,1,1);
		assertTrue(solver.isAllValid());
		solver.set(2,2,1);
		assertFalse(solver.isAllValid());
	}

	@Test public void testIsAllValidSameRow() {
		solver.set(0,0,1);
		assertTrue(solver.isAllValid());
		solver.set(0,8,1);
		assertFalse(solver.isAllValid());
	}

	@Test public void testIsAllValidSameCol() {
		solver.set(0,0,1);
		assertTrue(solver.isAllValid());
		solver.set(8,0,1);
		assertFalse(solver.isAllValid());
	}
//			testar typfall */

	@Test public void testSolveEmpty() {
		solver.clearAll();
		assertTrue(solver.solve());
		assertTrue(solver.isAllValid());
		//kollar att lösning inte returnerar med noll
		for (int[] row: solver.getGrid()) {
			for (int i : row) {
				assertTrue(i >= 1 && i <= 9);
			}
		}
	}

	@Test public void testSolveFig1() {
		int[][] figure1 = new int[][] {
			{ 0, 0, 8, 0, 0, 9, 0, 6, 2 },
			{ 0, 0, 0, 0, 0, 0, 0, 0, 5 },
			{ 1, 0, 2, 5, 0, 0, 0, 0, 0 },
			{ 0, 0, 0, 2, 1, 0, 0, 9, 0 },
			{ 0, 5, 0, 0, 0, 0, 6, 0, 0 },
			{ 6, 0, 0, 0, 0, 0, 0, 2, 8 },
			{ 4, 1, 0, 6, 0, 8, 0, 0, 0 },
			{ 8, 6, 0, 0, 3, 0, 1, 0, 0 },
			{ 0, 0, 0, 0, 0, 0, 4, 0, 0 }
		};
		solver.setGrid(figure1);
		assertTrue(solver.solve());
    	int[][] expected = {
			{ 5, 4, 8, 1, 7, 9, 3, 6, 2 },
			{ 3, 7, 6, 8, 2, 4, 9, 1, 5 },
			{ 1, 9, 2, 5, 6, 3, 8, 7, 4 },
			{ 7, 8, 4, 2, 1, 6, 5, 9, 3 },
			{ 2, 5, 9, 3, 8, 7, 6, 4, 1 },
			{ 6, 3, 1, 9, 4, 5, 7, 2, 8 },
			{ 4, 1, 5, 6, 9, 8, 2, 3, 7 },
			{ 8, 6, 7, 4, 3, 2, 1, 5, 9 },
			{ 9, 2, 3, 7, 5, 1, 4, 8, 6 }
		};
    	assertTrue(Arrays.deepEquals(expected, solver.getGrid()));
	}

	@Test public void testSolveDuplicateInRow() {
		solver.set(0,0,1);
		solver.set(0,8,1);
		assertFalse(solver.solve());

	}
		@Test public void testSolveDuplicateInCol() {
		solver.set(0,0,1);
		solver.set(8,0,1);
		assertFalse(solver.solve());

	}
		@Test public void testSolveDuplicateInRegion() {
		solver.set(0,0,1);
		solver.set(2,2,1);
		assertFalse(solver.solve());
	}

	@Test public void testSolveImpossibleSolution() {
		for (int c = 0; c < 8; c++) {
			solver.set(0, c, c + 1);
		}
		solver.set(1,8,9);
		assertTrue(solver.isAllValid());
		assertFalse(solver.solve());
	}
}
