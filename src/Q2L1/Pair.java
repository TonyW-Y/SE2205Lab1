package Q2L1;

public class Pair<K> {
    // 2 private data types
    private K first;
    private K second;

    public Pair(){
        this.first = null;
        this.second = null;
    }

    //set pair method
    public void setPair(K first, K second){
        this.first = first;
        this.second = second;
    }

    //reverse method
    public void reversePair(){
        K temp = first; // temporary variable
        first = second;
        second = temp;
    }

    // to string method
    @Override
    public String toString() {
        return "[" + first + ", " + second + "]";
    }
}

