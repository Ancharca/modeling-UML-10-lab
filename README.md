# Лабораторная работа. UML-моделирование
## «Университетская информационная система»

### Описание
Реализована объектно-ориентированная модель университетской информационной системы на языке Java в соответствии с требованиями лабораторной работы.

Система включает:
- иерархию сотрудников (Employee -> AdministrativeEmployee, Dean, ResearchAssociate -> Lecturer)
- структуру университета (Faculty, Institute)
- учебные курсы (Course), проекты (Project) и участие в них (Participation)
- студентов (Student)

### Структура проекта
<img width="449" height="321" alt="image" src="https://github.com/user-attachments/assets/fb2ef17e-7145-4653-8362-7604ecd01617" />

### Диаграммы

#### 1. Диаграмма классов (до реинжиниринга)
<img width="704" height="567" alt="image" src="https://github.com/user-attachments/assets/526cb147-5dbd-41cf-a514-7bd73768d394" />

#### 1. Диаграмма классов (после реинжиринга)
<img width="1711" height="982" alt="image" src="https://github.com/user-attachments/assets/377e3041-5e89-4c66-b72d-3a24f36fc188" />


#### 2. Диаграмма прецедентов
<img width="414" height="505" alt="image" src="https://github.com/user-attachments/assets/b779b6ea-a08f-478b-854d-7b56df4c14f1" />


Отображает основных актёров системы (Администратор, Научный сотрудник, Преподаватель, Студент) и ключевые прецеденты.

#### 3. Диаграмма последовательностей
<img width="696" height="455" alt="image" src="https://github.com/user-attachments/assets/4b4746dd-506e-4bdf-9c87-4a3e1e758ac1" />


Показывает взаимодействие объектов при записи студента на курс.

#### 4. Диаграмма активностей
<img width="710" height="651" alt="image" src="https://github.com/user-attachments/assets/4eba96d2-4473-469a-85a0-6f82a048fd2f" />


Описывает процесс записи студента на курс (от входа в систему до завершения обучения).

### Выполнение программы
<img width="623" height="577" alt="image" src="https://github.com/user-attachments/assets/f18199e3-daf8-45ae-8f48-4d74a192d290" />


Программа создаёт факультет ФКН, несколько кафедр, назначает декана, добавляет научных сотрудников и выводит информацию о структуре факультета и сотрудниках.

### Как запустить
```bash
javac -encoding UTF-8 *.java
java Main
