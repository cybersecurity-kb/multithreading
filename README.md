# Лабораторная работа: Многопоточность в Java

**Автор:** Абрамов Егор
**Группа:** КБ-251


---

## Описание

Лабораторная работа посвящена основам многопоточного программирования на Java.
Реализованы три задания, демонстрирующие различные подходы к работе с потоками:
создание потоков, паттерн Producer-Consumer с ручной синхронизацией и использование
ExecutorService (пулов потоков).

---

Сборка выполняется через **Maven**. Требуется JDK 17+.

---

## Сборка проекта

```bash
mvn clean compile
```

Запуск заданий
Задание 1. Создание потоков (2 балла)
Два потока: один через наследование Thread, второй через Runnable.
Первый выводит 5 чётных чисел, второй — 5 нечётных. Потоки работают асинхронно.
```bash
mvn exec:java -Dexec.mainClass="task1.T1_Main"
```
Задание 2. Producer-Consumer: склад обуви (4 балла)
Реализация паттерна Producer-Consumer для центра обработки заказов.
Producer создаёт 15 заказов и отправляет на склад.
3 потока Consumer обрабатывают по 5 заказов каждый.
Синхронизация через synchronized + wait() / notifyAll().
FIFO-очередь на базе LinkedList.
```bash
mvn exec:java -Dexec.mainClass="task2.Task2Main"
```
Модификация задания №2 с применением пулов потоков:
newFixedThreadPool(4) — обработка заказов на складе.
newSingleThreadExecutor() — отправка заказов от Producer.
Внешний newFixedThreadPool(1 + N) — запуск Producer и Consumer.
Корректное завершение через shutdown() + awaitTermination().
```bash
mvn exec:java -Dexec.mainClass="task3.Task3Main"
```
