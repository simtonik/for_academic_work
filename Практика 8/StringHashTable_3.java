public class StringHashTableTest {
    public static void main(String[] args) {
        testEmptyAndMissingKey();
        testUpdate();
        testCollisionsAndRemoval();
        testResize();

        System.out.println("Все тесты пройдены");
    }

    private static void testEmptyAndMissingKey() {
        StringHashTable table = new StringHashTable();

        check(table.size() == 0, "Новая таблица должна быть пустой");
        check(table.get("missing") == null, "Ключ отсутствует");
        check(!table.containsKey("missing"), "Ключ не должен находиться");
        check(!table.remove("missing"), "Удаление отсутствующего ключа");
        check(table.size() == 0, "Размер не должен измениться");
    }

    private static void testUpdate() {
        StringHashTable table = new StringHashTable();

        table.put("apple", "red");
        table.put("apple", "green");

        check(table.size() == 1, "Повторный put не увеличивает размер");
        check("green".equals(table.get("apple")), "Значение должно обновиться");
        check(table.containsKey("apple"), "Ключ должен существовать");
    }

    private static void testCollisionsAndRemoval() {
        check("AaAa".hashCode() == "AaBB".hashCode(), "Ожидается коллизия");
        check("AaBB".hashCode() == "BBAa".hashCode(), "Ожидается коллизия");

        StringHashTable first = makeChain();
        check(first.remove("BBAa"), "Удаление первого узла");
        check("2".equals(first.get("AaBB")), "Средний узел сохранился");
        check("1".equals(first.get("AaAa")), "Последний узел сохранился");

        StringHashTable middle = makeChain();
        check(middle.remove("AaBB"), "Удаление среднего узла");
        check("3".equals(middle.get("BBAa")), "Первый узел сохранился");
        check("1".equals(middle.get("AaAa")), "Последний узел сохранился");

        StringHashTable last = makeChain();
        check(last.remove("AaAa"), "Удаление последнего узла");
        check("3".equals(last.get("BBAa")), "Первый узел сохранился");
        check("2".equals(last.get("AaBB")), "Средний узел сохранился");
        check(last.size() == 2, "После удаления должно остаться два узла");
    }

    private static StringHashTable makeChain() {
        StringHashTable table = new StringHashTable();
        table.put("AaAa", "1");
        table.put("AaBB", "2");
        table.put("BBAa", "3");
        return table;
    }

    private static void testResize() {
        StringHashTable table = new StringHashTable();

        for (int i = 0; i < 10; i++) {
            table.put("key" + i, "value" + i);
        }

        check(table.size() == 10, "После расширения должно быть 10 записей");

        for (int i = 0; i < 10; i++) {
            check(
                    ("value" + i).equals(table.get("key" + i)),
                    "Потеряна запись key" + i
            );
        }
    }

    private static void check(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError(message);
        }
    }
}
