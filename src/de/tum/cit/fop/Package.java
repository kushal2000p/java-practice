package de.tum.cit.fop;

public class Package<T> {
 final private T item;//pakage t

    public Package(T item) {
        this.item = item;
    }

    public T getItem() {
        return item;
    }
}

