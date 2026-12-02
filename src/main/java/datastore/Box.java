package datastore;

//Exercise 1.7 on Leftovers
public class Box<T> {
    private T item;

    public void put (T item){
        this.item = item;
    }

    public T get() {
        return item;
    }

}
