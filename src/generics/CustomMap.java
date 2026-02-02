package generics;

public class CustomMap <K,V>{
    private K key;
    private V value;

    public void put(K key, V value){
        this.key = key;
        this.value = value;

    }
    public V getValue(K key){
        if(this.key == key){
            return value;
        }
        return null;
    }

    @Override
    public String toString() {
        return "CustomMap{" +
                "key=" + key +
                ", value=" + value +
                '}';
    }
}
