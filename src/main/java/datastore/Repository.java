package datastore;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.function.Function;

public class Repository<T extends Repository.IDable<V>, V> {
    private final List<T> records = new ArrayList<>();

    public static <T, V> V encrypt (T data, Function<T, V> func) {
        return func.apply(data);
    }

    interface IDable<U> {
        U id();
    }

    public List<T> findAll() {
        return records;
    }

    public T save(T record) {
        records.add(record);
        return record;
    }

    public Optional<T> findById(V id) {
        return records.stream()
                .filter(p -> p.id().equals(id))
                .findFirst();
    }

    //Exercise 1.10 on Leftovers
    public boolean deleteById(V id) {
        return records.removeIf(p -> p.id().equals(id));
    }

    //Exercise 1.9 on Leftovers
    public static <T extends Comparable<T>> T largest(List<T> items) {
        T obj;
        if(items != null) {
            obj = items.get(0);
            for(T item : items) {
                if(obj.compareTo(item) < 0) {
                    obj = item;
                }
            }
        } else {
            obj = null;
        }
        return obj;
    }

}
