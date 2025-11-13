public class CacheTest {
    public static void main(String[] args) {
        System.out.println("=== Тестирование кэша строк ===");
        testStringCache();
        
        System.out.println("\n=== Тестирование кэша целых чисел ===");
        testIntegerCache();
        
        System.out.println("\n=== Тестирование граничных случаев ===");
        testEdgeCases();
    }
    
    private static void testStringCache() {
        Cache<String> cache = new Cache<>(3);
        
        System.out.println("Добавляем элементы:");
        cache.add("Apple");
        cache.add("Banana");
        cache.add("Cherry");
        System.out.println("Кэш: " + cache);
        
        System.out.println("Добавляем четвертый элемент (должен вытеснить первый):");
        cache.add("Date");
        System.out.println("Кэш: " + cache);
        
        System.out.println("Проверяем методы:");
        System.out.println("Первый элемент: " + cache.getFirst());
        System.out.println("Последний элемент: " + cache.getLast());
        System.out.println("Элемент по индексу 1: " + cache.getItemByIndex(1));
        System.out.println("Существует 'Banana': " + cache.exists("Banana"));
        System.out.println("Существует 'Apple': " + cache.exists("Apple"));
        
        System.out.println("Удаляем 'Banana': " + cache.remove("Banana"));
        System.out.println("Кэш после удаления: " + cache);
    }
    
    private static void testIntegerCache() {
        Cache<Integer> cache = new Cache<>(4);
        
        System.out.println("Добавляем числа:");
        cache.add(10);
        cache.add(20);
        cache.add(30);
        cache.add(40);
        System.out.println("Кэш: " + cache);
        
        System.out.println("Добавляем существующее число (должно переместиться в конец):");
        cache.add(20);
        System.out.println("Кэш: " + cache);
        
        System.out.println("Добавляем новое число (должен вытеснить первый):");
        cache.add(50);
        System.out.println("Кэш: " + cache);
        
        System.out.println("Тестируем получение по индексу:");
        for (int i = 0; i < cache.size(); i++) {
            System.out.println("Индекс " + i + ": " + cache.getItemByIndex(i));
        }
        
        System.out.println("Тестируем несуществующие индексы:");
        System.out.println("Индекс -1: " + cache.getItemByIndex(-1));
        System.out.println("Индекс 10: " + cache.getItemByIndex(10));
    }
    
    private static void testEdgeCases() {
        System.out.println("Тестирование кэша размером 1:");
        Cache<String> smallCache = new Cache<>(1);
        smallCache.add("First");
        System.out.println("Кэш: " + smallCache);
        smallCache.add("Second");
        System.out.println("Кэш после добавления второго: " + smallCache);
        
        System.out.println("Тестирование пустого кэша:");
        Cache<String> emptyCache = new Cache<>(2);
        System.out.println("Первый элемент: " + emptyCache.getFirst());
        System.out.println("Последний элемент: " + emptyCache.getLast());
        System.out.println("Размер: " + emptyCache.size());
        System.out.println("Пустой: " + emptyCache.isEmpty());
    }
}
