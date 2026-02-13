ЧТО НУЖНО СДЕЛАТЬ:

1. Добавить новый метод в конец файла (перед последней закрывающей скобкой })

public static void testMyTask() {
    // Здесь будет код задания
}

2. Вызвать этот метод в main():

public static void main(String[] args) {
    System.out.println("ТЕСТИРОВАНИЕ ПРОИЗВОДИТЕЛЬНОСТИ");
    System.out.println("=".repeat(60));
    
    testCollections();   // уже есть
    testStrings();       // уже есть
    testMyTask();        // добавить свою задачу
}

ВАРИАНТЫ ЗАДАНИЙ (студенты выбирают одно)

ЗАДАНИЕ 1: HashSet vs TreeSet
Что сделать: Сравнить производительность HashSet и TreeSet

public static void testSetPerformance() {
    System.out.println("\nЗАДАНИЕ 1: HashSet vs TreeSet");
    
    int size = 100_000;
    
    // 1. Сравнить добавление элементов
    compare(
        "HashSet.add",
        () -> {
            Set<Integer> set = new HashSet<>();
            for (int i = 0; i < size; i++) {
                set.add(i);
            }
        },
        "TreeSet.add",
        () -> {
            Set<Integer> set = new TreeSet<>();
            for (int i = 0; i < size; i++) {
                set.add(i);
            }
        },
        5
    );
    
    // 2. Сравнить поиск элементов
    Set<Integer> hashSet = new HashSet<>();
    Set<Integer> treeSet = new TreeSet<>();
    for (int i = 0; i < size; i++) {
        hashSet.add(i);
        treeSet.add(i);
    }
    
    Random rand = new Random(42);
    
    compare(
        "HashSet.contains",
        () -> {
            int val = rand.nextInt(size);
            hashSet.contains(val);
        },
        "TreeSet.contains",
        () -> {
            int val = rand.nextInt(size);
            treeSet.contains(val);
        },
        1000
    );
}

ЗАДАНИЕ 2: ArrayList.remove() vs LinkedList.remove()
Что сделать: Сравнить удаление из начала и из конца

public static void testRemovePerformance() {
    System.out.println("\nЗАДАНИЕ 2: Удаление элементов");
    
    int size = 100_000;
    
    // Подготовка данных
    List<Integer> arrayList = new ArrayList<>();
    List<Integer> linkedList = new LinkedList<>();
    for (int i = 0; i < size; i++) {
        arrayList.add(i);
        linkedList.add(i);
    }
    
    // 1. Удаление с начала
    compare(
        "ArrayList.remove(0)",
        () -> {
            List<Integer> list = new ArrayList<>(arrayList);
            while (!list.isEmpty()) {
                list.remove(0);
            }
        },
        "LinkedList.remove(0)",
        () -> {
            List<Integer> list = new LinkedList<>(linkedList);
            while (!list.isEmpty()) {
                list.remove(0);
            }
        },
        3
    );
    
    // 2. Удаление с конца
    compare(
        "ArrayList.remove(size-1)",
        () -> {
            List<Integer> list = new ArrayList<>(arrayList);
            while (!list.isEmpty()) {
                list.remove(list.size() - 1);
            }
        },
        "LinkedList.remove(size-1)",
        () -> {
            List<Integer> list = new LinkedList<>(linkedList);
            while (!list.isEmpty()) {
                list.remove(list.size() - 1);
            }
        },
        3
    );
}

ЗАДАНИЕ 3: HashMap vs TreeMap
Что сделать: Сравнить производительность HashMap и TreeMap

public static void testMapPerformance() {
    System.out.println("\nЗАДАНИЕ 3: HashMap vs TreeMap");
    
    int size = 100_000;
    
    // 1. Добавление элементов
    compare(
        "HashMap.put",
        () -> {
            Map<Integer, String> map = new HashMap<>();
            for (int i = 0; i < size; i++) {
                map.put(i, "value" + i);
            }
        },
        "TreeMap.put",
        () -> {
            Map<Integer, String> map = new TreeMap<>();
            for (int i = 0; i < size; i++) {
                map.put(i, "value" + i);
            }
        },
        5
    );
    
    // 2. Поиск по ключу
    Map<Integer, String> hashMap = new HashMap<>();
    Map<Integer, String> treeMap = new TreeMap<>();
    for (int i = 0; i < size; i++) {
        hashMap.put(i, "value" + i);
        treeMap.put(i, "value" + i);
    }
    
    Random rand = new Random(42);
    
    compare(
        "HashMap.get",
        () -> {
            int key = rand.nextInt(size);
            hashMap.get(key);
        },
        "TreeMap.get",
        () -> {
            int key = rand.nextInt(size);
            treeMap.get(key);
        },
        1000
    );
}

ЗАДАНИЕ 4: Обычный for vs for-each vs stream
Что сделать: Сравнить разные способы обхода коллекции

public static void testLoopPerformance() {
    System.out.println("\nЗАДАНИЕ 4: Способы обхода списка");
    
    int size = 1_000_000;
    List<Integer> list = new ArrayList<>();
    for (int i = 0; i < size; i++) {
        list.add(i);
    }
    
    // 1. Обычный for
    compare(
        "Обычный for",
        () -> {
            int sum = 0;
            for (int i = 0; i < list.size(); i++) {
                sum += list.get(i);
            }
        },
        "for-each",
        () -> {
            int sum = 0;
            for (int val : list) {
                sum += val;
            }
        },
        5
    );
    
    // 2. for-each vs stream
    compare(
        "for-each",
        () -> {
            int sum = 0;
            for (int val : list) {
                sum += val;
            }
        },
        "stream",
        () -> {
            int sum = list.stream().mapToInt(Integer::intValue).sum();
        },
        5
    );
}

ЗАДАНИЕ 5: Сортировка разных типов данных
Что сделать: Сравнить сортировку Integer и String

public static void testSortingDifferentTypes() {
    System.out.println("\nЗАДАНИЕ 5: Сортировка Integer vs String");
    
    int size = 100_000;
    Random rand = new Random(42);
    
    // 1. Сортировка чисел
    Integer[] numbers = new Integer[size];
    for (int i = 0; i < size; i++) {
        numbers[i] = rand.nextInt(size);
    }
    
    compare(
        "Arrays.sort(Integer)",
        () -> {
            Integer[] copy = numbers.clone();
            Arrays.sort(copy);
        },
        "Collections.sort(Integer)",
        () -> {
            List<Integer> list = new ArrayList<>(Arrays.asList(numbers));
            Collections.sort(list);
        },
        3
    );
    
    // 2. Сортировка строк
    String[] strings = new String[size];
    for (int i = 0; i < size; i++) {
        strings[i] = "string" + rand.nextInt(size);
    }
    
    compare(
        "Arrays.sort(String)",
        () -> {
            String[] copy = strings.clone();
            Arrays.sort(copy);
        },
        "Collections.sort(String)",
        () -> {
            List<String> list = new ArrayList<>(Arrays.asList(strings));
            Collections.sort(list);
        },
        3
    );
}
