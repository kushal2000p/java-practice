package de.tum.cit.fop;

import java.util.ArrayList;
import java.util.List;

public class StorageTruck<T> extends Vehicle<T> {
    private List<Crate<T>> crates;

    public StorageTruck() {
        super();
        this.crates = new ArrayList<>();
        this.capacity = 100;
        this.vehicleType = VehicleType.DELIVERY;
    }

    public void load(Crate<T> crate) {
        if (!crates.isEmpty()) {
            Class<?> existingType =
                    crates.get(0).getContent().getClass();

            Class<?> incomingType =
                    crate.getContent().getClass();

            if (!existingType.equals(incomingType)) {
                throw new IllegalArgumentException();
            }
        }

        crates.add(crate);
    }

    public Crate<T> unload() {
        if (crates.isEmpty()) {
            throw new IllegalStateException();
        }

        return crates.remove(crates.size() - 1);
    }
}