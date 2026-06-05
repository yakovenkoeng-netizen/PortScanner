# PortScanner

Многопоточный (однопоточная версия) сканер TCP-портов на Java. Позволяет проверить, какие порты открыты на указанном хосте.

## Возможности
- Сканирование диапазона портов
- Настройка таймаута подключения
- Определение сервиса по номеру порта (SSH, HTTP, HTTPS и др.)
- Фильтр вывода (только открытые порты)
- Аргументы командной строки

## Технологии
- Java 17
- Maven

## Запуск
java -jar target/PortScanner-1.0-SNAPSHOT-jar-with-dependencies.jar <host> <startPort> <endPort> [timeout] [--open-only]



## Сборка
```bash
mvn clean compile assembly:single

## Запуск 
java -jar target/PortScanner-1.0-SNAPSHOT-jar-with-dependencies.jar <host> <startPort> <endPort> [timeout] [--open-only]

