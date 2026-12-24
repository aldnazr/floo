package com.anydev.floo.core.data

import androidx.compose.ui.graphics.vector.ImageVector
import com.anydev.floo.core.icons.directions_run
import com.anydev.floo.core.icons.forest
import com.anydev.floo.core.icons.music_note
import com.anydev.floo.core.icons.photo_camera
import com.anydev.floo.core.icons.sports_esports
import java.text.NumberFormat
import java.util.Locale

enum class ProductCategory(
    val id: String,
    val label: String,
    val icon: ImageVector? = null,
) {
    ALL("all", "Semua"),
    CAMERA_DRONE("kamera-drone", "Kamera & Drone", photo_camera),
    ELECTRONICS_GAMING("elektronik-gaming", "Elektronik & Gaming", sports_esports),
    SPORTS("olahraga", "Olahraga", directions_run),
    CAMPING("camping", "Camping", forest),
    MUSIC("musik", "Musik", music_note),
}

enum class UserRole {
    RENTER,
    LENDER,
}

data class RentalProduct(
    val id: String,
    val title: String,
    val description: String = "",
    val categoryId: String,
    val dailyPrice: Int,
    val deposit: Int,
    val rating: Double,
    val reviewCount: Int,
    val distanceKm: Double,
    val ownerName: String,
    val ownerLocation: String,
    val ownerReplyTime: String,
    val ownerRating: Double,
    val ownerAvatarUrl: String,
    val imageUrls: List<String>,
    val sourcePhotoUrl: String = "",
    val bookedDays: Set<Int> = setOf(17, 18, 25, 26),
    val defaultSelectedDays: Set<Int> = setOf(20, 21, 22),
    val specialTerms: String = "Wajib foto unboxing saat diterima dan kembalikan barang dalam kondisi bersih serta lengkap.",
)

enum class OrderStatus(val filterLabel: String) {
    ACTIVE("Sedang Disewa"),
    PENDING("Menunggu"),
    DONE("Selesai"),
}

data class OrderRecord(
    val invoiceId: String,
    val status: OrderStatus,
    val statusBadgeText: String,
    val productId: String,
    val dateRangeLabel: String,
    val returnDeadlineLabel: String,
    val metaSubtitle: String,
    val totalLabel: String,
    val totalAmount: Int,
    val rentalDays: Int = 2,
    val shippingName: String = "Kurir Instan (1–3 Jam)",
    val shippingFee: Int = 25_000,
    val actionLabel: String,
)

data class ChatThread(
    val id: String,
    val storeName: String,
    val lastMessage: String,
    val timestamp: String,
    val unreadCount: Int,
    val avatarUrl: String,
    val productTitle: String,
    val isFromStore: Boolean,
)

data class ShippingOption(
    val id: String,
    val title: String,
    val description: String,
    val fee: Int,
)

data class PaymentMethodOption(
    val id: String,
    val title: String,
    val subtitle: String,
)

data class TimelineStep(
    val stepNumber: Int,
    val title: String,
    val subtitle: String,
    val completed: Boolean = false,
    val active: Boolean = false,
)

object FlooImageUrls {
    const val RUNNING_SHOES_ADIDAS =
        "https://images.unsplash.com/photo-1691067951700-138ca8f4841f?w=800&q=80&auto=format&fit=crop"
    const val CAMERA_SONY_A7 =
        "https://images.unsplash.com/photo-1692030180082-c468ed11a108?w=800&q=80&auto=format&fit=crop"
    const val DRONE_DJI_MAVIC_PRO =
        "https://images.unsplash.com/photo-1532989029401-439615f3d4b4?w=800&q=80&auto=format&fit=crop"
    const val CAMPING_TENT_DOME =
        "https://images.unsplash.com/photo-1571687949921-1306bfb24b72?w=800&q=80&auto=format&fit=crop"
    const val MOUNTAIN_BIKE_GHOST =
        "https://images.unsplash.com/photo-1673121414328-52eff37bc6d0?w=800&q=80&auto=format&fit=crop"
    const val PROJECTOR_BENQ_WXGA =
        "https://images.unsplash.com/photo-1528395874238-34ebe249b3f2?w=800&q=80&auto=format&fit=crop"
    const val PS5_DUALSENSE =
        "https://images.unsplash.com/photo-1664092815283-19c6196f5319?w=800&q=80&auto=format&fit=crop"
    const val ACOUSTIC_GUITAR =
        "https://images.unsplash.com/photo-1778154904340-1e99b32d0ac7?w=800&q=80&auto=format&fit=crop"
    const val AVATAR_LENSA_KITA =
        "https://lh3.googleusercontent.com/aida/ALJJyrBRTSrjHJexyEhg6EJtO4nBjR6em7c2gpHj_TGb6qtFXyvZcgXsR0TJOltjvTTDVSKKlWgzKLGrkMay4g2QSlu4KQE8fVpnK8OLG8QrMRBAZ56Z1fwmP4-C3u76YAr4QZsyk-n-kg8ezziuwc3GnXlCKLOLBQoFQ64Uo-3fUIL4O4PDMr5gG-kQsSxxJ6jNPbJHhWEUB1qiuq4bsbHZrEWGBfFpe7O71rp-3Vht7ACByMVgvI9FuuJiAeA-Pw"
    const val FLOO_LOGO =
        "https://lh3.googleusercontent.com/aida/ALJJyrCqDI7LRGmW6X3EquiEzW9oLpK1C5U6zt3ft8nij87emmf3UGGkDpgrDqDD5qIgPLrLrPOn2vCcPSuMa6KcIbqt9Q_oJvz_CF-_iQzH_jS6HAE2QoosovyIbHRUCYqE7gipJRxlKrDwAgdreC3LlRX-ZPxFjC3-gpWxRo86JSYQxQIUZtmAXHNg5RiXwnGhBdcDlkRhq26hOPB-sBkxwgU-09e9h8X3kyU4Lxi5NFkTtMqyE8MoIuOjCJWbGGcPVoyrvnA"
}

object FlooMockData {
    val locations = listOf(
        "Surabaya Barat",
        "Surabaya Pusat",
        "Surabaya Timur",
        "Sidoarjo",
        "Gresik",
    )

    val initialProducts: List<RentalProduct> = listOf(
        RentalProduct(
            id = "1",
            title = "Sepatu Lari Adidas",
            description = "Sepatu lari Adidas berbahan mesh ringan dengan tiga garis khas, cocok untuk jogging dan latihan harian.",
            categoryId = "olahraga",
            dailyPrice = 75_000,
            deposit = 100_000,
            rating = 4.8,
            reviewCount = 54,
            distanceKm = 1.4,
            ownerName = "RunGear Surabaya",
            ownerLocation = "Surabaya Barat",
            ownerReplyTime = "Balas ± 12 menit",
            ownerRating = 4.8,
            ownerAvatarUrl = FlooImageUrls.AVATAR_LENSA_KITA,
            imageUrls = listOf(FlooImageUrls.RUNNING_SHOES_ADIDAS),
            sourcePhotoUrl = "https://unsplash.com/photos/GWTnBqB7HdU",
            bookedDays = setOf(18, 25),
            defaultSelectedDays = setOf(20, 21),
            specialTerms = "Pastikan sepatu dikembalikan dalam keadaan kering dan bersih tanpa lumpur tebal.",
        ),
        RentalProduct(
            id = "2",
            title = "Kamera Mirrorless Sony A7",
            description = "Kamera mirrorless Sony seri α7 dengan lensa besar, cocok untuk foto dan video acara, wisuda, dan konten.",
            categoryId = "kamera-drone",
            dailyPrice = 250_000,
            deposit = 350_000,
            rating = 4.9,
            reviewCount = 128,
            distanceKm = 1.8,
            ownerName = "Lensa Kita Surabaya",
            ownerLocation = "Surabaya Barat",
            ownerReplyTime = "Balas ± 10 menit",
            ownerRating = 4.9,
            ownerAvatarUrl = FlooImageUrls.AVATAR_LENSA_KITA,
            imageUrls = listOf(FlooImageUrls.CAMERA_SONY_A7),
            sourcePhotoUrl = "https://unsplash.com/photos/4XYGL6M4kjA",
            bookedDays = setOf(17, 18, 25, 26),
            defaultSelectedDays = setOf(20, 21, 22),
            specialTerms = "Wajib foto unboxing saat diterima dan kembalikan baterai dalam kondisi terisi.",
        ),
        RentalProduct(
            id = "3",
            title = "Drone DJI Mavic Pro",
            description = "Drone DJI Mavic Pro untuk foto dan video udara, cocok untuk dokumentasi acara dan konten traveling.",
            categoryId = "kamera-drone",
            dailyPrice = 350_000,
            deposit = 500_000,
            rating = 4.9,
            reviewCount = 87,
            distanceKm = 2.6,
            ownerName = "Lensa Kita Surabaya",
            ownerLocation = "Surabaya Barat",
            ownerReplyTime = "Balas ± 10 menit",
            ownerRating = 4.9,
            ownerAvatarUrl = FlooImageUrls.AVATAR_LENSA_KITA,
            imageUrls = listOf(FlooImageUrls.DRONE_DJI_MAVIC_PRO),
            sourcePhotoUrl = "https://unsplash.com/photos/0VfnZbQd98c",
            bookedDays = setOf(17, 23, 24),
            defaultSelectedDays = setOf(20, 21, 22),
            specialTerms = "Wajib terbang di area aman (non-NFZ) dan kembalikan seluruh baling-baling cadangan.",
        ),
        RentalProduct(
            id = "4",
            title = "Tenda Camping Dome",
            description = "Tenda dome oranye untuk camping di gunung dan pantai, mudah dipasang dan tahan cuaca ringan.",
            categoryId = "camping",
            dailyPrice = 75_000,
            deposit = 100_000,
            rating = 4.9,
            reviewCount = 92,
            distanceKm = 3.1,
            ownerName = "Outdoor Pro Jatim",
            ownerLocation = "Surabaya Timur",
            ownerReplyTime = "Balas ± 8 menit",
            ownerRating = 4.9,
            ownerAvatarUrl = FlooImageUrls.AVATAR_LENSA_KITA,
            imageUrls = listOf(FlooImageUrls.CAMPING_TENT_DOME),
            sourcePhotoUrl = "https://unsplash.com/photos/wTVr4HR4SBI",
            bookedDays = setOf(19, 25, 26),
            defaultSelectedDays = setOf(20, 21, 22),
            specialTerms = "Pastikan pasak dan frame lengkap saat dikembalikan. Jemur kering bila basah.",
        ),
        RentalProduct(
            id = "5",
            title = "Sepeda Gunung Ghost",
            description = "Sepeda gunung rangka merah dengan suspensi depan dan ban knobby, siap untuk trail dan jalanan berbatu.",
            categoryId = "olahraga",
            dailyPrice = 100_000,
            deposit = 200_000,
            rating = 4.8,
            reviewCount = 46,
            distanceKm = 2.9,
            ownerName = "TrailBike SBY",
            ownerLocation = "Surabaya Pusat",
            ownerReplyTime = "Balas ± 15 menit",
            ownerRating = 4.8,
            ownerAvatarUrl = FlooImageUrls.AVATAR_LENSA_KITA,
            imageUrls = listOf(FlooImageUrls.MOUNTAIN_BIKE_GHOST),
            sourcePhotoUrl = "https://unsplash.com/photos/jcEm3fAXhFw",
            bookedDays = setOf(17, 18, 27),
            defaultSelectedDays = setOf(20, 21),
            specialTerms = "Cek tekanan ban dan fungsi rem sebelum berangkat. Termasuk helm dan kunci gembok.",
        ),
        RentalProduct(
            id = "6",
            title = "Proyektor BenQ WXGA",
            description = "Proyektor BenQ resolusi WXGA untuk presentasi, nobar, dan home cinema di ruangan gelap.",
            categoryId = "elektronik-gaming",
            dailyPrice = 150_000,
            deposit = 200_000,
            rating = 4.8,
            reviewCount = 63,
            distanceKm = 1.6,
            ownerName = "Visual Rent SBY",
            ownerLocation = "Surabaya Pusat",
            ownerReplyTime = "Balas ± 10 menit",
            ownerRating = 4.8,
            ownerAvatarUrl = FlooImageUrls.AVATAR_LENSA_KITA,
            imageUrls = listOf(FlooImageUrls.PROJECTOR_BENQ_WXGA),
            sourcePhotoUrl = "https://unsplash.com/photos/EEnJpGHkU4k",
            bookedDays = setOf(24, 25),
            defaultSelectedDays = setOf(20, 21),
            specialTerms = "Tunggu kipas pendingin mati otomatis sebelum mencabut kabel daya. Termasuk kabel HDMI.",
        ),
        RentalProduct(
            id = "7",
            title = "Controller PS5 DualSense",
            description = "Controller DualSense PlayStation 5 warna putih-hitam, cocok sebagai stik tambahan untuk main berdua.",
            categoryId = "elektronik-gaming",
            dailyPrice = 50_000,
            deposit = 75_000,
            rating = 4.9,
            reviewCount = 74,
            distanceKm = 1.1,
            ownerName = "PlayHub Surabaya",
            ownerLocation = "Surabaya Barat",
            ownerReplyTime = "Balas ± 5 menit",
            ownerRating = 4.9,
            ownerAvatarUrl = FlooImageUrls.AVATAR_LENSA_KITA,
            imageUrls = listOf(FlooImageUrls.PS5_DUALSENSE),
            sourcePhotoUrl = "https://unsplash.com/photos/wjER4Ywen0M",
            bookedDays = setOf(18, 26),
            defaultSelectedDays = setOf(20, 21),
            specialTerms = "Jaga tombol dan analog agar tetap responsif. Kembalikan beserta kabel charger USB-C.",
        ),
        RentalProduct(
            id = "8",
            title = "Gitar Akustik",
            description = "Gitar akustik kayu cokelat terang dengan pickguard hitam, cocok untuk latihan, tampil, dan rekaman sederhana.",
            categoryId = "musik",
            dailyPrice = 50_000,
            deposit = 75_000,
            rating = 4.7,
            reviewCount = 39,
            distanceKm = 2.2,
            ownerName = "Nada Rental Studio",
            ownerLocation = "Surabaya Timur",
            ownerReplyTime = "Balas ± 18 menit",
            ownerRating = 4.7,
            ownerAvatarUrl = FlooImageUrls.AVATAR_LENSA_KITA,
            imageUrls = listOf(FlooImageUrls.ACOUSTIC_GUITAR),
            sourcePhotoUrl = "https://unsplash.com/photos/prubI2zTc2A",
            bookedDays = setOf(25, 26, 28),
            defaultSelectedDays = setOf(20, 21),
            specialTerms = "Simpan kembali di dalam softcase setelah dipakai. Jangan biarkan di tempat lembap atau panas berlebih.",
        ),
    )

    val shippingOptions: List<ShippingOption> = listOf(
        ShippingOption(
            id = "instant",
            title = "Kurir Instan (1–3 Jam)",
            description = "Direkomendasikan untuk dalam kota agar barang cepat tiba dan aman.",
            fee = 25_000,
        ),
        ShippingOption(
            id = "regular",
            title = "Ekspedisi Reguler (2–4 Hari)",
            description = "Cocok untuk pengiriman luar kota dengan pelacakan resi otomatis.",
            fee = 15_000,
        ),
    )

    val paymentMethods: List<PaymentMethodOption> = listOf(
        PaymentMethodOption(
            id = "va",
            title = "Virtual Account",
            subtitle = "BCA, Mandiri, BRI, BNI",
        ),
        PaymentMethodOption(
            id = "ewallet",
            title = "E-Wallet",
            subtitle = "GoPay, OVO, DANA, ShopeePay",
        ),
    )

    val initialOrders: List<OrderRecord> = listOf(
        OrderRecord(
            invoiceId = "FLOO-20260518-8492",
            status = OrderStatus.ACTIVE,
            statusBadgeText = "Sedang Disewa",
            productId = "2",
            dateRangeLabel = "20–22 Mei 2026",
            returnDeadlineLabel = "22 Mei, 17:00 WIB",
            metaSubtitle = "20–22 Mei 2026 • Sisa 2 hari 14 jam",
            totalLabel = "Total + Deposit",
            totalAmount = 1_125_000,
            rentalDays = 3,
            actionLabel = "Detail & Bukti",
        ),
        OrderRecord(
            invoiceId = "FLOO-20260521-9104",
            status = OrderStatus.PENDING,
            statusBadgeText = "Menunggu Bayar",
            productId = "6",
            dateRangeLabel = "24–25 Mei 2026",
            returnDeadlineLabel = "25 Mei, 17:00 WIB",
            metaSubtitle = "24–25 Mei 2026 • Kurir Instan",
            totalLabel = "Total Tagihan",
            totalAmount = 525_000,
            rentalDays = 2,
            actionLabel = "Bayar Simulasi",
        ),
        OrderRecord(
            invoiceId = "FLOO-20260502-6031",
            status = OrderStatus.DONE,
            statusBadgeText = "Selesai • Deposit Cair",
            productId = "4",
            dateRangeLabel = "2–4 Mei 2026",
            returnDeadlineLabel = "4 Mei, 17:00 WIB",
            metaSubtitle = "2–4 Mei 2026 • Deposit kembali Rp 100.000",
            totalLabel = "Total Sewa",
            totalAmount = 225_000,
            rentalDays = 3,
            actionLabel = "Sewa Lagi",
        ),
    )

    val chatThreads: List<ChatThread> = listOf(
        ChatThread(
            id = "chat-1",
            storeName = "Lensa Kita Surabaya",
            lastMessage = "Barang sudah siap diambil atau dikirim kurir instan ya Kak.",
            timestamp = "10:24",
            unreadCount = 2,
            avatarUrl = FlooImageUrls.CAMERA_SONY_A7,
            productTitle = "Kamera Mirrorless Sony A7",
            isFromStore = true,
        ),
        ChatThread(
            id = "chat-2",
            storeName = "PlayHub Surabaya",
            lastMessage = "Unit tersedia untuk tanggal 24–25 Mei, sudah termasuk kabel USB-C.",
            timestamp = "Kemarin",
            unreadCount = 1,
            avatarUrl = FlooImageUrls.PS5_DUALSENSE,
            productTitle = "Controller PS5 DualSense",
            isFromStore = true,
        ),
        ChatThread(
            id = "chat-3",
            storeName = "Outdoor Pro Jatim",
            lastMessage = "Terima kasih, kondisi tenda bersih & lengkap. Deposit sudah cair!",
            timestamp = "4 Mei",
            unreadCount = 0,
            avatarUrl = FlooImageUrls.CAMPING_TENT_DOME,
            productTitle = "Tenda Camping Dome",
            isFromStore = true,
        ),
        ChatThread(
            id = "chat-4",
            storeName = "Visual Rent SBY",
            lastMessage = "Sudah termasuk kabel HDMI dan tas penyimpanan proyektor ya kak.",
            timestamp = "28 Apr",
            unreadCount = 0,
            avatarUrl = FlooImageUrls.PROJECTOR_BENQ_WXGA,
            productTitle = "Proyektor BenQ WXGA",
            isFromStore = true,
        ),
    )

    val payoutBanks = listOf(
        "Bank BCA",
        "Bank Mandiri",
        "Bank BRI",
        "Bank BNI",
        "GoPay",
        "OVO",
    )

    val appLanguages = listOf(
        "Indonesia",
        "English",
    )

    val notifications = listOf(
        "Pesanan FLOO-20260518-8492 sedang dalam masa sewa aktif.",
        "Jangan lupa unggah foto unboxing untuk perlindungan deposit.",
        "Pembayaran simulasi Rp 1.125.000 telah terkonfirmasi.",
    )

    val orderTimelineSteps = listOf(
        TimelineStep(1, "Dibayar", "18 Mei, 14:20 WIB", completed = true),
        TimelineStep(2, "Dikemas", "19 Mei, 16:00 WIB", completed = true),
        TimelineStep(3, "Dikirim (Kurir Instan)", "20 Mei, 09:10 WIB", completed = true),
        TimelineStep(4, "Diterima", "20 Mei, 10:12 WIB", completed = true),
        TimelineStep(5, "Sedang Disewa (Aktif)", "Batas kembali 22 Mei, 17:00 WIB", active = true),
        TimelineStep(6, "Dikembalikan", "Upload foto akhir & kirim kurir"),
        TimelineStep(7, "Selesai", "Deposit Rp 350.000 cair ke saldo"),
    )

    val storeInventoryIds = listOf("2", "3", "4")
}

fun formatRupiah(amount: Int): String {
    val locale = Locale("in", "ID")
    val formatter = NumberFormat.getNumberInstance(locale)
    return "Rp ${formatter.format(amount)}"
}

fun formatShortDeposit(amount: Int): String {
    return if (amount >= 1_000) {
        "Deposit Rp ${amount / 1_000}rb"
    } else {
        "Deposit ${formatRupiah(amount)}"
    }
}

fun parseRupiahDigits(input: String, fallback: Int): Int {
    val digits = input.filter { it.isDigit() }
    return digits.toIntOrNull() ?: fallback
}
