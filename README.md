# Sahabe Atlası

Peygamberimizi (s.a.v.) merkeze alan, sahabe ve tâbiîn neslinden 161 kişinin akrabalıklarını ve kısa hayat hikâyelerini gösteren Android uygulaması.

**Hazırlayan:** Ayşenur Kalkan

![Uygulamadan ekran görüntüleri](ekran.png)

## İndir ve kur

1. [Son sürüm sayfasını](../../releases/latest) aç.
2. **Assets** altındaki `Sahabe-Atlasi.apk` dosyasına dokun.
3. İnen dosyayı aç. Telefon izin isterse “bu kaynaktan yüklemeye izin ver” seçeneğini aç.

Android 7 veya üstü gerekir. iPhone'da çalışmaz. Uygulama Google Play'den gelmediği için telefon uyarı gösterebilir.

## Neler var?

- Akrabalık haritası: kan bağı, evlilik, süt bağı, üvey ve evlatlık ilişkileri
- Her kişi için hayatı, çocukları, vefatı ve akrabaları
- Zor kelimelerin kısa açıklamaları
- Hanefî fıkhının hoca zinciri
- İnternetsiz çalışır, hiçbir bilgi toplamaz

## Bilgilerin doğruluğu

Aile bilgilerinin bir kısmı TDV İslâm Ansiklopedisi ile karşılaştırıldı. Hayat hikâyelerinin çoğu genel siyer bilgisinden derlendi ve tek tek doğrulanmadı. Derste kullanmadan veya yayımlamadan önce asıl kaynağa bakın ve bir hocaya danışın.

Yanlış gördüğünüz bilgiyi **Issues** sekmesinden yazabilirsiniz.

## Kaynaktan derleme (Ubuntu)

```bash
sudo apt install aapt apksigner zipalign dalvik-exchange android-sdk-platform-23 default-jdk
bash build.sh
```

İçerik ve ekranlar `assets/index.html` dosyasındadır. `build.sh` ilk çalıştığında yeni bir imza anahtarı üretir. Bu anahtarla derlenen APK, yayımlanan sürümün üzerine güncelleme olarak kurulmaz.

## Yazı tipleri

Figtree, Gentium Book Plus ve Amiri, SIL Open Font License ile dağıtılır. Lisans metinleri `assets/f/` klasöründedir.
