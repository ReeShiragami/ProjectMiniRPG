package rpg.data;

import java.util.ArrayList;
import java.util.List;

import rpg.story.BattleRunner;
import rpg.story.BattleScene;
import rpg.story.DialogueScene;
import rpg.story.EndingScene;
import rpg.story.RewardScene;
import rpg.story.Scene;
import rpg.story.StoryView;

public final class StoryFactory {
    private StoryFactory() { }

    private static List<String> lines(String... s) { return List.of(s); }

    public static List<Scene> build(BattleRunner battle, StoryView view) {
        List<Scene> s = new ArrayList<>();

        //Prolog 
        s.add(new DialogueScene(lines(
            "Di suatu dunia yang mengandalkan pedang dan sihir dalam kehidupannya, tersebutlah Raja Iblis, sang penguasa yang bengis nan kejam. Dia adalah sosok pengendali sihir terkuat yang ada pada dunia ini.",
            "Dengan pasukannya, Raja Iblis menyerang daerah-daerah di kekuasaannya. Salah satunya adalah pemukiman ras manusia. Para manusia mau tidak mau harus turun tangan dalam menumpahkan darah mereka ke medan pertempuran.",
            "Pada akhirnya, sang Raja Iblis bersama pasukannya dapat dipukul mundur dari pemukiman tersebut. Kekuatan jahatnya tak lagi mampu menyentuh pemukiman manusia. Semenjak saat itu, manusia membangun peradabannya sendiri dan menugaskan para pemberani untuk melawan pasukan Raja Iblis.",
            "Suatu ketika, kekuatan Raja Iblis melemah. Kaisar dari peradaban manusia memerintahkan beberapa petualang untuk mencoba mengalahkannya. Salah satunya adalah Fuafua, seorang pemuda ahli pedang dan sihir. Mereka berangkat sembari dirayakan oleh para warga.",
            "Namun, dua tahun berlalu. Tiada kabar dari satu pun petualang. Para warga telah kehilangan harapan, termasuk Jack, ayah dari Fuafua.",
            "Jack tidak menerima anaknya telah kalah. Dengan sebilah pedang kecil dan kemampuannya bertarung, Jack memulai petualangannya untuk mencari anaknya sekaligus melawan Raja Iblis."), view));

        //Penjaga
        s.add(new DialogueScene(lines(
            "Jack menuju gerbang keluar kota. Sang Penjaga menanyakan keperluannya, kenapa ia ingin keluar dari kota yang aman dari pasukan iblis. Meski Jack menyatakan ingin menyelamatkan anaknya, ia tetap tidak diperbolehkan keluar. Melihat kegigihan Jack, Sang Penjaga akhirnya memberi syarat: Jack harus bisa menang melawannya.",
            "",
            "Sang Penjaga : Siapa namamu? Apa yang kamu lakukan di sini?",
            "Jack : Aku Jack. Aku ingin keluar dari Kota. Tolong biarkan aku lewat.",
            "Sang Penjaga : Tidak Boleh!",
            "Sang Penjaga : Menurut undang-undang kota, tidak diperbolehkan bagi warga sipil untuk keluar kota.",
            "Sang Penjaga : Di luar banyak pasukan Raja Iblis berkeliaran. Berbahaya bagi warga sipil seperti dirimu.",
            "Sang Penjaga : Lagipula apa kepentinganmu di luar sana?",
            "Jack : Bukan urusanmu.",
            "Sang Penjaga : Jika begitu, bukan urusanku juga jika aku tidak membukakan gerbang kota untukmu.",
            "Jack : (Menghela Nafas) Baik. Aku harus mencari anakku. Salah satu pahlawan yang ditugaskan untuk membunuh Raja Iblis 2 tahun silam.",
            "Sang Penjaga : Siapa nama anakmu?",
            "Jack : Fuafua.",
            "Sang Penjaga : .....",
            "Sang Penjaga : Oke. Aku akan membukakanmu gerbang keluar kota. Tapi setelah kamu memenangkan duel bersamaku.",
            "Jack : Bet."), view));

        s.add(new BattleScene(EnemyFactory::sangPenjaga,
            lines("[Adegan Pertarungan]"),
            lines("Jack dengan mudah mengalahkan Sang Penjaga. Dengan penuh kehormatan, Sang Penjaga membukakan gerbang keluar kota untuknya."),
            battle, view));

        s.add(new DialogueScene(lines(
            "Sang Penjaga : Sebelum kamu pergi, aku akan memberimu zirahku yang berada di pos penjaga. Itu akan membantumu bertahan dari serangan di luar sana.",
            "Jack : Menurutku itu ide yang buruk. Zirah besi yang berat seperti itu akan mengurangi kelincahanku.",
            "Sang Penjaga : Justru itu. Aku memberimu ini karena ini adalah zirah besi yang lebih ringan daripada yang kupakai.",
            "Sang Penjaga : Percayalah ini akan membantumu.",
            "Jack : Baiklah. Akan kuambil."), view));

        s.add(new RewardScene(ItemsFactory.ZIRAH_BESI_RINGAN, ItemsFactory.zirahBesiRingan(),
            lines("Jack mengambil zirah besi ringan dari pos penjaga."), view));

        s.add(new DialogueScene(lines(
            "Gerbang kota dibuka. Jack akhirnya bisa melanjutkan perjalanannya.",
            "",
            "Sang Penjaga : Selamat jalan",
            "",
            "Jack berjalan seorang diri keluar kota. Di sana ia menemukan bahwa daerah di luar pemukiman manusia tampak kosong. Tidak tampak satu pun tanda kehidupan manusia, hanya beberapa hewan liar.",
            "Di suatu padang rumput, seperti yang dikatakan Sang Penjaga, terdapat banyak sekali pasukan Raja Iblis berbentuk mayat hidup yang menghalangi perjalanannya. Ia pun bersiap sembari menghunus pedangnya."), view));

        //Mayat Hidup
        s.add(new BattleScene(EnemyFactory::mayatHidup,
            lines("Jack : Mayat Hidup? Ini akan mudah.", "[Adegan Pertarungan]"),
            lines("Jack : Bahkan tidak dalam 10.000 Tahun kalian bisa membunuhku."),
            battle, view));

        //Penyihir 
        s.add(new DialogueScene(lines(
            "Selesai menghabisi pasukan mayat hidup, Jack melanjutkan perjalanannya ke arah utara, tepat di mana menara penyihir berada. Ia tidak menyangka akan menemukan menara penyihir, dan harus bersiap bertarung untuk kedua kalinya.",
            "",
            "Penyihir : Jangan mendekat. Berdiri di sana.",
            "Jack : (Menghentikan langkahnya)",
            "Penyihir : Apa yang kamu lakukan di sini?",
            "Jack : Bukan urusanmu.",
            "Penyihir : Lebih baik kamu perhatikan dengan siapa kamu berbicara saat ini.",
            "Jack : Aku tidak peduli denganmu. Kecuali jika dirimu tahu di mana Raja Iblis berada.",
            "Penyihir : (Tertawa Kecil)",
            "Penyihir : Menurutmu siapa yang sedang kau hadapi sekarang?",
            "Penyihir : Aku adalah pemimpin Para Penyihir yang berada di bawah perintah Raja Iblis.",
            "Penyihir : Akan kuberi pelajaran kau, wahai Manusia Sombong."), view));

        s.add(new BattleScene(EnemyFactory::penyihir,
            lines("[Adegan Pertarungan]"),
            lines(
                "Penyihir : (Tersungkur)",
                "Jack : (Menodongkan Pedangnya) Menyerahlah. Kau tidak akan selamat kali ini.",
                "Penyihir : Kamu mungkin bisa membunuhku. Tapi Raja Iblis akan menghabisimu sebelum kamu sempat datang ke tempatnya.",
                "Jack : (Memenggal Kepalanya)"),
            battle, view));

        s.add(new RewardScene(ItemsFactory.LIONTIN_HIJAU, ItemsFactory.liontinHijau(),
            lines("Sepersekian detik kemudian jasad sang penyihir menjadi asap hitam, perlahan menghilang dengan sendirinya. Ia meninggalkan sebuah liontin dengan batu berwarna hijau di tengahnya. Jack mengambilnya."), view));

        s.add(new DialogueScene(lines(
            "Jack : Sebuah jimat? Sebaiknya kuambil.",
            "Jack : .....",
            "Jack : Jika di sini ada anak buah dari Raja Iblis, maka seharusnya tempatnya tidak jauh lagi. Aku akan meneruskan perjalananku.",
            "",
            "Jack menginvestigasi menara penyihir tersebut. Karena sang Penyihir telah mati, barang-barang sihir di dalam sana tidak lagi aktif. Di salah satu buku, ia membaca bahwa Raja Iblis bersemayam di salah satu gua pada lereng gunung yang tidak jauh dari sini. Lereng gunung tersebut dijaga oleh Beruang Besar Cokelat yang tidak segan-segan merobek siapa pun yang berani mendekat.",
            "Jack tidak merasa takut. Ia langsung menuju daerah tersebut hingga menemukan pintu gua yang ia yakini sama seperti pada buku. Sebelum sempat masuk, Beruang Besar Cokelat menunjukkan wujudnya dari atas lereng. Jack terkejut dengan kehadirannya."), view));

        //Beruang Cokelat Besar
        s.add(new BattleScene(EnemyFactory::beruangBesarCokelat,
            lines("Beruang Cokelat Besar : RRRRRAAAAAAAAAWWWWRRRR", "Jack : Tenang ini tidak akan lama.", "[Adegan Pertarungan]"),
            lines(
                "Beruang Cokelat Besar : (Tergeletak tak berdaya)",
                "Jack : Kata terakhir?",
                "Beruang Cokelat Besar : (Mencoba mencakar Jack sekali lagi)",
                "Jack : (Memotong kepalanya)",
                "Jack : Dasar tidak sopan."),
            battle, view));

        s.add(new RewardScene(ItemsFactory.RUNE_PAHLAWAN, ItemsFactory.runePahlawan(),
            lines(
                "Jack menyelesaikan pertempuran tersebut. Di depan gua terdapat sebuah rune berkilau yang tergeletak membisu.",
                "Itu adalah rune yang sama seperti yang ia berikan kepada Fuafua, anaknya."), view));

        s.add(new DialogueScene(lines(
            "Yakin anaknya berada di dalam gua, Jack lalu memasuki gua tersebut. Bagian dalamnya seperti kubah besar, di mana tepat di tengahnya terdapat sosok mengerikan Raja Iblis. Ia memakai jubah berwarna ungu-kehitaman dengan aura hitam mengelilinginya. Ukurannya jauh lebih besar daripada Beruang Besar Cokelat tadi.",
            "",
            "Raja Iblis : Wahai Manusia! Bagaimana bisa engkau sampai ke sini?",
            "Jack : Aku ke sini untuk membunuhmu.",
            "Raja Iblis : (Tertawa) Bagaimana bisa engkau membunuhku?",
            "Raja Iblis : Hanya karena telah melawan para bawahanku tidak bermakna engkau bisa mengalahkanku.",
            "Jack : Mari kita bertaruh siapa yang akan menang.",
            "Raja Iblis : Mari bertaruh!"), view));

        //5. Raja Iblis: SATU pertarungan, dua fase
        s.add(new BattleScene(EnemyFactory::rajaIblis,
            lines("[Adegan Pertarungan]"),
            lines(
                "Raja Iblis : (Berteriak Kesakitan)",
                "Jack : Di mana anakku Fuafua?",
                "Raja Iblis : Aku menahannya. Lewati dulu-",
                "Jack : (Menusuk tubuh Raja Iblis)"),
            lines(
                "Raja Iblis : Tidak! Aku masih belum kalah!",
                "Jack : Akui saja kekalahanmu, Raja Iblis.",
                "Raja Iblis : Aku tidak akan kalah oleh Ras Manusia sepertimu!",
                "Raja Iblis : (Berteriak)",
                "Raja Iblis v2 : Oh, how the tables have turned!",
                "Jack : .....",
                "[Adegan Pertarungan]"),
            battle, view));

        s.add(new DialogueScene(lines(
            "Seketika lantai gua tersebut luruh karena energi dahsyat yang dihasilkan oleh kematian Raja Iblis, menjatuhkan Jack ke ruangan lain seperti ruangan altar yang luas.",
            "Ketika tersadar, Jack mendapati di sekeliling ruangan altar itu terdapat jeruji besi yang di dalamnya berisi manusia. Dengan sisa tenaganya, Jack membebaskan mereka semua satu per satu.",
            "Mereka mengatakan bahwa Raja Iblis mengurung manusia untuk mempelajari bagaimana manusia bertahan, sebagai siasat mengalahkan peradaban manusia.",
            "Di balik ruangan jeruji besi yang terakhir, sosok bersuara yang Jack kenal terdengar di telinganya."), view));

        //Ending
        s.add(new EndingScene(lines("Fuafua : Hai, Ayah."), view));

        return s;
    }
}