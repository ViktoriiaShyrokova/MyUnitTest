## Мини-фреймворк для запуска тестов ⭐
### Задание
Создать упрощенный аналог JUnit - запускать методы, помеченные вашей аннотацией

**Что нужно сделать**:
1. Аннотации:
    - `@MyTest` — маркер теста (`RetentionPolicy.RUNTIME`, `Target = METHOD`)
    - `@MyBeforeEach` — выполнять перед каждым тестом
    - `@MyAfterEach` — выполнять после каждого теста
    - `@MyDisabled(String reason)` — пропустить тест
2. Класс `MyTestRunner` со статическим методом `void run(Class<?> testClass)`:
    - Создаёт экземпляр тестового класса
    - Находит методы с `@MyBeforeEach` и `@MyAfterEach`
    - Для каждого метода с `@MyTest`:
        - Если есть `@MyDisabled` — выводит `[SKIPPED] methodName: reason` и пропускает
        - Иначе: вызывает `@MyBeforeEach`, затем тест, затем `@MyAfterEach`
        - Если тест выбросил исключение — выводит `[FAILED] methodName: exception message`
        - Иначе — выводит `[PASSED] methodName`
    - В конце — сводка: `Total: N | Passed: N | Failed: N | Skipped: N`
3. Тестовый класс `SampleTests` с 4–5 методами: один пропущенный, один падающий (намеренно бросает `RuntimeException`), остальные проходящие
4. В `main`: `MyTestRunner.run(SampleTests.class)`