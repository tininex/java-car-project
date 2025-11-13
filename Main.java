public class Main {
    public static void main(String[] args) {
        // Запускаем тесты кэша
        CacheTest.main(args);
        
        // Дополнительные тесты можно добавить здесь
        System.out.println("\n=== Дополнительные тесты из Main ===");
        
        Cache<String> cache = new Cache<>(2);
        cache.add("Hello");
        cache.add("World");
        System.out.println("Тестовый кэш: " + cache);
        System.out.println("Первый: " + cache.getFirst());
        System.out.println("Последний: " + cache.getLast());
    }
}
