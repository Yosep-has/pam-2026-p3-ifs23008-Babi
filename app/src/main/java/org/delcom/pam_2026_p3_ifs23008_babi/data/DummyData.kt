package org.delcom.pam_2026_p3_ifs23008_babi.data

import org.delcom.pam_2026_p3_ifs23008_babi.R

object DummyData {
    fun getPigData(): List<PigData> {
        return listOf(
            PigData(
                nama = "Yorkshire (Large White)",
                gambar = R.drawable.yorkshire,
                deskripsi = "Babi Yorkshire berasal dari wilayah Yorkshire di Inggris dan dikembangkan sejak abad ke-18 untuk menghasilkan pertumbuhan cepat dan kualitas daging yang baik. Ras ini menyebar luas ke Eropa, Amerika, Asia, dan Indonesia.",
                ciriCiri = "Tubuh putih bersih, panjang, punggung lurus, telinga berdiri tegak, kaki kuat dan kokoh.",
                keunggulan = "Pertumbuhan cepat, efisiensi pakan tinggi, persentase daging tinggi dengan lemak rendah."
            ),
            PigData(
                nama = "Landrace",
                gambar = R.drawable.landrace,
                deskripsi = "Babi Landrace berasal dari Denmark dan dikembangkan melalui pemuliaan jangka panjang untuk meningkatkan produksi daging dan kemampuan reproduksi.",
                ciriCiri = "Tubuh panjang dan ramping, kepala kecil, telinga panjang terkulai ke depan.",
                keunggulan = "Indukan unggul, jumlah anak banyak, produksi susu tinggi, pertumbuhan cepat."
            ),
            PigData(
                nama = "Duroc",
                gambar = R.drawable.duroc,
                deskripsi = "Ras Duroc berasal dari Amerika Serikat dan dikembangkan pada abad ke-19 untuk menghasilkan daging berkualitas tinggi.",
                ciriCiri = "Warna merah kecoklatan, punggung melengkung, hidung pendek, bulu halus.",
                keunggulan = "Kualitas daging sangat baik, tekstur lembut, efisiensi pakan tinggi."
            ),
            PigData(
                nama = "Hampshire",
                gambar = R.drawable.hampshire,
                deskripsi = "Babi Hampshire berasal dari Inggris dan dikembangkan lebih lanjut di Amerika Serikat sebagai babi pedaging unggul.",
                ciriCiri = "Warna hitam dengan pita putih di bahu dan kaki depan, kepala tegas.",
                keunggulan = "Pertumbuhan cepat, kemampuan reproduksi baik, umur produktif panjang."
            ),
            PigData(
                nama = "VDL (Veredeld Duits Landvarken)",
                gambar = R.drawable.vdl,
                deskripsi = "VDL berasal dari Jerman dan merupakan hasil persilangan babi lokal dengan ras unggul Eropa.",
                ciriCiri = "Kepala besar, telinga panjang ke depan, tubuh panjang dan berotot.",
                keunggulan = "Produksi daging tinggi, pertumbuhan cepat, adaptif terhadap peternakan intensif."
            ),
            PigData(
                nama = "Berkshire",
                gambar = R.drawable.berkshire,
                deskripsi = "Babi Berkshire berasal dari Inggris dan dikenal sebagai ras babi tertua dengan kualitas daging premium.",
                ciriCiri = "Warna hitam dengan kaki, moncong, dan ekor putih, tubuh kompak.",
                keunggulan = "Marbling tinggi, daging empuk, cita rasa khas bernilai ekonomi tinggi."
            ),
            PigData(
                nama = "Tamworth",
                gambar = R.drawable.tamworth,
                deskripsi = "Babi Tamworth berasal dari Inggris dan termasuk ras babi tertua yang masih dipelihara.",
                ciriCiri = "Warna merah keemasan, tubuh ramping, telinga tegak.",
                keunggulan = "Tahan lingkungan, cocok untuk sistem tradisional."
            ),
            PigData(
                nama = "Pietrain",
                gambar = R.drawable.pietrain,
                deskripsi = "Babi Pietrain berasal dari Belgia dan dikembangkan untuk menghasilkan persentase daging sangat tinggi.",
                ciriCiri = "Putih dengan bercak hitam, tubuh pendek namun sangat berotot.",
                keunggulan = "Kadar lemak rendah, kualitas karkas sangat baik."
            ),
            PigData(
                nama = "Chester White",
                gambar = R.drawable.chester_white,
                deskripsi = "Babi Chester White berasal dari Amerika Serikat dan banyak digunakan sebagai indukan dalam peternakan komersial.",
                ciriCiri = "Tubuh putih besar dan panjang, telinga terkulai.",
                keunggulan = "Reproduksi baik, produksi susu tinggi, daya tahan tubuh kuat."
            ),
            PigData(
                nama = "Babi Bali",
                gambar = R.drawable.babi_bali,
                deskripsi = "Babi Bali adalah babi lokal Indonesia yang berkembang secara alami dan berperan penting dalam budaya Bali.",
                ciriCiri = "Ukuran kecil, warna hitam atau hitam kecoklatan, bulu kasar.",
                keunggulan = "Tahan penyakit, adaptasi lingkungan lokal sangat baik."
            ),
        )
    }
}