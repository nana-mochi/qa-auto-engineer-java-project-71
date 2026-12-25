# Вычислитель отличий (Java)

[![hexlet-check](https://github.com/nana-mochi/qa-auto-engineer-java-project-71/actions/workflows/hexlet-check.yml/badge.svg)](https://github.com/nana-mochi/qa-auto-engineer-java-project-71/actions)
[![MyCheck](https://github.com/nana-mochi/qa-auto-engineer-java-project-71/actions/workflows/build.yml/badge.svg)](https://github.com/nana-mochi/qa-auto-engineer-java-project-71/actions/workflows/build.yml)

Консольная утилита, которая сравнивает два файла JSON или YAML по ключам первого уровня и выводит разницу в трёх форматах. Вы разбираете аргументы командной строки через picocli, читаете оба формата через Jackson и выносите каждый формат вывода в свой класс. Тесты на JUnit вы пишете сами, а сборка в GitHub Actions проверяет стиль и порог покрытия.

Учебный проект Хекслета: https://ru.hexlet.io/programs/qa-auto-engineer-java
Как это должно работать: https://asciinema.org/a/NFIQgLVMu1ymFsqg4ESeOQeXi

## Стек

- Java

## Установка

<!-- Опишите установку: клонирование, зависимости, переменные окружения -->

```bash
git clone https://github.com/nana-mochi/qa-auto-engineer-java-project-71.git
cd qa-auto-engineer-java-project-71
```

## Использование

<!-- Добавьте примеры запуска и запись asciinema — именно это смотрит работодатель -->

---

<details>
<summary>Автоматические тесты Хекслета</summary>

Тесты запускаются на каждый коммит. За запуск отвечает файл `.github/workflows/hexlet-check.yml` — не удаляйте и не переименовывайте ни его, ни репозиторий.

</details>

## О Хекслете

[Хекслет](https://ru.hexlet.io/) — школа программирования: авторские программы обучения с практикой, поддержкой наставников и реальными проектами, которые остаются в резюме. Этот репозиторий — один из таких проектов.


Сравнение плоских файлов (JSON):

<img width="796" height="297" alt="image" src="https://github.com/user-attachments/assets/0022dbd7-9fc2-46dc-84bc-9c5b06de5928" />

Сравнение плоских файлов (YAML):

<img width="1207" height="248" alt="image" src="https://github.com/user-attachments/assets/e1de232e-96de-46c2-8951-641931f41768" />


Формат stylish:

<img width="1223" height="576" alt="image" src="https://github.com/user-attachments/assets/a8bfdbd7-fe25-4c8d-a065-4c03bd2c2548" />

Плоский формат:

<img width="1318" height="573" alt="image" src="https://github.com/user-attachments/assets/225c473b-0988-4ee5-9e4c-6e8c25ac27c0" />

Вывод в json:

<img width="956" height="1015" alt="image" src="https://github.com/user-attachments/assets/772adfac-5fcc-488e-a93c-63880bac212b" />
<img width="942" height="947" alt="image" src="https://github.com/user-attachments/assets/dd2dd9fd-2ba4-4ab7-8d48-1f98b1a6cfc6" />


