# Android Ödeme Uygulaması

Bu uygulama, görüntüde gösterilen Türkçe ödeme seçenekleri sayfasının Kotlin ile Android uygulaması olarak kodlanmış halidir.

## Özellikler

- **Kart ile Ödeme**: Masterpass desteği ile kredi kartı ödemesi
- **GarantiPay ile Ödeme**: Garanti BBVA uygulaması entegrasyonu
- **BKM Express ile Ödeme**: BKM Express sistemi entegrasyonu
- **Genişletilebilir Bilgi Bölümü**: GarantiPay seçeneği için detaylı açıklamalar
- **Modern Material Design**: CardView ve modern UI bileşenleri

## Teknik Detaylar

### Kullanılan Teknolojiler
- **Kotlin**: Ana programlama dili
- **Android SDK**: 21+ (Android 5.0+)
- **Material Design Components**: Modern UI
- **ViewBinding**: Güvenli view erişimi

### Proje Yapısı
```
app/
├── src/main/
│   ├── java/com/example/payment/
│   │   └── MainActivity.kt
│   ├── res/
│   │   ├── layout/
│   │   │   └── activity_main.xml
│   │   ├── values/
│   │   │   ├── strings.xml
│   │   │   ├── colors.xml
│   │   │   └── themes.xml
│   │   └── drawable/
│   │       ├── info_background.xml
│   │       └── ic_*.xml (çeşitli ikonlar)
│   └── AndroidManifest.xml
├── build.gradle
└── proguard-rules.pro
```

## Kurulum

1. Android Studio'yu açın
2. "Open an Existing Project" seçeneğini tıklayın
3. Bu proje klasörünü seçin
4. Gradle sync işleminin tamamlanmasını bekleyin
5. Uygulamayı çalıştırın

## Kullanım

### Ana Özellikler

1. **Ödeme Seçenekleri**:
   - Kart ile ödeme seçeneğine tıkladığınızda Masterpass ile ödeme akışı başlar
   - GarantiPay seçeneğinde Garanti BBVA uygulamasına yönlendirme yapılır
   - BKM Express ile hızlı ödeme yapılabilir

2. **Bilgi Bölümü**:
   - GarantiPay kartında "Daha Fazla Bilgi" seçeneği bulunur
   - Bu bölüm tıklandığında genişleyerek ödeme adımlarını gösterir
   - Ok ikonu animasyonlu olarak döner

3. **Etkileşimler**:
   - Tüm kartlar tıklanabilir
   - Seçim yapıldığında Toast mesajı gösterilir
   - Gerçek uygulamada ödeme providerlarına yönlendirme yapılır

## Geliştirme Notları

### MainActivity.kt
- Tüm kullanıcı etkileşimlerini yönetir
- Ödeme seçeneklerinin click handler'larını içerir
- Genişletilebilir bilgi bölümünün animasyonunu kontrol eder

### UI Bileşenleri
- **CardView**: Her ödeme seçeneği için kart görünümü
- **LinearLayout**: Elemanların düzenlenmesi
- **ImageView**: Logo ve ikonlar
- **TextView**: Metin içerikleri

### Gelecek Geliştirmeler
- [ ] Gerçek ödeme provider entegrasyonları
- [ ] Ödeme formları sayfaları
- [ ] Animasyonların iyileştirilmesi
- [ ] Responsive design optimizasyonları
- [ ] Erişilebilirlik iyileştirmeleri

## Lisans

Bu proje eğitim amaçlı oluşturulmuştur.