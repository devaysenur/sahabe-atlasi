# Sahabe Atlası

Peygamberimizi (s.a.v.) merkeze alan, sahabe ve tâbiîn neslinden 161 kişinin akrabalıklarını ve kısa hayat hikâyelerini gösteren uygulama. Android, iPhone ve bilgisayarda çalışır.

**Hazırlayan:** Ayşenur Kalkan

![Uygulamadan ekran görüntüleri](ekran.png)

## Hangisini açmalıyım?

| Cihaz | Ne yapmalı? |
|---|---|
| iPhone, iPad | [Bağlantıyı aç](https://devaysenur.github.io/sahabe-atlasi/), ana ekrana ekle |
| Android | [APK'yı indir](../../releases/latest) ve kur, ya da [bağlantıyı aç](https://devaysenur.github.io/sahabe-atlasi/) |
| Bilgisayar | [Bağlantıyı aç](https://devaysenur.github.io/sahabe-atlasi/) |

## iPhone'a ekleme

1. [Bağlantıyı](https://devaysenur.github.io/sahabe-atlasi/) **Safari**'de aç.
2. **Paylaş** düğmesine dokun.
3. **Ana Ekrana Ekle**'yi seç.
4. İnternet açıkken ana ekrandaki simgeden bir kez aç ve birkaç saniye bekle. Böylece uygulama internetsiz kullanım için telefona kaydedilir.

Bu bir App Store uygulaması değildir, ana ekrana eklenen bir web uygulamasıdır.

## Android'e kurma

1. [Son sürüm sayfasını](../../releases/latest) aç.
2. **Assets** altındaki `Sahabe-Atlasi.apk` dosyasına dokun.
3. İnen dosyayı aç. Telefon izin isterse “bu kaynaktan yüklemeye izin ver” seçeneğini aç.

Android 7 veya üstü gerekir. Uygulama Google Play'den gelmediği için telefon uyarı gösterebilir. APK'yı yalnızca bu sayfadan indir.

Yeni sürüm çıkınca eskisini silmeden yeni APK'yı üzerine kur.

## İnternetsiz kullanım

| Sürüm | İlk açılış | Sonraki açılışlar |
|---|---|---|
| Android (APK) | İnternet gerekmez | İnternet gerekmez |
| iPhone ve bilgisayar | İnternet gerekir | İnternetsiz açılır |

- Harita, hayat hikâyeleri ve arama internetsiz çalışır.
- “Hakkında” sayfasındaki kaynak bağlantıları internet ister.
- iPhone, uzun süre açılmayan uygulamanın kayıtlı kopyasını silebilir. O zaman internet açıkken bir kez açmak yeterlidir.
- Denemek için telefonu uçak moduna alıp uygulamayı aç.

## 2.2 sürümünde neler yeni?

- **Okuma listeleri:** Aşere-i mübeşşere, Müminlerin anneleri ve Hanım sahâbîler. Her üç kişide bir, yalnızca okunan kişilerden 3 soruluk mini quiz açılır. Liste bitince 10 soruluk final gelir.
- **Aralarındaki bağ ne?** Seçilen iki kişinin akrabalık yolunu gösterir ve haritada çizer.
- **Yazı boyutu:** Diğer sayfasından Normal, Büyük ya da Çok büyük seçilebilir.
- **Kaynaklar:** Listelerdeki 31 kişinin sayfasında TDV İslâm Ansiklopedisi bağlantısı var. Quiz cevapları buradan kontrol edildi.
- **Düzeltmeler:** Talha, Zübeyr, Ebû Ubeyde, Safiyye bint Abdülmuttalib, Ümmü Süleym ve Ümmü Umâre sayfalarındaki bazı bilgiler TDV'ye göre düzeltildi.

## 2.1 sürümünde neler yeni?

- **Tikleri kaldırma:** İsimler sayfasındaki **Okuduklarım** bölümünden tikler seçilerek ya da toplu hâlde kaldırılabilir. Yanlışlıkla kaldırılırsa “Geri al” düğmesi çıkar.

## 2.0 sürümünde neler yeni?

- **Siyer olayları:** Her kişinin sayfasında yaşadığı olaylar anlatılır. **Olaylar** bölümünde 41 olay sırayla yer alır.
- **Yeşil tik:** Bir kişinin sayfasında olayların sonuna gelince haritada ve listede üstüne yeşil tik konur. Tik, “Okudum” düğmesiyle elle de konup kaldırılabilir.
- **Okuma sayacı:** Kaç kişiyi okuduğunuzu ve sıradaki okunmamış kişiyi gösterir.
- **Favoriler:** Yıldızlanan kişiler ayrı listede görünür.
- **“Ben kimim?”:** On soruluk ipucu yarışması.

Tikler ve favoriler yalnızca kullandığınız cihazda saklanır. Uygulama silinirse onlar da silinir.

## Neler var?

- Akrabalık haritası: kan bağı, evlilik, süt bağı, üvey ve evlatlık ilişkileri
- Her kişi için hayatı, çocukları, vefatı ve akrabaları
- 41 siyer olayı ve bu olaylarda kimin ne yaşadığı
- Okunan kişilerin üstünde yeşil tik, okuma sayacı ve favoriler
- “Ben kimim?” yarışması
- Zor kelimelerin kısa açıklamaları
- Hanefî fıkhının hoca zinciri
- Kullanıcıdan bilgi istemez

## Bilgilerin doğruluğu

Aile bilgilerinin bir kısmı TDV İslâm Ansiklopedisi ile karşılaştırıldı. Hayat hikâyelerinin ve siyer olaylarının çoğu genel siyer bilgisinden derlendi ve tek tek doğrulanmadı. Derste kullanmadan veya yayımlamadan önce asıl kaynağa bakın ve bir hocaya danışın.

Yanlış gördüğünüz bilgiyi **Issues** sekmesinden yazabilirsiniz.

## Kaynaktan derleme (Ubuntu)

```bash
sudo apt install aapt apksigner zipalign dalvik-exchange android-sdk-platform-23 default-jdk
bash build.sh
```

Android uygulamasının içeriği `assets/index.html`, web ve iPhone sürümünün içeriği `docs/index.html` dosyasındadır. `build.sh` ilk çalıştığında yeni bir imza anahtarı üretir. Bu anahtarla derlenen APK, yayımlanan sürümün üzerine güncelleme olarak kurulmaz.

## Yazı tipleri

Figtree, Gentium Book Plus ve Amiri, SIL Open Font License ile dağıtılır. Lisans metinleri `assets/f/` klasöründedir.
