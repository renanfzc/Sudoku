package Sudoku.Models;

public class Space {
	
	private Integer actual;
	private final int expected;
	private final boolean fixed;
	
	public Space(final int expected, final boolean fixed) {
		this.expected = expected;
		this.fixed = fixed;
		if(fixed) {
			actual = expected;
		}
	}

	public Integer getActual() {
		return actual;
	}

	public void setActual(Integer actual) {
		if(fixed) return; // verifica se posição for fixa, não deixa alterar
		this.actual = actual;
	}
	
	public void clearSparce() {
		setActual(null);
	}

	public int getExpected() {
		return expected;
	}

	public boolean isFixed() {
		return fixed;
	}
	
	
	
}
