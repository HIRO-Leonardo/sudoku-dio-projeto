package model;

public class Space {
    private Integer actual;
    private final int expectded;
    private final boolean fixed;

    public Space(int expectded, boolean fixed) {
        this.expectded = expectded;
        this.fixed = fixed;
        if (fixed){
            actual = expectded;
        }
    }

    public Integer getActual() {
        return actual;
    }

    public void setActual(Integer actual) {
        if (fixed) return;
        this.actual = actual;
    }

    public void clearSpace(){
        setActual(null);
    }

    public int getExpectded() {
        return expectded;
    }

    public boolean isFixed() {
        return fixed;
    }
}
