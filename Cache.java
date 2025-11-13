import java.util.LinkedList;

public class Cache<T> {
    private final int maxSize;
    private final LinkedList<T> items;
    
    public Cache(int maxSize) {
        if (maxSize <= 0) {
            throw new IllegalArgumentException("Max size must be positive");
        }
        this.maxSize = maxSize;
        this.items = new LinkedList<>();
    }
    
    // Добавляет элемент в кэш
    public void add(T item) {
        if (item == null) {
            throw new IllegalArgumentException("Item cannot be null");
        }
        
        // Удаляем элемент если он уже есть (чтобы обновить его позицию)
        items.remove(item);
        
        // Добавляем в конец (самый новый)
        items.addLast(item);
        
        // Если превысили размер - удаляем самый старый (первый)
        if (items.size() > maxSize) {
            items.removeFirst();
        }
    }
    
    // Удаляет элемент из кэша
    public boolean remove(T item) {
        return items.remove(item);
    }
    
    // Проверяет существование элемента в кэше
    public boolean exists(T item) {
        return items.contains(item);
    }
    
    // Возвращает первый (самый старый) элемент
    public T getFirst() {
        return items.isEmpty() ? null : items.getFirst();
    }
    
    // Возвращает последний (самый новый) элемент
    public T getLast() {
        return items.isEmpty() ? null : items.getLast();
    }
    
    // Возвращает элемент по индексу
    public T getItemByIndex(int i) {
        if (i < 0 || i >= items.size()) {
            return null;
        }
        return items.get(i);
    }
    
    // Дополнительный метод для получения размера
    public int size() {
        return items.size();
    }
    
    // Дополнительный метод для проверки пустоты
    public boolean isEmpty() {
        return items.isEmpty();
    }
    
    @Override
    public String toString() {
        return items.toString();
    }
}
