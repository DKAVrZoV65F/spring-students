# 🎓 Spring Students API

![Java](https://img.shields.io/badge/Java-21-orange.svg)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-3.0+-6DB33F.svg)
![Gradle](https://img.shields.io/badge/Gradle-8.0+-02303A.svg)
![PostgreSQL](https://img.shields.io/badge/PostgreSQL-16-336791.svg)

RESTful API для управления студентами с поддержкой двух режимов хранения данных: in-memory и PostgreSQL.

## ✨ Особенности

- ✅ Полный CRUD (Create, Read, Update, Delete) операции
- 📊 Два варианта хранения данных: in-memory и PostgreSQL
- 🎯 Автоматический расчет возраста студента
- 🔒 Валидация уникальности email

## 🛠 Технологии

- Java 21
- Spring Boot 3.0+
- Gradle
- Lombok
- PostgreSQL

## 📦 Быстрый старт

### Предварительные требования
- JDK 21+
- PostgreSQL (для режима БД)
- Gradle 8.0+

### 1. Клонирование репозитория
```bash
git clone https://github.com/DKAVrZoV65F/spring-students.git
cd spring-students
```

### 2. Настройка БД (для режима PostgreSQL)
```sql
CREATE DATABASE student_db;
CREATE USER pguser WITH PASSWORD 'mypassword';
GRANT ALL PRIVILEGES ON DATABASE student_db TO pguser;
```

### 3. Запуск приложения
```bash
./gradlew bootRun
```

Приложение будет доступно по адресу: `http://localhost:8080`

## 📡 API Endpoints

| Метод | Эндпоинт | Описание |
|-------|----------|----------|
| GET | `/api/v1/students` | Получить всех студентов 📋 |
| GET | `/api/v1/students/{email}` | Найти студента по email 🔍 |
| POST | `/api/v1/students/save_student` | Создать нового студента ✨ |
| PUT | `/api/v1/students/update_student` | Обновить данные студента 🔄 |
| DELETE | `/api/v1/students/delete_student/{email}` | Удалить студента ❌ |

## 🎮 Примеры запросов

### Создание студента
```bash
curl -X POST http://localhost:8080/api/v1/students/save_student \
  -H "Content-Type: application/json" \
  -d '{
    "firstName": "Иван",
    "lastName": "Иванов",
    "email": "ivanov@example.com",
    "dateOfBirth": "2000-01-01"
  }'
```

### Получение всех студентов
```bash
curl http://localhost:8080/api/v1/students
```

## ⚙️ Конфигурация

### Режимы работы
Приложение поддерживает два профиля:
- `in-memory` - хранение данных в памяти (по умолчанию)
- `postgres` - хранение данных в PostgreSQL

### Настройка БД
Изменение настроек в `application.properties`:
```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/student_db
spring.datasource.username=pguser
spring.datasource.password=mypassword
```

## 🐳 Docker запуск

### Сборка образа
```bash
./gradlew bootBuildImage
```

### Запуск контейнера
```bash
docker run -p 8080:8080 \
  -e SPRING_PROFILES_ACTIVE=postgres \
  -e SPRING_DATASOURCE_URL=jdbc:postgresql://host.docker.internal:5432/student_db \
  spring-students:latest
```

## 📁 Структура проекта

```
src/main/java/com/seryozha/spring_students/
├── controller/          # 🎮 REST контроллеры
├── model/              # 🧠 Сущности данных
├── repository/         # 💾 Слои доступа к данным
├── service/            # ⚙️ Бизнес-логика
└── SpringStudentsApplication.java # 🚀 Главный класс
```

## 📝 Лицензия

Этот проект создан в учебных целях.
