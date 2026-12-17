package de.tum.cit.fop;

public class HermesWarehouse {
    public static <T> Package <T> packPackage(T item ){
        return new Package<>(item);}
        public static <T> T unpackPackage(Package<T> returnedPackage) {
            return returnedPackage.getItem();
        }
    }


