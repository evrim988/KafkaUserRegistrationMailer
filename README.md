# Apache Kafka Spring Boot Microservices

Bu proje, Apache Kafka kullanarak Spring Boot tabanlı mikroservis mimarisi oluşturmayı ve servisler arası asenkron iletişimi nasıl sağlayacağınızı gösterir.

##  İçindekiler

- [Proje Genel Bakış](#proje-genel-bakış)
- [Kullanılan Teknolojiler](#kullanılan-teknolojiler)
- [Proje_Yapısı](#proje-yapısı)
- [Kurulum](#kurulum)
- [Servisler](#servisler)
  - [AuthService](#-authservice)
  - [UserService](#-userservice)
  - [EmailService](#-emailservice)
- [Kullanım](#kullanım)
- [Docker ile Çalıştırma](#-docker-ile-çalıştırma)

### Proje Genel Bakış

Bu proje, kullanıcı kayıt işlemini üç farklı mikroservis arasında Apache Kafka kullanarak koordine eden bir sistem içerir:

- `AuthService`: Kullanıcı kaydeder ve Kafka'ya mesaj gönderir.
- `UserService`: Kafka'dan mesajı alır ve kullanıcıyı kendi veritabanına kaydeder.
- `EmailService`: Kafka'dan mesajı alır ve kullanıcıya "Hoşgeldiniz" maili gönderir.



## Kullanılan Teknolojiler

- **Java 17+**
- **Spring Boot**
- **Spring Data JPA**
- **Apache Kafka**
- **PostgreSQL**
- **Docker & Docker Compose**
- **Lombok**
- **Spring Starter Mail**

##  Kurulum

### Gereksinimler

- Java 17 veya üstü
- Docker ve Docker Compose
- PostgreSQL

### Proje Klonlama

```bash
git clone <repository-url>
cd apache-kafka-microservices
```

##  Proje Yapısı

```
KafkaUserRegistrationMailer/
├── AuthService/
│   ├── entity/
│   ├── repository/
│   ├── service/
│   ├── controller/
│   ├── kafka/
│   │   ├── model/
│   │   └── producer/
│   └── config/
│
├── UserService/
│   ├── entity/
│   ├── repository/
│   ├── service/
│   ├── controller/
│   ├── kafka/
│   │   ├── model/
│   │   └── consumer/
│   └── config/
│
├── EmailService/
│   ├── entity/
│   ├── repository/
│   ├── service/
│   ├── controller/
│   ├── kafka/
│   │   ├── model/
│   │   └── consumer/
│   └── config/
│
├── docker-compose.yml
└── README.md
```


##  Servisler

### ✳ AuthService

Kullanıcıyı kaydeder ve Kafka'ya mesaj gönderir.

**Endpoint:**

```http
POST /auth/register
```

**Body:**

```json
{
  "email": "example@gmail.com",
  "password": "12345",
  "name": "Ali",
  "surname": "Veli"
}
```

**Açıklama:** Yeni kullanıcıyı kaydeder, `auth-create` topic'ine `AuthCreatedEvent` objesi yollar.

---


### ✳ UserService


Kafka'dan gelen `auth-create` mesajlarını dinler ve veritabanına kaydeder.

**Endpoint:**

```http
GET /user/find-all
```

**Açıklama:** Veritabanındaki tüm kullanıcıları listeler (sadece GET isteğiyle test için kullanılır).

---


### ✳ EmailService

**Port**: 9092

Yeni kayıt olan kullanıcılara hoşgeldin e-postası gönderir.

#### Özellikler:
- Kafka consumer olarak çalışır
- SMTP üzerinden e-posta gönderimi
- Gönderilen e-postaları veritabanında saklar

#### API Endpoints:
```
GET /mail/findall
```

#### Mail Konfigürasyonu:
```yaml
spring:
  mail:
    host: localhost
    port: 25
    username: ''
    password: ''
    protocol: smtp
```


## 🐳 Docker ile Çalıştırma

### Kafka ve Zookeeper'ı Başlatma

```bash
docker-compose up -d
```

### Docker Compose Yapılandırması
```yaml
version: '3.8'
services:
  zookeeper:
    image: confluentinc/cp-zookeeper:latest
    environment:
      ZOOKEEPER_CLIENT_PORT: 2181
      ZOOKEEPER_TICK_TIME: 2000

  kafka:
    image: confluentinc/cp-kafka:latest
    depends_on:
      - zookeeper
    ports:
      - "9092:9092"
    environment:
      KAFKA_BROKER_ID: 1
      KAFKA_ZOOKEEPER_CONNECT: zookeeper:2181
      KAFKA_ADVERTISED_LISTENERS: PLAINTEXT://localhost:9092
      KAFKA_OFFSETS_TOPIC_REPLICATION_FACTOR: 1

  kafka-ui:
    image: provectuslabs/kafka-ui:latest
    depends_on:
      - kafka
    ports:
      - "8080:8080"
    environment:
      KAFKA_CLUSTERS_0_NAME: local
      KAFKA_CLUSTERS_0_BOOTSTRAPSERVERS: kafka:9092
```

### Kafka UI'ya Erişim
Kafka topic'lerini izlemek için:
```
http://localhost:8080
```

##  Kullanım

### 1. Servisleri Başlatın
```bash
# AuthService
./gradlew :AuthService:bootRun

# UserService  
./gradlew :UserService:bootRun

# EmailService
./gradlew :EmailService:bootRun
```

### 2. Kullanıcı Kayıt Testi
```bash
curl -X POST http://localhost:9090/auth/register \
  -H "Content-Type: application/json" \
  -d '{
    "name": "John",
    "surname": "Doe",
    "email": "test@example.com",
    "password": "password123"
  }'
```

### 3. Sonuçları Kontrol Edin
```bash
# Kullanıcıları listele
curl http://localhost:9091/users/findall

# Gönderilen e-postaları listele
curl http://localhost:9092/mail/findall
```

##  Hata Giderme

### Yaygın Sorunlar

1. **Kafka bağlantı hatası**: Docker Kafka servisinin çalıştığından emin olun
2. **PostgreSQL bağlantı hatası**: Veritabanı servisinin aktif olduğunu kontrol edin
3. **Port çakışması**: Belirtilen portların kullanımda olmadığından emin olun

### Log Kontrolü
```bash
# Kafka topic'lerini kontrol et
docker exec -it kafka kafka-topics --bootstrap-server localhost:9092 --list

# Consumer group durumunu kontrol et
docker exec -it kafka kafka-consumer-groups --bootstrap-server localhost:9092 --describe --group group
```

