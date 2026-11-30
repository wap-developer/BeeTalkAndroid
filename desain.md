# Design Specification — BeeTalk Lite Redesign

**Project:** BeeTalk Lite Android App Redesign  
**Version:** 1.0  
**Design direction:** Modern, clean, warm, responsive, and visually consistent

---

## 1. Tujuan Redesign

Dokumen ini merangkum arah desain untuk seluruh rangkaian layar onboarding, authentication, dan profile setup agar:

- selaras dengan desain language selection yang telah diperbarui,
- terlihat lebih modern dan rapi,
- lebih responsif di berbagai ukuran layar Android,
- menggunakan warna hangat yang menarik tanpa terasa berlebihan,
- memperbaiki hierarki visual, spacing, dan keterbacaan.

---

## 2. Karakter Visual Utama

Desain baru menggunakan pendekatan **warm minimal mobile UI** dengan ciri berikut:

- **Background** dominan krem muda / off-white.
- **Orange hangat** dipakai sebagai warna utama aksen dan CTA.
- **Surface putih** dipakai untuk card, form, dan komponen interaktif.
- **Tipografi sans-serif modern** (misalnya Inter / SF Pro / Roboto).
- **Corner radius besar** untuk memberi kesan ramah dan modern.
- **Shadow lembut** agar elemen terangkat tanpa terlihat berat.
- **Ilustrasi flat modern** dengan warna yang senada dan lebih clean.
- **Tanpa font tulisan tangan**, agar seluruh aplikasi lebih profesional dan konsisten.

---

## 3. Design Tokens

### 3.1 Warna

| Token | Nilai | Fungsi |
|---|---|---|
| `primary` | `#E88A24` | Tombol utama, aksen aktif |
| `primary_dark` | `#D97816` | Hover / pressed / gradient bawah |
| `primary_soft` | `#FFF1DE` | Background aksen lembut |
| `bg_main` | `#FFFAF4` | Background layar utama |
| `surface` | `#FFFFFF` | Card, input, panel |
| `surface_soft` | `#FFF8EE` | Input background lembut |
| `text_primary` | `#1F2430` | Judul / teks utama |
| `text_secondary` | `#7A818C` | Deskripsi / hint |
| `border_soft` | `#F0E3CF` | Outline input / button secondary |
| `success_bg` | `#EAF8EE` | Info success |
| `success_text` | `#2F9E44` | Teks success |
| `warning_bg` | `#FFF6E8` | Info warning |
| `warning_text` | `#D66A00` | Teks warning |
| `disabled_bg` | `#E6E6EA` | Tombol disabled |
| `disabled_text` | `#9B9BA1` | Teks disabled |

### 3.2 Radius

| Token | Nilai |
|---|---:|
| `radius_sm` | 12dp |
| `radius_md` | 18dp |
| `radius_lg` | 24dp |
| `radius_xl` | 32dp |
| `radius_pill` | 999dp |

### 3.3 Spacing

Gunakan skala 4dp:

- `4dp`, `8dp`, `12dp`, `16dp`, `20dp`, `24dp`, `32dp`, `40dp`

Rekomendasi umum:

- padding layar horizontal: **24dp**
- gap antar section: **24dp–32dp**
- gap antar elemen kecil: **8dp–16dp**

### 3.4 Shadow

Gunakan shadow sangat halus:

- blur lembut
- opacity rendah
- hindari shadow gelap pekat

---

## 4. Tipografi

Gunakan font **Inter**, **Roboto**, atau font sans-serif modern sejenis.

| Style | Ukuran | Weight |
|---|---:|---:|
| Display title | 26–30sp | 700–800 |
| Section title | 20–24sp | 700 |
| Body | 16sp | 400 |
| Secondary body | 14–15sp | 400 |
| Button | 16–18sp | 700 |
| Label form | 14–16sp | 600 |
| Helper / hint | 13–14sp | 400 |

Aturan:

- gunakan kontras tinggi untuk heading,
- deskripsi menggunakan abu-abu medium,
- hindari terlalu banyak variasi weight.

---

## 5. Aturan Global Layout

1. Gunakan **safe area** dan hormati status/navigation bar Android.
2. Hindari posisi absolut yang rapuh pada layar tinggi/pendek.
3. Gunakan struktur vertikal dengan content sections yang jelas.
4. CTA utama diletakkan konsisten di area bawah.
5. Hilangkan area kosong berlebihan.
6. Hindari banner iklan dalam mockup desain utama.
7. Semua layar harus terasa berasal dari satu design system.

---

## 6. Spesifikasi Per Layar

### 6.1 Language Selection

**Tujuan:** memilih bahasa awal aplikasi.

**Komponen utama:**
- ilustrasi global/language,
- headline jelas,
- subtitle singkat,
- dropdown card bahasa,
- link privacy policy,
- tombol utama `Continue`.

**Catatan redesign:**
- background krem muda,
- ilustrasi dibuat lebih besar dan lebih modern,
- area konten lebih seimbang,
- tombol utama full-width pill,
- tidak ada panel kuning besar yang terlalu berat.

---

### 6.2 Welcome Screen

**Konten:**
- judul “Hi, welcome to BeeTalk Lite”
- subtitle singkat
- ilustrasi komunikasi / support / social connection
- bottom card berisi CTA

**Komponen:**
- tombol utama: `Next`
- tombol sekunder: `Rate now`

**Catatan redesign:**
- hero illustration ditempatkan di tengah,
- CTA dibungkus dalam card putih agar rapi,
- visual dibuat ringan dan modern.

---

### 6.3 Landing Sign In / Register

**Konten:**
- ilustrasi social networking
- headline “Reach friends more broadly”
- subtitle penjelas
- dua aksi utama: `Sign in` dan `Register`

**Catatan redesign:**
- `Register` menjadi aksi primer,
- `Sign in` menjadi aksi sekunder,
- tombol ditempatkan dalam container yang konsisten dengan screen lain.

---

### 6.4 Sign In

**Konten:**
- ilustrasi keamanan / lock
- judul “Welcome back”
- email field
- password field
- forgot password
- tombol `Sign in`
- link `Register`

**Catatan redesign:**
- form ditempatkan di card putih besar,
- placeholder lebih jelas,
- field memiliki icon konsisten,
- CTA dibuat menonjol.

---

### 6.5 Create Account

**Konten:**
- title + subtitle
- email
- username
- full name
- password
- confirm password
- birth date
- gender chips
- bio textarea
- tombol `Create account`

**Catatan redesign:**
- form dipadatkan tapi tetap nyaman,
- input memakai radius konsisten,
- hero illustration kecil di atas untuk memberi karakter visual.

---

### 6.6 Complete Profile — Profile Photo (Initial)

**Konten:**
- judul flow `Complete your profile`
- progress 1/3
- section `Profile photo`
- preview avatar besar
- action card `Upload photo`
- action card `Choose avatar`
- info warning
- tombol `Next` disabled

**Catatan redesign:**
- state disabled harus jelas namun tetap elegan,
- action cards dibuat seimbang,
- area atas dan bawah lebih rapi.

---

### 6.7 Complete Profile — Profile Photo (Avatar Picker)

**Konten:**
- sama dengan layar initial,
- ditambah grid avatar selector,
- satu avatar dapat tampil selected,
- tombol `Next` dapat aktif jika avatar dipilih.

**Catatan redesign:**
- grid avatar memakai card terpisah,
- selected state memakai outline orange,
- avatar style mengikuti ilustrasi global aplikasi.

---

### 6.8 Complete Profile — Preferences

**Progress:** 2/3

**Konten:**
- summary card `Your preferences`
- `Interested in`: Men / Women / Both
- `Age range`: dual range slider
- `Maximum distance`: single slider
- tombol `Back` dan `Next`

**Catatan redesign:**
- gunakan card modular,
- selected state jelas,
- slider dibuat clean dan mudah dipahami,
- CTA bawah konsisten dengan screen lain.

---

### 6.9 Complete Profile — Location Access

**Progress:** 3/3

**Konten:**
- title `Enable location access`
- subtitle edukasi privasi
- illustration card map + location pin
- status row `Location enabled`
- primary state button
- info success
- info warning
- tombol `Back` dan `Finish`

**Catatan redesign:**
- state enabled harus lebih jelas,
- tone visual tetap ramah,
- green success area digunakan secukupnya,
- warning card tetap lembut, tidak terlalu agresif.

---

## 7. Komponen Inti

### 7.1 Buttons

#### Primary button
- full width atau prominent inline
- fill orange gradient/solid hangat
- text putih
- tinggi 52–56dp
- radius pill

#### Secondary button
- background putih / transparan
- border halus
- text gelap atau orange
- tinggi sama dengan primary

#### Disabled button
- background abu muda
- text abu sedang

### 7.2 Input Field

- rounded 18dp–20dp
- background `surface_soft`
- border tipis lembut
- tinggi 52–56dp
- icon berada di kiri
- eye/calendar icon di kanan jika perlu

### 7.3 Cards

- background putih
- radius 24dp
- shadow ringan
- padding 20–24dp

### 7.4 Chips / Segmented Controls

- outline lembut saat default
- fill lembut atau border orange saat selected
- gunakan icon sederhana bila perlu

### 7.5 Progress Indicator

- 3 segment horizontal
- active segment: orange
- inactive segment: beige muda
- konsisten di seluruh flow complete profile

---

## 8. Responsiveness

### Compact screens
- kurangi gap vertikal
- pertahankan area sentuh minimal 48dp
- izinkan konten scroll bila perlu

### Standard screens
- layout seperti mockup utama
- padding horizontal 24dp

### Tall screens
- distribusikan ruang kosong secara halus
- jangan biarkan CTA terlalu jauh tanpa anchor visual

### Form screens
- wajib berada dalam `ScrollView` / `LazyColumn`
- CTA dapat sticky di bawah atau ditempatkan setelah konten
- pastikan keyboard tidak menutup field aktif

---

## 9. Accessibility

- kontras teks harus cukup tinggi,
- target sentuh minimal 48x48dp,
- placeholder bukan satu-satunya label,
- tombol disabled tetap terbaca,
- selected state tidak hanya mengandalkan warna,
- ikon dekoratif jangan dibaca screen reader,
- gunakan content description untuk elemen penting.

---

## 10. Rekomendasi Implementasi Android

### Jetpack Compose
Gunakan:
- `Scaffold`
- `LazyColumn` atau `Column` + `verticalScroll()`
- `WindowInsets`
- reusable composables untuk:
  - `PrimaryButton`
  - `SecondaryButton`
  - `InputField`
  - `OptionChip`
  - `ProgressHeader`
  - `InfoCard`

### XML
Gunakan:
- `ConstraintLayout`
- `NestedScrollView`
- reusable drawable untuk radius dan stroke
- style/theme berbasis token desain

---

## 11. QA Checklist

- [ ] Semua layar konsisten secara warna, font, dan spacing.
- [ ] Tidak ada empty space berlebihan seperti desain lama.
- [ ] Form nyaman digunakan di layar kecil.
- [ ] CTA utama jelas di setiap layar.
- [ ] Progress setup profile konsisten dan mudah dipahami.
- [ ] Tidak ada ad banner di mockup final.
- [ ] Semua state penting (default, active, selected, disabled) terlihat jelas.
- [ ] Ilustrasi tetap harmonis dan tidak terlalu ramai.

---

## 12. Ringkasan

Redesign ini menyatukan seluruh flow BeeTalk Lite ke dalam satu sistem visual yang:

- **lebih modern**,
- **lebih bersih**,
- **lebih profesional**,
- **lebih responsif**,
- dan **lebih selaras** dengan arah desain warm minimal yang sudah dipilih.

Fokus utama redesign adalah membuat pengguna merasa nyaman, mudah memahami alur, dan lebih percaya pada kualitas aplikasi sejak onboarding sampai profile completion.


---

## 13. Detail Layout dan Ukuran Komponen

Ukuran berikut merupakan nilai awal untuk density Android standar. Gunakan constraint dan ukuran fleksibel; angka ini bukan koordinat absolut.

### 13.1 Screen container

| Properti | Nilai rekomendasi |
|---|---:|
| Horizontal screen padding | 20–24dp |
| Konten maksimal pada tablet / layar lebar | 480–560dp |
| Jarak antar section | 24–32dp |
| Jarak label ke input | 8dp |
| Jarak antar field | 16–20dp |
| Bottom CTA safe spacing | 16–24dp + navigation inset |

Untuk layar lebar, pusatkan konten dan batasi lebar form. Jangan meregangkan field sampai memenuhi seluruh lebar tablet.

### 13.2 Form field

| Properti | Nilai rekomendasi |
|---|---:|
| Tinggi field | 56dp |
| Radius | 16–18dp |
| Horizontal padding | 16dp |
| Leading icon | 20–22dp |
| Jarak icon ke teks | 12dp |
| Label | 14sp / semibold |
| Input text | 16sp / regular |
| Helper / error | 12–13sp |

Field memiliki state:
- **Default:** border `border_soft`, background `surface_soft`.
- **Focused:** border `primary`, boleh diberi focus ring tipis.
- **Filled:** teks `text_primary`.
- **Error:** border `#D94841`, pesan error di bawah field.
- **Disabled:** background `disabled_bg`, teks `disabled_text`.
- **Password visible:** ikon eye berubah sesuai status.

Jangan hanya mengandalkan placeholder sebagai label. Label tetap terlihat ketika pengguna mulai mengetik.

### 13.3 Buttons

| Properti | Primary | Secondary |
|---|---:|---:|
| Tinggi | 54–56dp | 54–56dp |
| Radius | 18dp / pill | 18dp / pill |
| Text | 16sp semibold | 16sp semibold |
| Horizontal padding | 20dp | 20dp |
| Border | none | 1dp `border_soft` |

CTA utama memiliki lebar penuh pada layar authentication dan onboarding. Untuk halaman dengan dua aksi, gunakan dua tombol dengan bobot lebar seimbang dan jarak 12dp.

### 13.4 Cards

| Properti | Nilai rekomendasi |
|---|---:|
| Padding | 20dp |
| Radius | 24dp |
| Border | 1dp `#F4EBDD` bila diperlukan |
| Elevation | 1–3dp, sangat lembut |
| Antar-card | 16dp |

Gunakan border atau perbedaan warna surface sebagai pemisah utama. Shadow hanya sebagai pelengkap.

---

## 14. Detail Tiap Screen dan Acceptance Criteria

### 14.1 Welcome Screen

**Susunan layout:**
1. Back button di kiri atas.
2. Headline dan subtitle.
3. Hero illustration di area tengah.
4. Bottom action card.
5. Dua CTA: `Next` dan `Rate now`.

**Perilaku:**
- `Next` melanjutkan onboarding.
- `Rate now` membuka halaman rating aplikasi jika tersedia; jika belum, jangan tampilkan aksi palsu.
- Back kembali ke layar sebelumnya.

**Acceptance:**
- Headline maksimal 2 baris pada layar compact.
- Ilustrasi tidak menutupi headline atau CTA.
- Kedua tombol memiliki tinggi dan baseline yang sama.

### 14.2 Landing Sign In / Register

**Susunan layout:**
1. Back button.
2. Hero illustration.
3. Headline `Reach friends more broadly`.
4. Deskripsi singkat.
5. Segmented action card `Sign in` dan `Register`.

**Perilaku:**
- `Sign in` membuka halaman login.
- `Register` membuka halaman create account.
- Selected/pressed state tidak boleh membingungkan karena keduanya merupakan navigasi.

**Acceptance:**
- Kedua pilihan terlihat setara dari segi ukuran.
- Tombol utama dapat dibedakan dengan warna orange.
- Teks deskripsi tetap terbaca pada layar sempit.

### 14.3 Sign In

**Susunan layout:**
1. Back button.
2. Ilustrasi keamanan berukuran sedang.
3. Card form.
4. Email.
5. Password dengan toggle visibility.
6. Forgot password.
7. CTA `Sign in`.
8. Link `Register`.

**Validasi:**
- Email wajib dan format email harus valid.
- Password wajib diisi.
- Tampilkan error dekat field terkait.
- Saat submit, tombol menampilkan loading dan mencegah submit ganda.
- Gunakan keyboard email untuk email dan password keyboard untuk password.

**Acceptance:**
- Form dapat discroll saat keyboard terbuka.
- Forgot password mudah ditemukan namun tidak lebih dominan dari CTA.
- Error tidak menyebabkan layout meloncat secara ekstrem.

### 14.4 Create Account

**Susunan layout:**
1. Header dengan back, title, dan subtitle.
2. Ilustrasi kecil sebagai aksen; jangan menghabiskan tinggi form.
3. Card/form utama.
4. Field Email, Username, Full name, Password, Confirm password, Birth date, Gender, Bio.
5. CTA `Create account`.

**Validasi:**
- Email harus valid.
- Username harus memenuhi aturan aplikasi dan ketersediaannya diperiksa oleh backend.
- Full name wajib sesuai kebijakan produk.
- Password mengikuti aturan keamanan aplikasi.
- Confirm password harus sama dengan password.
- Birth date harus divalidasi sesuai batas usia minimum dan kebijakan aplikasi.
- Gender mengikuti opsi yang benar-benar didukung produk.
- Bio bersifat opsional dan memiliki batas karakter yang jelas.

**Catatan privasi:**
- Jangan meminta data yang tidak diperlukan.
- Jelaskan penggunaan tanggal lahir jika ditampilkan.
- Data sensitif tidak boleh ditampilkan kembali secara tidak perlu.

**Acceptance:**
- Form menggunakan scroll container.
- CTA dapat diakses setelah seluruh field.
- Fokus keyboard bergerak ke field berikutnya secara logis.
- Error validasi memiliki pesan yang spesifik.

### 14.5 Complete Profile — Photo

**Susunan layout:**
1. Header progress `1 of 3`.
2. Title `Profile photo`.
3. Subtitle.
4. Preview foto/avatar.
5. Dua action cards `Upload photo` dan `Choose avatar`.
6. Avatar picker (ketika dibuka).
7. Helper / warning message.
8. Bottom CTA `Next`.

**Perilaku:**
- Upload membuka system photo picker.
- Pilih avatar menampilkan pilihan avatar yang tersedia.
- Avatar terpilih memiliki outline orange dan indikator selection.
- `Next` aktif hanya setelah pilihan foto/avatar valid.
- Pengguna dapat mengganti pilihan sebelum lanjut.

**Acceptance:**
- Grid avatar menggunakan 3 atau 4 kolom sesuai lebar yang tersedia.
- Ukuran avatar tetap konsisten dan tidak terdistorsi.
- State selected terlihat dengan outline dan indikator tambahan.

### 14.6 Complete Profile — Preferences

**Susunan layout:**
1. Header progress `2 of 3`.
2. Intro card `Your preferences`.
3. Card `Interested in`.
4. Card `Age range`.
5. Card `Maximum distance`.
6. Bottom action row `Back` dan `Next`.

**Perilaku:**
- Pilihan interest bersifat single-select kecuali aturan produk menyatakan lain.
- Age range menggunakan range slider dengan batas minimum dan maksimum.
- Maximum distance menggunakan slider tunggal.
- Nilai yang dipilih selalu ditampilkan sebagai teks.

**Acceptance:**
- Slider dapat digunakan dengan sentuhan dan accessibility action.
- Nilai minimum tidak dapat melewati nilai maksimum.
- Label angka tetap terbaca.
- Selected option tidak hanya dibedakan oleh warna.

### 14.7 Complete Profile — Location

**Susunan layout:**
1. Header progress `3 of 3`.
2. Title `Enable location access`.
3. Deskripsi mengapa lokasi diperlukan.
4. Illustration card.
5. Status permission.
6. CTA untuk meminta izin / membuka settings.
7. Privacy reassurance.
8. Bottom action row `Back` dan `Finish`.

**Perilaku:**
- Minta izin lokasi melalui Android runtime permission.
- Jangan mengasumsikan izin sudah aktif hanya dari tampilan.
- Jika izin ditolak, tampilkan penjelasan dan opsi yang sesuai.
- Jika permission diblokir permanen, arahkan pengguna ke App Settings.
- `Finish` hanya menyelesaikan onboarding sesuai aturan produk.

**Copy yang disarankan:**
- Title: `Enable location access`
- Description: `Use your location to discover people nearby. Your precise location is not shown on your public profile.`
- Success: `Location permission enabled`
- Denied: `Location access is off. You can enable it in settings.`

Jangan menjanjikan bahwa lokasi tidak pernah dibagikan apabila sistem backend menggunakan lokasi untuk fitur tertentu. Copy privasi harus sesuai perilaku aplikasi sebenarnya.

**Acceptance:**
- Status izin berasal dari permission Android aktual.
- Ada state loading, granted, denied, dan permanently denied.
- Tombol settings hanya muncul ketika relevan.
- Tidak ada klaim privasi yang tidak sesuai implementasi.

---

## 15. Navigation dan Flow

Urutan onboarding yang direkomendasikan:

```text
Language Selection
        |
     Welcome
        |
 Sign In / Register
      /       \
 Sign In    Create Account
                 |
       Complete Profile 1/3
          Profile Photo
                 |
       Complete Profile 2/3
            Preferences
                 |
       Complete Profile 3/3
              Location
                 |
           Main App
```

Aturan:
- Pertahankan pilihan bahasa ketika pengguna berpindah halaman.
- Jangan menghapus data form ketika pengguna kembali ke langkah sebelumnya.
- Simpan progress secara aman agar proses dapat dilanjutkan jika aplikasi tertutup.
- Tampilkan loading dan error state untuk operasi jaringan.
- Sediakan jalur keluar atau kembali yang jelas.

---

## 16. Asset dan Ilustrasi

Gunakan satu keluarga ilustrasi untuk semua layar:
- flat/semi-flat,
- bentuk sederhana,
- outline minimal,
- warna dominan cream, orange, charcoal, dan sedikit warna pendukung,
- karakter dengan proporsi dan gaya visual konsisten.

Rekomendasi:
- Ilustrasi onboarding: lebar maksimal 300dp pada ponsel standar.
- Ilustrasi header form: lebar 140–190dp.
- Avatar profile: rasio 1:1.
- Ikon UI: gunakan satu keluarga ikon outline atau rounded.
- Jangan mencampur ilustrasi 3D, emoji, dan flat vector dalam satu kelompok komponen.

Ilustrasi dekoratif harus memiliki deskripsi aksesibilitas kosong (`decorative`) jika tidak menyampaikan informasi penting. Ikon fungsional wajib memiliki label yang sesuai.

---

## 17. Responsive Test Matrix

Uji setidaknya pada konfigurasi berikut:

| Test | Lebar | Tinggi | Fokus |
|---|---:|---:|---|
| Small phone | 320dp | 640dp | Konten padat, CTA dan keyboard |
| Compact phone | 360dp | 720dp | Form dan ilustrasi |
| Standard phone | 393dp | 852dp | Layout utama |
| Large phone | 430dp | 932dp | Spacing dan proporsi |
| Large font | 393dp | 852dp | Font scale 1.3x–1.5x |
| Landscape | bervariasi | bervariasi | Scroll dan overflow |

Pastikan:
- tidak ada horizontal scrolling yang tidak disengaja,
- tidak ada konten tertutup keyboard,
- tombol tidak tertutup navigation bar,
- semua konten penting tetap dapat dicapai dengan scroll,
- layout tidak bergantung pada satu resolusi mockup.

---

## 18. Engineering Handoff

### Struktur reusable component

```text
design-system/
  color/
  typography/
  spacing/
  shape/
  elevation/

components/
  PrimaryButton
  SecondaryButton
  AppTextField
  PasswordTextField
  DateField
  SelectionChip
  SurfaceCard
  InfoBanner
  ProgressIndicator
  AvatarOption
  BottomActionBar

screens/
  LanguageSelectionScreen
  WelcomeScreen
  EntryScreen
  SignInScreen
  CreateAccountScreen
  ProfilePhotoScreen
  PreferencesScreen
  LocationScreen
```

### Prinsip implementasi
- Satu sumber token desain untuk seluruh aplikasi.
- Jangan menulis warna/radius berulang di setiap screen.
- Gunakan state UI yang eksplisit.
- Pisahkan validasi form dari tampilan.
- Tangani loading, empty, error, dan success state.
- Uji komponen pada font scaling dan ukuran layar berbeda.

---

## 19. Final Definition of Done

Redesign dapat dinyatakan selesai ketika:

- [ ] Semua screen menggunakan palet dan tipografi yang sama.
- [ ] Semua tombol dan input memakai komponen reusable.
- [ ] Seluruh form memiliki validasi dan pesan error yang jelas.
- [ ] Progress onboarding bekerja sesuai urutan.
- [ ] Permission lokasi mencerminkan status Android sebenarnya.
- [ ] Tidak ada iklan pada area mockup desain produk.
- [ ] Semua halaman dapat discroll ketika konten tidak muat.
- [ ] Safe area, keyboard, dan system bars telah diuji.
- [ ] Aksesibilitas dasar dan screen reader telah diperiksa.
- [ ] Semua ukuran dan warna berasal dari design token.
- [ ] Ilustrasi dan ikon konsisten dengan identitas BeeTalk Lite.

