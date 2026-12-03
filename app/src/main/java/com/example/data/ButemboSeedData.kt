package com.example.data

import com.example.R
import com.example.model.ActivityType
import com.example.model.ChatMessage
import com.example.model.ChatThread
import com.example.model.LocalOrder
import com.example.model.LocalPromotion
import com.example.model.Offering
import com.example.model.OrderStatus
import com.example.model.RecentActivityItem
import com.example.model.ServiceCategory

object ButemboSeedData {

    val quartiers = listOf(
        "Kimemi",
        "Centre-Ville",
        "Bulengera",
        "Mususa",
        "Katwa",
        "Vutsundo"
    )

    val promotions = listOf(
        LocalPromotion(
            id = "promo_1",
            title = "Butembo Market Week",
            subtitle = "Zero delivery fee across Kimemi, Mususa & Centre-Ville on verified orders.",
            badge = "LOCAL PROMO",
            targetOfferingId = "off_solar",
            imageRes = R.drawable.img_hero_butembo
        ),
        LocalPromotion(
            id = "promo_2",
            title = "Kivu Highland Harvest",
            subtitle = "Freshly roasted North Kivu Arabica directly from Butembo growers.",
            badge = "DIRECT FARM",
            targetOfferingId = "off_coffee",
            imageRes = R.drawable.img_market_coffee
        )
    )

    val offerings = listOf(
        Offering(
            id = "off_solar",
            title = "Portable Solar Power Kit 150W",
            subtitle = "LiFePO4 battery + 2 USB-C ports + LED lantern",
            description = "Reliable backup power designed for Butembo homes and boutiques. Includes 150W portable station, high-efficiency solar panel, and bright rechargeable LED lantern. 12-month local warranty at Galerie Katwa.",
            category = ServiceCategory.MARKETPLACE,
            priceUsd = 85.0,
            priceCdf = 238000,
            quartier = "Centre-Ville",
            sellerId = "seller_kambale",
            sellerName = "Kambale Solar Tech",
            sellerVerified = true,
            rating = 4.9,
            imageRes = R.drawable.img_market_solar,
            badgeText = "Top Rated",
            specs = listOf(
                "Capacity" to "150Wh LiFePO4",
                "Charging" to "Solar + AC Adapter",
                "Warranty" to "12 Months Local",
                "Pickup" to "Rue Kinshasa, Centre-Ville"
            )
        ),
        Offering(
            id = "off_coffee",
            title = "North Kivu Roasted Arabica (1 kg)",
            subtitle = "Washed highland beans • Whole bean or ground",
            description = "Single-origin washed Arabica grown on the hills surrounding Butembo and Lubero. Notes of dark cocoa, citrus blossom, and caramel. Roasted fresh every Tuesday and Friday.",
            category = ServiceCategory.AGRICULTURE,
            priceUsd = 14.0,
            priceCdf = 39200,
            priceUnit = "/ kg",
            quartier = "Katwa",
            sellerId = "seller_kavira",
            sellerName = "Kavira Mbambu Roastery",
            sellerVerified = true,
            rating = 4.9,
            imageRes = R.drawable.img_market_coffee,
            badgeText = "Fresh Harvest",
            specs = listOf(
                "Origin" to "Lubero–Butembo Hills",
                "Roast" to "Medium-Dark",
                "Pack Size" to "1 kg Sealed Kraft",
                "Delivery" to "Same-day in Butembo"
            )
        ),
        Offering(
            id = "off_delivery_moto",
            title = "Express Moto Courier — Citywide",
            subtitle = "Under 25 min pickup • Parcels, food & documents",
            description = "Fast and tracked motorbike delivery anywhere in Kimemi, Bulengera, Mususa, and Vulamba. Ideal for shop owners sending orders to customers or urgent document drop-offs.",
            category = ServiceCategory.DELIVERY,
            priceUsd = 2.5,
            priceCdf = 7000,
            priceUnit = "/ trip",
            quartier = "Kimemi",
            sellerId = "seller_paluku",
            sellerName = "Paluku Express Moto",
            sellerVerified = true,
            rating = 4.8,
            badgeText = "25 min ETA",
            specs = listOf(
                "Coverage" to "All 4 Communes",
                "Max Load" to "25 kg Parcel Box",
                "Hours" to "06:30 – 20:30",
                "Payment" to "Cash, M-Pesa, Airtel"
            )
        ),
        Offering(
            id = "off_transport_beni",
            title = "Butembo → Beni / Goma Express Shuttle",
            subtitle = "Daily 06:00 & 13:00 departures • Air-conditioned",
            description = "Comfortable daily passenger & luggage shuttle from Rond-Point VGH to Beni and Goma connections. Reserved seating with verified drivers and luggage tags.",
            category = ServiceCategory.TRANSPORT,
            priceUsd = 12.0,
            priceCdf = 33600,
            priceUnit = "/ seat",
            quartier = "Centre-Ville",
            sellerId = "seller_kasika",
            sellerName = "VGH Trans Connect",
            sellerVerified = true,
            rating = 4.7,
            badgeText = "Daily Line",
            specs = listOf(
                "Departure" to "Rond-Point VGH",
                "Schedule" to "06:00 & 13:00",
                "Luggage" to "20 kg Included",
                "Booking" to "Instant Seat Hold"
            )
        ),
        Offering(
            id = "off_service_repair",
            title = "Smartphone & Laptop Micro-Repair",
            subtitle = "Screen replacement, battery & solar inverter service",
            description = "Certified electronics technician near Université Catholique du Graben. Fast diagnostics for iPhone, Samsung, Tecno, laptops, and home inverter boards.",
            category = ServiceCategory.SERVICES,
            priceUsd = 10.0,
            priceCdf = 28000,
            priceUnit = "from",
            quartier = "Bulengera",
            sellerId = "seller_kambale",
            sellerName = "Kambale Solar Tech",
            sellerVerified = true,
            rating = 4.8,
            badgeText = "Same-day",
            specs = listOf(
                "Diagnostic" to "Free on-site",
                "Turnaround" to "1–3 Hours",
                "Warranty" to "30 Days Parts",
                "Location" to "Avenue du Commerce"
            )
        ),
        Offering(
            id = "off_job_dev",
            title = "Mobile Money & POS Field Agent",
            subtitle = "Full-time • Centre-Ville & Vutsundo • Fixed + bonus",
            description = "Local fintech distributor seeks energetic bilingual (Swahili & French) field agents to onboard merchants in Vutsundo market and support mobile payment terminals.",
            category = ServiceCategory.JOBS,
            priceUsd = 220.0,
            priceCdf = 616000,
            priceUnit = "/ mo",
            quartier = "Vutsundo",
            sellerId = "seller_kivu_pay",
            sellerName = "KivuPay Merchants",
            sellerVerified = true,
            rating = 4.6,
            badgeText = "Hiring Now",
            specs = listOf(
                "Contract" to "Full-time CDI",
                "Languages" to "Swahili, French",
                "Transport" to "Moto allowance",
                "Start" to "Immediate"
            )
        ),
        Offering(
            id = "off_housing_studio",
            title = "Modern 2-Bedroom Apartment • Solar Ready",
            subtitle = "Gated compound • Running water & high-speed Wi-Fi",
            description = "Bright, newly painted 2-bedroom apartment in quiet Mususa residential lane, 5 minutes from Centre-Ville. Pre-wired for solar backup, tiled floors, private veranda, and night guard.",
            category = ServiceCategory.HOUSING,
            priceUsd = 180.0,
            priceCdf = 504000,
            priceUnit = "/ mo",
            quartier = "Mususa",
            sellerId = "seller_mususa_immo",
            sellerName = "Mususa Habitat Agency",
            sellerVerified = true,
            rating = 4.9,
            badgeText = "Verified",
            specs = listOf(
                "Rooms" to "2 Bed • 1 Bath • Salon",
                "Utilities" to "Water + Solar Wiring",
                "Security" to "Walled + Gate Guard",
                "Deposit" to "2 Months"
            )
        ),
        Offering(
            id = "off_market_smartphone",
            title = "Tecno Camon 30 • 256GB (Dual SIM)",
            subtitle = "Sealed box • 50MP OIS Camera • 70W Fast Charge",
            description = "Brand new factory-unlocked Tecno Camon 30 with full accessories, screen protector, and official warranty card. Cash on delivery available in Butembo.",
            category = ServiceCategory.MARKETPLACE,
            priceUsd = 215.0,
            priceCdf = 602000,
            quartier = "Centre-Ville",
            sellerId = "seller_kambale",
            sellerName = "Kambale Solar Tech",
            sellerVerified = true,
            rating = 4.8,
            badgeText = "In Stock",
            specs = listOf(
                "Storage" to "256GB / 8GB RAM",
                "SIM" to "Dual 4G Unlocked",
                "Battery" to "5000 mAh • 70W",
                "Delivery" to "Free in Butembo"
            )
        ),
        Offering(
            id = "off_agro_avocado",
            title = "Organic Hass Avocados & Plantains Crate",
            subtitle = "20 kg wholesale crate • Farm fresh from Kyondo road",
            description = "Harvested at peak ripeness for households, restaurants, and market resellers. Cleanly sorted 20 kg crate delivered straight to your kitchen or stall.",
            category = ServiceCategory.AGRICULTURE,
            priceUsd = 18.0,
            priceCdf = 50400,
            priceUnit = "/ crate",
            quartier = "Vutsundo",
            sellerId = "seller_kavira",
            sellerName = "Kavira Mbambu Roastery",
            sellerVerified = true,
            rating = 4.7,
            badgeText = "Wholesale",
            specs = listOf(
                "Weight" to "20 kg Crate",
                "Origin" to "Kyondo / Lubero",
                "Harvest" to "Every Morning",
                "Min Order" to "1 Crate"
            )
        ),
        Offering(
            id = "off_job_nurse",
            title = "Community Health Clinic Coordinator",
            subtitle = "Katwa Medical Center • Full-time • Competitive pay",
            description = "Established clinic in Katwa looking for an experienced nurse or health coordinator for patient intake, pharmacy inventory, and outreach scheduling.",
            category = ServiceCategory.JOBS,
            priceUsd = 310.0,
            priceCdf = 868000,
            priceUnit = "/ mo",
            quartier = "Katwa",
            sellerId = "seller_muhindo",
            sellerName = "Dr. Muhindo Clinic",
            sellerVerified = true,
            rating = 4.9,
            badgeText = "Urgent",
            specs = listOf(
                "Schedule" to "Mon – Sat",
                "Experience" to "2+ Years Clinical",
                "Location" to "Katwa Hill",
                "Benefits" to "Health + Transport"
            )
        )
    )

    val initialChats = listOf(
        ChatThread(
            id = "chat_kavira",
            title = "Kavira Mbambu • Kivu Coffee",
            subtitle = "online • Katwa Roastery",
            isGroup = false,
            isOnline = true,
            avatarInitials = "KM",
            avatarColorTone = 0,
            lastMessage = "Your 2 kg Arabica batch is roasted and ready for moto pickup!",
            timestamp = "10:42",
            unreadCount = 2,
            linkedOfferingId = "off_coffee",
            messages = listOf(
                ChatMessage("m1", "Kavira Mbambu", "Mbote Kasereka! Thanks for checking our fresh Tuesday roast.", "10:30", isFromMe = false),
                ChatMessage("m2", "You", "Mbote Kavira! Can I get 2 kg whole bean delivered to Kimemi?", "10:35", isFromMe = true, isRead = true),
                ChatMessage("m3", "Kavira Mbambu", "Yes, Paluku Moto is heading toward Kimemi in 15 minutes.", "10:40", isFromMe = false),
                ChatMessage("m4", "Kavira Mbambu", "Your 2 kg Arabica batch is roasted and ready for moto pickup!", "10:42", isFromMe = false)
            )
        ),
        ChatThread(
            id = "chat_vutsundo_hub",
            title = "Marché Central Vutsundo Commerce & Traders",
            subtitle = "148 members • 23 online",
            isGroup = true,
            memberCount = 148,
            isOnline = true,
            avatarInitials = "MV",
            avatarColorTone = 1,
            lastMessage = "Mama Furaha: Fresh palm oil & beans arrived at Gate B.",
            timestamp = "09:58",
            unreadCount = 5,
            messages = listOf(
                ChatMessage("g1", "Bienfait (Admin)", "Good morning traders! Today's USD/CDF street rate is ~2,800 FC.", "08:15", isFromMe = false),
                ChatMessage("g2", "Kathembo Agro", "20 crates of Hass avocados just offloaded near the south entrance.", "09:12", isFromMe = false),
                ChatMessage("g3", "You", "Thanks for the update! Holding 2 crates for this afternoon.", "09:30", isFromMe = true, isRead = true),
                ChatMessage("g4", "Mama Furaha", "Fresh palm oil & beans arrived at Gate B.", "09:58", isFromMe = false)
            )
        ),
        ChatThread(
            id = "chat_paluku",
            title = "Paluku Express Moto",
            subtitle = "online • Kimemi Courier",
            isGroup = false,
            isOnline = true,
            avatarInitials = "PE",
            avatarColorTone = 2,
            lastMessage = "I'm passing Rond-Point VGH now, arriving in 8 mins.",
            timestamp = "09:14",
            unreadCount = 1,
            linkedOfferingId = "off_delivery_moto",
            messages = listOf(
                ChatMessage("p1", "You", "Need a quick pickup from Centre-Ville to Kimemi.", "09:02", isFromMe = true, isRead = true),
                ChatMessage("p2", "Paluku Express", "Confirmed! Parcel #BC-408 picked up safely.", "09:09", isFromMe = false),
                ChatMessage("p3", "Paluku Express", "I'm passing Rond-Point VGH now, arriving in 8 mins.", "09:14", isFromMe = false)
            )
        ),
        ChatThread(
            id = "chat_tech_butembo",
            title = "Butembo Tech & Freelance Network",
            subtitle = "84 members • Bulengera & UCG",
            isGroup = true,
            memberCount = 84,
            isOnline = false,
            avatarInitials = "BT",
            avatarColorTone = 3,
            lastMessage = "Jean-Luc: Anyone available for a solar inverter install in Mususa?",
            timestamp = "Yesterday",
            unreadCount = 0,
            messages = listOf(
                ChatMessage("t1", "Aline Dev", "Shared the new Kotlin job opening at KivuPay!", "Yesterday", isFromMe = false),
                ChatMessage("t2", "You", "Great opportunity for graduates around UCG.", "Yesterday", isFromMe = true, isRead = true),
                ChatMessage("t3", "Jean-Luc", "Anyone available for a solar inverter install in Mususa?", "Yesterday", isFromMe = false)
            )
        ),
        ChatThread(
            id = "chat_kambale",
            title = "Kambale Solar Tech",
            subtitle = "last seen recently • Centre-Ville",
            isGroup = false,
            isOnline = false,
            avatarInitials = "KS",
            avatarColorTone = 0,
            lastMessage = "The 150W LiFePO4 solar kit is back in stock at Galerie Katwa.",
            timestamp = "Yesterday",
            unreadCount = 0,
            linkedOfferingId = "off_solar",
            messages = listOf(
                ChatMessage("k1", "You", "Hello Kambale, do you have the 150W kit with lantern?", "Yesterday", isFromMe = true, isRead = true),
                ChatMessage("k2", "Kambale Solar Tech", "The 150W LiFePO4 solar kit is back in stock at Galerie Katwa.", "Yesterday", isFromMe = false)
            )
        ),
        ChatThread(
            id = "chat_transport_line",
            title = "Butembo – Beni – Goma Travelers",
            subtitle = "215 members • Road updates",
            isGroup = true,
            memberCount = 215,
            isOnline = true,
            avatarInitials = "TG",
            avatarColorTone = 1,
            lastMessage = "VGH Dispatch: Afternoon shuttle still has 3 seats left.",
            timestamp = "Mon",
            unreadCount = 0,
            linkedOfferingId = "off_transport_beni",
            messages = listOf(
                ChatMessage("r1", "VGH Dispatch", "Morning shuttle departed Rond-Point VGH on time at 06:00.", "Mon", isFromMe = false),
                ChatMessage("r2", "VGH Dispatch", "Afternoon shuttle still has 3 seats left.", "Mon", isFromMe = false)
            )
        )
    )

    val initialOrders = listOf(
        LocalOrder(
            id = "BC-408",
            title = "Express Moto Courier — Parcel Pickup",
            sellerName = "Paluku Express Moto",
            quartier = "Kimemi",
            totalUsd = 2.5,
            totalCdf = 7000,
            status = OrderStatus.IN_TRANSIT,
            dateLabel = "Today • 09:14",
            offeringId = "off_delivery_moto"
        ),
        LocalOrder(
            id = "BC-392",
            title = "North Kivu Roasted Arabica (1 kg)",
            sellerName = "Kavira Mbambu Roastery",
            quartier = "Katwa",
            totalUsd = 14.0,
            totalCdf = 39200,
            status = OrderStatus.COMPLETED,
            dateLabel = "Nov 29",
            offeringId = "off_coffee"
        )
    )

    val initialActivities = listOf(
        RecentActivityItem(
            id = "act_1",
            title = "Moto Delivery #BC-408 in transit",
            subtitle = "Paluku Express is 8 min from Kimemi",
            timeAgo = "12m ago",
            type = ActivityType.DELIVERY,
            targetChatId = "chat_paluku"
        ),
        RecentActivityItem(
            id = "act_2",
            title = "2 new messages from Kavira Mbambu",
            subtitle = "Your 2 kg Arabica batch is ready",
            timeAgo = "24m ago",
            type = ActivityType.MESSAGE,
            targetChatId = "chat_kavira"
        ),
        RecentActivityItem(
            id = "act_3",
            title = "Price drop on Portable Solar Kit 150W",
            subtitle = "Now $85 at Kambale Solar Tech • Centre-Ville",
            timeAgo = "2h ago",
            type = ActivityType.FAVORITE,
            targetOfferingId = "off_solar"
        )
    )
}
