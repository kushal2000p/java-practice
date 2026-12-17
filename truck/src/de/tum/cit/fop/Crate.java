package de.tum.cit.fop;

public class Crate<T> {
    private int quantity;
    private T content;

    public Crate(int quantity, T content) {
        this.quantity = quantity;
        this.content = content;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public T getContent() {
        return content;
    }

    public void setContent(T content) {
        this.content = content;
    }
}
