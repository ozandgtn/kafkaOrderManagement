#  Spring Boot & Apache Kafka: Mikroservis Sipariş Yönetimi

Bu proje, iki bağımsız mikroservisin (Producer ve Consumer) Kafka üzerinden asenkron ve nesne tabanlı (JSON) olarak nasıl haberleştiğini simüle eder. Sistem, modern mikroservis mimarisine uygun tasarlanmıştır.

##  Kullanılan Teknolojiler & Araçlar

* **Java 17 & Spring Boot 3:** Uygulamanın ana iskeleti ve mikroservis yapısı için kullanıldı.
* **Apache Kafka:** Servisler arası asenkron veri iletimini sağlayan yüksek performanslı mesaj kuyruğu sistemi.
* **Docker & Docker Compose:** Kafka ve Zookeeper servislerini konteynerize ederek hızlıca ayağa kaldırmak için kullanıldı.
* **Spring Web (REST API):** Producer tarafında dışarıdan sipariş verilerini almak için POST endpoint'leri oluşturuldu.
* **Spring Kafka:** Kafka ile Spring Boot entegrasyonu (Producer ve Listener yapıları) sağlandı.
* **Jackson (JSON Processing):** Java nesnelerini JSON'a çevirmek (Serialization) ve tersi işlem (Deserialization) için kullanıldı.
* **Maven:** Bağımlılık yönetimi ve proje build süreçleri için kullanıldı.
* **Postman:** REST API testleri ve JSON veri simülasyonu için kullanıldı.

##  Sistem Mimarisi

1. **Producer (Port 8081):** REST API üzerinden `Order` nesnesini alır ve Kafka'nın `siparisler-topic` kanalına iletir.
2. **Kafka Broker:** Mesajı güvenli bir şekilde depolar ve Consumer'a ulaştırılmasını sağlar.
3. **Consumer (Port 8082):** Kafka'yı dinleyerek gelen JSON paketini tekrar `Order` nesnesine dönüştürür ve işleyerek konsola yazdırır.

##  Çalıştırma ve Test

### 1. Kafka'yı Ayağa Kaldırın
Docker Desktop üzerinde Kafka konteynerlerinin çalıştığından emin olun:
```bash
docker ps
2. Postman ile Test
Method: POST
URL: http://localhost:8081/order
Body (JSON):
JSON
{s
    "foodName": "Karışık Pizza",
    "pieces": 5,
    "price": 420.5,
    "address": "Kadıköy / İstanbul"
}

✨ Öne Çıkan Özellikler
Asenkron İletişim: Servisler birbirini beklemeden bağımsız çalışır.
Type Mapping: Farklı paket isimlerine sahip servisler arasında (Producer: com.kafka.producer, Consumer: com.kafka.consumer) nesne transferi başarıyla yapılandırılmıştır.
Deserialization Konfigürasyonu: JSON verisinin nesneye dönüşebilmesi için Order sınıfı parametresiz constructor ile desteklenmiştir.

👤 Geliştirici
Adı Soyadı: Ozan Alp Dağıtan