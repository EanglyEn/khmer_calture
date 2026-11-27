package com.eangly.khmer_calture.data.repository

import com.eangly.khmer_calture.data.model.CategoryDetails
import com.eangly.khmer_calture.data.model.CulturalItem
import com.eangly.khmer_calture.data.model.CulturalLocation
import com.eangly.khmer_calture.data.model.CultureCategory

object KhmerCultureSampleData {

    val items: List<CulturalItem> = listOf(
        // ARCHITECTURE
        CulturalItem(
            id = "angkor_wat",
            title = "Angkor Wat",
            khmerTitle = "ប្រាសាទអង្គរវត្ត",
            category = CultureCategory.ARCHITECTURE,
            shortDescription = "The world's largest religious monument and crown jewel of Khmer architecture.",
            description = "Angkor Wat is a monumental Hindu-turned-Buddhist temple complex built in the early 12th century by King Suryavarman II. Serving initially as a state temple and ultimate mausoleum, its five iconic towers represent the sacred peaks of Mount Meru. Surrounded by a massive 1.5 km by 1.3 km moat, the outer galleries feature thousands of square meters of intricate bas-relief carvings depicting epic Hindu legends like the Churning of the Ocean of Milk.",
            historicalEra = "Khmer Empire (12th Century, c. 1113–1150 AD)",
            location = CulturalLocation(
                name = "Angkor Archaeological Park",
                province = "Siem Reap",
                latitude = 13.4125,
                longitude = 103.8670,
                addressDetail = "Angkor Archaeological Park, Krong Siem Reap, Cambodia"
            ),
            imageUrl = "https://images.unsplash.com/photo-1600585154340-be6161a56a0c",
            audioUrl = "audio/angkor_wat_guide.mp3",
            videoUrl = "https://www.youtube.com/watch?v=angkor_wat",
            funFacts = listOf(
                "Angkor Wat faces west, unlike most Khmer temples, symbolizing its association with Vishnu and funerary rituals.",
                "It appears on Cambodia's national flag, making Cambodia one of only two nations with a building on its flag.",
                "The sandstone blocks were brought from Mount Kulen, over 40 km away, via a system of canals."
            ),
            significance = "Symbol of national pride, spiritual heart of Cambodia, and UNESCO World Heritage site since 1992.",
            tags = listOf("UNESCO", "Temple", "Angkorian", "Siem Reap", "Suryavarman II", "Wonder of the World"),
            isFeatured = true,
            rating = 5.0,
            details = CategoryDetails.Architecture(
                builtBy = "King Suryavarman II",
                architecturalStyle = "Angkor Wat Style",
                unescoStatus = "UNESCO World Heritage Site (1992)",
                architecturalFeatures = listOf(
                    "Five lotus-bud central towers",
                    "Bas-reliefs of Churning of the Ocean of Milk",
                    "Apsara carvings numbering over 3,000",
                    "Massive moat 190 meters wide"
                ),
                constructionPeriod = "1113 – 1150 AD"
            )
        ),
        CulturalItem(
            id = "bayon_temple",
            title = "Bayon Temple",
            khmerTitle = "ប្រាសាទបាយ័ន",
            category = CultureCategory.ARCHITECTURE,
            shortDescription = "Iconic 12th-century state temple adorned with over 200 serene smiling stone faces.",
            description = "Bayon Temple stands at the exact center of King Jayavarman VII's royal capital, Angkor Thom. Renowned for its gothic architectural complexity and serene stone towers featuring 216 giant faces of Lokeshvara/Jayavarman VII, Bayon presents a deeply spiritual Mahayana Buddhist vision. Its outer bas-reliefs vividly depict everyday 12th-century Khmer life, market scenes, naval battles against the Cham, and royal processions.",
            historicalEra = "Late 12th to Early 13th Century (Jayavarman VII)",
            location = CulturalLocation(
                name = "Angkor Thom",
                province = "Siem Reap",
                latitude = 13.4413,
                longitude = 103.8587,
                addressDetail = "Center of Angkor Thom, Siem Reap"
            ),
            imageUrl = "https://images.unsplash.com/photo-1540555700478-4be289fbecef",
            audioUrl = "audio/bayon_audio_guide.mp3",
            funFacts = listOf(
                "The smiling faces face all four cardinal directions, representing omnipresent royal vigilance and compassion.",
                "It features over 11,000 carved figures across 1.2 kilometers of outer wall reliefs."
            ),
            significance = "Masterpiece of Mahayana Buddhist Khmer architecture and Jayavarman VII's legacy.",
            tags = listOf("Angkor Thom", "Smiling Faces", "Jayavarman VII", "Siem Reap", "Buddhist Temple"),
            isFeatured = true,
            rating = 4.9,
            details = CategoryDetails.Architecture(
                builtBy = "King Jayavarman VII",
                architecturalStyle = "Bayon Style",
                unescoStatus = "UNESCO World Heritage Site (1992)",
                architecturalFeatures = listOf(
                    "54 towers with 216 enigmatic smiling faces",
                    "Intricate bas-reliefs of historical Khmer everyday life",
                    "Concentric enclosure towers and maze-like galleries"
                ),
                constructionPeriod = "c. 1190 – 1210 AD"
            )
        ),
        CulturalItem(
            id = "banteay_srei",
            title = "Banteay Srei",
            khmerTitle = "ប្រាសាទបន្ទាយស្រី",
            category = CultureCategory.ARCHITECTURE,
            shortDescription = "The 'Jewel of Khmer Art', renowned for miniature scale and exquisite pink sandstone carvings.",
            description = "Banteay Srei ('Citadel of Women' or 'Citadel of Beauty') is a 10th-century Hindu temple dedicated to Shiva. Unlike the grand imperial temples, Banteay Srei was built by a royal courtier named Yajnavaraha. Built almost entirely of fine-grained pink sandstone, its carvings possess a delicate three-dimensional depth and crisp detail unmatched anywhere in Southeast Asia.",
            historicalEra = "10th Century (967 AD, King Rajendravarman)",
            location = CulturalLocation(
                name = "Banteay Srei District",
                province = "Siem Reap",
                latitude = 13.5989,
                longitude = 103.9631,
                addressDetail = "25 km northeast of main Angkor group, Siem Reap"
            ),
            imageUrl = "https://images.unsplash.com/photo-1569154941061-e231b4725ef1",
            audioUrl = "audio/banteay_srei.mp3",
            funFacts = listOf(
                "Carvings are so detailed that folklore claimed they could only have been sculpted by women with delicate hands.",
                "It was rediscovered in 1914 and famously restored using anastylosis."
            ),
            significance = "Peak of classic Khmer stone carving craftsmanship.",
            tags = listOf("Pink Sandstone", "Shiva", "Banteay Srei", "Detailed Reliefs"),
            isFeatured = false,
            rating = 4.8,
            details = CategoryDetails.Architecture(
                builtBy = "Yajnavaraha (Royal Brahmin Scholar)",
                architecturalStyle = "Banteay Srei Style",
                unescoStatus = "UNESCO World Heritage Site (1992)",
                architecturalFeatures = listOf(
                    "Intricate red/pink sandstone carvings",
                    "Miniature proportioned pediments and lintels",
                    "Deeply carved Devata and guardian statues"
                ),
                constructionPeriod = "967 AD"
            )
        ),
        CulturalItem(
            id = "preah_vihear",
            title = "Preah Vihear Temple",
            khmerTitle = "ប្រាសាទព្រះវិហារ",
            category = CultureCategory.ARCHITECTURE,
            shortDescription = "Spectacular cliffside mountain sanctuary dedicated to Lord Shiva atop Dângrêk Mountains.",
            description = "Sacred Hindu temple perched on a 525-meter cliff in the Dângrêk Mountains overlooking the plains of Cambodia. Built over a period of 300 years by successive Khmer kings, its unique 800-meter axial layout leads visitors up grand staircases and sanctuaries toward the summit edge.",
            historicalEra = "9th to 12th Century (Yasovarman I to Suryavarman II)",
            location = CulturalLocation(
                name = "Dângrêk Mountains",
                province = "Preah Vihear",
                latitude = 14.3917,
                longitude = 104.6800,
                addressDetail = "Choam Khsant District, Preah Vihear Province"
            ),
            imageUrl = "https://images.unsplash.com/photo-1528181304800-259b08848526",
            audioUrl = "audio/preah_vihear.mp3",
            funFacts = listOf(
                "The layout follows a north-south axis rather than the customary east-facing rectangular plan.",
                "Perched on a dramatic 525m cliff top with sweeping panoramic views."
            ),
            significance = "UNESCO World Heritage Site designated in 2008 for its exceptional landscape integration and architectural masterpiece.",
            tags = listOf("UNESCO", "Mountain Temple", "Preah Vihear", "Shiva", "Cliffside"),
            isFeatured = true,
            rating = 4.9,
            details = CategoryDetails.Architecture(
                builtBy = "Kings Yasovarman I, Suryavarman I, and Suryavarman II",
                architecturalStyle = "Kheng & Koh Ker to Angkor Wat transition",
                unescoStatus = "UNESCO World Heritage Site (2008)",
                architecturalFeatures = listOf(
                    "800-meter long ceremonial processional causeway",
                    "Five gopura entrance pavilions ascending the cliff",
                    "Carved lintels depicting Shiva's cosmic dance"
                ),
                constructionPeriod = "893 – 1150 AD"
            )
        ),
        CulturalItem(
            id = "sambor_prei_kuk",
            title = "Sambor Prei Kuk",
            khmerTitle = "ប្រាសាទសម្បូរព្រៃគុក",
            category = CultureCategory.ARCHITECTURE,
            shortDescription = "7th-century pre-Angkorian capital of Ishanapura featuring unique octagonal brick temples.",
            description = "Sambor Prei Kuk ('The Temple in the Rich Forest') was the capital of the Chenla Kingdom during the 6th to 7th centuries AD under King Isanavarman I. Nestled in lush forest, it contains over 100 brick temples, including distinctive octagonal structures and carved sandstone lintels that laid the foundation for Angkorian architecture.",
            historicalEra = "Pre-Angkorian / Chenla Period (7th Century AD)",
            location = CulturalLocation(
                name = "Ishanapura Ruins",
                province = "Kampong Thom",
                latitude = 12.8680,
                longitude = 105.0425,
                addressDetail = "Prasat Sambour District, Kampong Thom Province"
            ),
            imageUrl = "https://images.unsplash.com/photo-1583265414266-9e631d5b1695",
            audioUrl = "audio/sambor_prei_kuk.mp3",
            funFacts = listOf(
                "Features rare octagonal brick shrines not seen anywhere else in Southeast Asia.",
                "Ancient banyan tree roots intertwine with the 1,400-year-old brickwork."
            ),
            significance = "UNESCO World Heritage site (2017) marking the dawn of Khmer temple architecture.",
            tags = listOf("UNESCO", "Pre-Angkorian", "Chenla", "Kampong Thom", "Brick Temple"),
            isFeatured = false,
            rating = 4.7,
            details = CategoryDetails.Architecture(
                builtBy = "King Isanavarman I",
                architecturalStyle = "Sambor Prei Kuk Pre-Angkorian Style",
                unescoStatus = "UNESCO World Heritage Site (2017)",
                architecturalFeatures = listOf(
                    "Octagonal brick temple towers",
                    "Flying palaces ('Palais Volants') reliefs",
                    "Original Sanskrit inscription stelae"
                ),
                constructionPeriod = "615 – 650 AD"
            )
        ),

        // DANCE
        CulturalItem(
            id = "apsara_dance",
            title = "Robam Tep Apsara",
            khmerTitle = "របាំទេពអប្សរា",
            category = CultureCategory.DANCE,
            shortDescription = "The sacred classical royal ballet portraying heavenly nymphs with refined fluid hand gestures.",
            description = "Robam Tep Apsara is the epitome of Khmer classical dance drama. Developed under the patronage of Queen Sisowath Kossamak in the mid-20th century, inspired by the ancient Apsara bas-reliefs of Angkor Wat. Dancers undergo rigorous training from childhood to master over 4,500 subtle hand gestures (Kbach) representing flowers, fruit, nature, and emotional states. Accompanied by the Pinpeat orchestra, the lead dancer wears a high golden crown (Mokot) and hand-stitched golden silk garments.",
            historicalEra = "Angkorian origins, formalized in 20th Century by Queen Kossamak",
            location = CulturalLocation(
                name = "Royal Palace & Chaktomuk Theatre",
                province = "Phnom Penh",
                latitude = 11.5625,
                longitude = 104.9315
            ),
            imageUrl = "https://images.unsplash.com/photo-1578632767115-351597cf2477",
            audioUrl = "audio/apsara_pinpeat_music.mp3",
            videoUrl = "https://www.youtube.com/watch?v=apsara_dance",
            funFacts = listOf(
                "Princess Norodom Buppha Devi was the most celebrated Apsara prima ballerina of Cambodia.",
                "Dancers' fingers are so supple they can bend backward almost touching the wrist.",
                "In 2003, Royal Ballet of Cambodia was inscribed on the UNESCO Intangible Cultural Heritage list."
            ),
            significance = "Embodiment of Cambodian graceful heritage, spiritual bridge to divinities.",
            tags = listOf("UNESCO", "Royal Ballet", "Apsara", "Classical Dance", "Pinpeat"),
            isFeatured = true,
            rating = 5.0,
            details = CategoryDetails.Dance(
                danceType = "Classical Royal Ballet",
                costumeDetails = "Golden Mokot crown, tight silk sampot, golden sbaai shawl, chest ornaments & flower tassels",
                handGesturesCount = 4500,
                keyPerformances = listOf("Apsara Mera Dance", "Tep Monorom", "Robam Moni Mekhala"),
                unescoStatus = "UNESCO Intangible Cultural Heritage (2003)"
            )
        ),
        CulturalItem(
            id = "lakhon_khol",
            title = "Lakhon Khol Wat Svay Andet",
            khmerTitle = "ល្ខោនខោលវត្តស្វាយអណ្ដែត",
            category = CultureCategory.DANCE,
            shortDescription = "Ancient masked dance-drama performed exclusively by male dancers enacting the Reamker epic.",
            description = "Lakhon Khol is an ancient Cambodian male masked dance theater originating from the Angkorian era. Dancers wear elaborate hand-carved papier-mâché masks representing gods, demons (Yak), monkeys (Hanuman), and kings. At Wat Svay Andet in Kandal Province, Lakhon Khol is performed annually after the rice harvest to invoke rain and blessings from guardian spirits (Neak Ta).",
            historicalEra = "Angkorian Era (10th Century AD)",
            location = CulturalLocation(
                name = "Wat Svay Andet",
                province = "Kandal",
                latitude = 11.5133,
                longitude = 105.0211,
                addressDetail = "Kien Svay District, Kandal Province"
            ),
            imageUrl = "https://images.unsplash.com/photo-1514525253161-7a46d19cd819",
            audioUrl = "audio/lakhon_khol_narration.mp3",
            funFacts = listOf(
                "Masks are sacred objects requiring ritual blessing before dancers put them on.",
                "Performances traditionally last three consecutive nights under moonlight."
            ),
            significance = "UNESCO Urgent Safeguarding List (2018) preserving male ritual theater.",
            tags = listOf("UNESCO", "Masked Dance", "Reamker", "Wat Svay Andet", "Kandal"),
            isFeatured = true,
            rating = 4.8,
            details = CategoryDetails.Dance(
                danceType = "Ritual Masked Dance-Drama",
                costumeDetails = "Elaborate character masks (Monkey, Demon, Deity), embroidered silk jackets, sampot chang kben",
                handGesturesCount = 1200,
                keyPerformances = listOf("Battle of Lanka", "Hanuman vs Ravana", "Rama in Exile"),
                unescoStatus = "UNESCO Intangible Cultural Heritage in Need of Urgent Safeguarding (2018)"
            )
        ),
        CulturalItem(
            id = "robam_trot",
            title = "Robam Trot",
            khmerTitle = "របាំត្រុដិ",
            category = CultureCategory.DANCE,
            shortDescription = "Lively folk ritual dance performed during Khmer New Year to ward off bad luck and welcome rain.",
            description = "Robam Trot ('Trot' meaning ending of the old year) is a popular traditional folk dance originally from the Pear ethnic group in Siem Reap/Battambang. Dancers play hunters, a golden stag (Samros), peacocks, giant demons, and village folk. Dancers hold wooden rattles (Kanjchong) and dance to energetic drumming, dramatizing the hunting of a deer to symbolize expelling misfortune.",
            historicalEra = "Pre-Angkorian Indigenous origins",
            location = CulturalLocation(
                name = "Siem Reap & Battambang Villages",
                province = "Siem Reap",
                latitude = 13.3671,
                longitude = 103.8448
            ),
            imageUrl = "https://images.unsplash.com/photo-1533105079780-92b9be482077",
            audioUrl = "audio/robam_trot_music.mp3",
            funFacts = listOf(
                "When the deer is symbolically captured, it brings rain and prosperity for the upcoming farming season.",
                "Dancers perform house-to-house during Khmer New Year to bless families."
            ),
            significance = "Essential festive folk ritual binding communities during solar New Year.",
            tags = listOf("Folk Dance", "Khmer New Year", "Trot", "Siem Reap", "Harvest Ritual"),
            isFeatured = false,
            rating = 4.7,
            details = CategoryDetails.Dance(
                danceType = "Folk Ritual Dance",
                costumeDetails = "Stag horn headpiece, peacock tail feathers, villager silk scarves, wooden rattles",
                handGesturesCount = null,
                keyPerformances = listOf("The Hunt of the Golden Deer", "New Year Blessing Ritual"),
                unescoStatus = null
            )
        ),
        CulturalItem(
            id = "pailin_peacock_dance",
            title = "Robam Kngaek Pailin",
            khmerTitle = "របាំកងោកប៉ៃលិន",
            category = CultureCategory.DANCE,
            shortDescription = "Graceful folk dance of the Kula ethnic group depicting peacocks courting in Pailin.",
            description = "Robam Kngaek Pailin (Pailin Peacock Dance) originated among the Kula ethnic minority living in Pailin province, known for gem mining. Dancers wear elaborate peacock wings and tails made of vibrant fabrics and bamboo. The dance mimics the elegant movements, head tilts, and tail fanning of peacocks during courtship, symbolizing harmony with nature.",
            historicalEra = "19th Century (Kula ethnic tradition)",
            location = CulturalLocation(
                name = "Pailin Province",
                province = "Pailin",
                latitude = 12.8489,
                longitude = 102.6093
            ),
            imageUrl = "https://images.unsplash.com/photo-1518709268805-4e9042af9f23",
            audioUrl = "audio/pailin_peacock.mp3",
            funFacts = listOf(
                "Peacocks are revered by the Kula people as symbols of loyalty, happiness, and good fortune.",
                "The wooden tail frame expands and contracts dramatically during the dance climax."
            ),
            significance = "Cultural jewel of western Cambodia's gem-mining heritage.",
            tags = listOf("Folk Dance", "Pailin", "Peacock", "Kula People", "Nature"),
            isFeatured = false,
            rating = 4.6,
            details = CategoryDetails.Dance(
                danceType = "Ethnic Folk Dance",
                costumeDetails = "Articulated bamboo and peacock feather tail wings, colorful silk vests, peacock crest headdresses",
                handGesturesCount = null,
                keyPerformances = listOf("Peacock Courtship Dance", "Pailin Gem Blessing"),
                unescoStatus = null
            )
        ),

        // FINE ARTS & CRAFTS
        CulturalItem(
            id = "sbek_thom",
            title = "Sbek Thom Shadow Theater",
            khmerTitle = "ស្បែកធំ",
            category = CultureCategory.FINE_ARTS,
            shortDescription = "Sacred shadow puppet theater featuring large translucent cowhide puppets.",
            description = "Sbek Thom is a sacred Khmer shadow theater featuring two-meter-tall non-articulated puppets carved from cured cowhide. Performances take place at night outdoors in front of a white screen illuminated by coconut shell fire or lanterns. Master puppeteers hold the heavy puppets above their heads, dancing rhythmically while two narrators recite passages from the Reamker accompanied by a Pinpeat orchestra.",
            historicalEra = "Pre-Angkorian Era (7th Century AD)",
            location = CulturalLocation(
                name = "Wat Bo & Kampot Theater",
                province = "Siem Reap",
                latitude = 13.3592,
                longitude = 103.8583
            ),
            imageUrl = "https://images.unsplash.com/photo-1561214115-f2f134cc4912",
            audioUrl = "audio/sbek_thom_narration.mp3",
            funFacts = listOf(
                "Puppets are carved from leather during sacred rituals using natural dyes from bark.",
                "Puppet masters must undergo initiation ceremonies (Sampeah Kru) before handling divine character puppets."
            ),
            significance = "UNESCO Intangible Cultural Heritage of Humanity (2005).",
            tags = listOf("UNESCO", "Shadow Puppets", "Sbek Thom", "Cowhide", "Pinpeat"),
            isFeatured = true,
            rating = 4.9,
            details = CategoryDetails.FineArts(
                artMedium = "Cured cowhide leather, bamboo supports, natural bark dyes",
                craftingProcess = listOf(
                    "Curing cowhide with salt and sun drying",
                    "Tracing intricate character designs from ancient master templates",
                    "Chiseling pattern holes with special hand punches",
                    "Dyeing with natural tree bark extracts (Krolok)"
                ),
                historicalOrigin = "Angkorian court and temple ritual ceremonies",
                unescoStatus = "UNESCO Intangible Cultural Heritage of Humanity (2005)"
            )
        ),
        CulturalItem(
            id = "khmer_silk_weaving",
            title = "Khmer Golden Silk Weaving (Hol & Pidau)",
            khmerTitle = "ហូល និង ពិដាន",
            category = CultureCategory.FINE_ARTS,
            shortDescription = "Ancient ikat silk weaving using golden silkworms and natural plant dyes.",
            description = "Khmer silk weaving is famed for its golden yellow silk produced by native Cambodian silkworms (Bombyx mori). Weavers in Takeo, Kampong Cham, and Siem Reap practice the complex resist-dyeing technique called ikat (Hol). Thousands of silk threads are tied and dyed in up to 5 colors using natural sources like lac insects (red), indigo (blue), and prohut tree bark (yellow) before being hand-loomed into intricate tapestry banners (Pidau) and skirts.",
            historicalEra = "Angkorian Era (described by Zhou Daguan in 1296 AD)",
            location = CulturalLocation(
                name = "Phnom Srok & Koh Dach Silk Island",
                province = "Phnom Penh",
                latitude = 11.6667,
                longitude = 104.9500
            ),
            imageUrl = "https://images.unsplash.com/photo-1606744837616-56c9a5c6a6eb",
            audioUrl = "audio/silk_weaving_loom.mp3",
            funFacts = listOf(
                "Golden silk threads are naturally yellow without artificial bleaches.",
                "A single Hol Pidau tapestry wall hanging can take over 6 months of continuous master weaving."
            ),
            significance = "World-renowned textile art tradition celebrating Khmer geometric and mythical symbolism.",
            tags = listOf("Golden Silk", "Ikat", "Hol", "Pidau", "Takeo", "Koh Dach"),
            isFeatured = true,
            rating = 4.8,
            details = CategoryDetails.FineArts(
                artMedium = "Raw golden silk thread, natural vegetable & insect dyes",
                craftingProcess = listOf(
                    "Rearing yellow silkworms on mulberry leaves",
                    "Reeling raw silk filaments into fine yarn",
                    "Tying resist knots on warp/weft threads for Ikat pattern",
                    "Dyeing in natural dye vats (lac, indigo, prohut bark)",
                    "Hand weaving on traditional wooden foot-pedal looms"
                ),
                historicalOrigin = "1st Century Funan and Angkorian royal courts",
                unescoStatus = null
            )
        ),
        CulturalItem(
            id = "khmer_silverware",
            title = "Khmer Silverware Crafting",
            khmerTitle = "ចម្លាក់ប្រាក់ខ្មែរ",
            category = CultureCategory.FINE_ARTS,
            shortDescription = "Intricate repoussé silver crafting of betel boxes, bowls, and royal ceremonial objects.",
            description = "Khmer silver and gold smithing reached peak prestige during the Royal Court periods. Master smiths in Kompong Luong and Phnom Penh utilize repoussé and chasing techniques to hammer sheets of pure silver into intricate 3D shapes depicting lotus blossoms, dragons, and animals of the zodiac. Traditional silver betel boxes (Hup) shaped like pumpkin fruits or elephants remain prized heirlooms.",
            historicalEra = "11th Century Angkorian era to Royal Phnom Penh era",
            location = CulturalLocation(
                name = "Kompong Luong Silversmith Village",
                province = "Kandal",
                latitude = 11.8211,
                longitude = 104.7533
            ),
            imageUrl = "https://images.unsplash.com/photo-1535632066927-ab7c9ab60908",
            audioUrl = "audio/silversmith_hammer.mp3",
            funFacts = listOf(
                "Royal silversmiths crafted animal-shaped betel nut containers for Cambodian kings.",
                "The silver is kept malleable during hammering by filling containers with warm pitch resin."
            ),
            significance = "Symbol of royal prestige and craftsmanship excellence.",
            tags = listOf("Silverware", "Repoussé", "Betel Box", "Kandal", "Royal Craft"),
            isFeatured = false,
            rating = 4.7,
            details = CategoryDetails.FineArts(
                artMedium = "Fine sterling silver (92.5%+ pure), pitch resin, steel chisels",
                craftingProcess = listOf(
                    "Melting and rolling silver ingots into flat sheets",
                    "Filling the hollow shape with tree resin pitch base",
                    "Hammering outlines from behind (repoussé)",
                    "Chasing fine surface detail from the front with precision punches",
                    "Polishing with tamarind solution"
                ),
                historicalOrigin = "Angkorian court metalsmith guilds",
                unescoStatus = null
            )
        ),
        CulturalItem(
            id = "terracotta_pottery",
            title = "Kampong Chhnang Earthenware",
            khmerTitle = "កុលាលភាជន៍កំពង់ឆ្នាំង",
            category = CultureCategory.FINE_ARTS,
            shortDescription = "Traditional handmade clay pots crafted using ancient paddle-and-anvil techniques.",
            description = "Kampong Chhnang literally means 'Port of Pottery'. Artisans in villages surrounding Phnom Krang Dey have shaped clay pots for centuries without pottery wheels. Women artisans use a wooden paddle (Khnang) and a smooth river stone anvil (Thmor) to shape clay water jars, stoves (Chhnang Krang), and cooking vessels, fired in open straw burnings.",
            historicalEra = "Neolithic & Pre-Angkorian origins",
            location = CulturalLocation(
                name = "Phnom Krang Dey Pottery Village",
                province = "Kampong Chhnang",
                latitude = 12.2500,
                longitude = 104.6667
            ),
            imageUrl = "https://images.unsplash.com/photo-1578749556568-bc2c40e68b61",
            audioUrl = "audio/pottery_paddle.mp3",
            funFacts = listOf(
                "Pots are fired outdoors under mounds of burning rice straw rather than brick kilns.",
                "Kampong Chhnang clay water jars naturally keep drinking water cool even in tropical heat."
            ),
            significance = "Essential ancient utilitarian craft sustaining rural livelihoods.",
            tags = listOf("Pottery", "Kampong Chhnang", "Terracotta", "Clay", "Folk Art"),
            isFeatured = false,
            rating = 4.6,
            details = CategoryDetails.FineArts(
                artMedium = "Natural alluvial river clay, wood ash, rice straw",
                craftingProcess = listOf(
                    "Digging and kneading natural red clay with water",
                    "Hand-paddling walls using wooden paddle and river stone inside",
                    "Inscribing traditional geometric comb patterns",
                    "Air-drying under shade",
                    "Open bonfire firing using rice straw and palm leaves"
                ),
                historicalOrigin = "Prehistoric Funan era settlements",
                unescoStatus = null
            )
        ),

        // CLOTHING
        CulturalItem(
            id = "sampot_chang_kben",
            title = "Sampot Chang Kben",
            khmerTitle = "សំពត់ចងក្បិន",
            category = CultureCategory.CLOTHING,
            shortDescription = "Traditional Khmer lower garment wrapped around legs and tucked at the lower back.",
            description = "Sampot Chang Kben is an iconic rectangular cloth measuring 3 meters long by 1 meter wide. Worn by both men and women for formal ceremonies, weddings, and royal events. The fabric is wrapped around the waist, twisted between the legs, and tucked securely into the lower back waistband, creating a comfortable pant-like drape resembling knickerbockers.",
            historicalEra = "Funan Era (1st–6th Century AD) influenced by Indian dhoti, popularized in Angkor",
            location = CulturalLocation(
                name = "National Museum of Cambodia",
                province = "Phnom Penh",
                latitude = 11.5658,
                longitude = 104.9288
            ),
            imageUrl = "https://images.unsplash.com/photo-1509631179647-0177331693ae",
            audioUrl = null,
            funFacts = listOf(
                "Historically, specific colors of Sampot Chang Kben were worn on specific days of the week following astrology.",
                "Sunday was Red, Monday was Orange, Tuesday was Purple, Wednesday was Mustard, Thursday was Green, Friday was Blue, Saturday was Dark Violet."
            ),
            significance = "Quintessential ceremonial garment of Khmer nobility and traditional weddings.",
            tags = listOf("Sampot", "Chang Kben", "Formal Wear", "Weddings", "Traditional Fashion"),
            isFeatured = true,
            rating = 4.8,
            details = CategoryDetails.Clothing(
                garmentType = "Ceremonial Lower Garment",
                material = "Heavy Woven Silk or Cotton",
                wearingOccasion = "Weddings, Royal Ceremonies, Khmer New Year, Official Functions",
                genderTarget = "Unisex (Men and Women)"
            )
        ),
        CulturalItem(
            id = "khmer_krama",
            title = "Khmer Krama",
            khmerTitle = "ក្រមា",
            category = CultureCategory.CLOTHING,
            shortDescription = "Iconic Cambodian checkered scarf used as a headwrap, belt, towel, and baby sling.",
            description = "The Krama is the national scarf and ultimate symbol of Cambodian everyday life. Typically woven with red, blue, or black checkered patterns on a white background, the Krama is worn by farmers, monks, royalty, and urban youth. It serves dozens of functions: sun protection, face mask, belt, towel, hammock for infants, weapon wrapper (Bokator), and fashion accessory.",
            historicalEra = "Pre-Angkorian origins",
            location = CulturalLocation(
                name = "Takeo Weaving Centers",
                province = "Takeo",
                latitude = 10.9833,
                longitude = 104.7833
            ),
            imageUrl = "https://images.unsplash.com/photo-1607604276583-eef5d076aa5f",
            audioUrl = null,
            funFacts = listOf(
                "In 2018, Cambodians set a Guinness World Record by weaving a 1,149-meter long Krama in Phnom Penh.",
                "Bokator martial artists use stiff rolled Kramas as defensive blocks and binding tools."
            ),
            significance = "National symbol of resilience, versatility, and everyday Cambodian identity.",
            tags = listOf("Krama", "Scarf", "Everyday Wear", "Bokator", "National Symbol"),
            isFeatured = true,
            rating = 4.9,
            details = CategoryDetails.Clothing(
                garmentType = "Multipurpose Scarf / Wrap",
                material = "100% Cotton or Soft Silk",
                wearingOccasion = "Daily life, Farming, Travel, Martial Arts, Fashion",
                genderTarget = "Unisex"
            )
        ),
        CulturalItem(
            id = "sampot_hol",
            title = "Sampot Hol",
            khmerTitle = "សំពត់ហូល",
            category = CultureCategory.CLOTHING,
            shortDescription = "Luxurious Khmer silk tube skirt featuring intricate tie-dyed geometric ikat patterns.",
            description = "Sampot Hol is a traditional female tube skirt woven from fine silk yarn using the ikat technique. It features over 200 classic pattern variations such as sirey (lanterns), floral vines, and geometric lattices. Available in 5 distinct types (Hol Pnong, Hol Somrity, etc.), it forms the core of women's dress for religious holidays and celebrations.",
            historicalEra = "Angkorian Court Fashion",
            location = CulturalLocation(
                name = "Prek Changkran Silk Village",
                province = "Kampong Cham",
                latitude = 12.0000,
                longitude = 105.4500
            ),
            imageUrl = "https://images.unsplash.com/photo-1584917865442-de89df76afd3",
            audioUrl = null,
            funFacts = listOf(
                "Authentic Sampot Hol contains no modern synthetic dyes, relying on traditional tree bark and lac recipes."
            ),
            significance = "Elegance of Cambodian women's formal silk attire.",
            tags = listOf("Sampot Hol", "Silk Skirt", "Ikat", "Formal Wear", "Women Fashion"),
            isFeatured = false,
            rating = 4.7,
            details = CategoryDetails.Clothing(
                garmentType = "Traditional Silk Skirt",
                material = "Pure Cambodian Golden Silk",
                wearingOccasion = "Religious festivals, Temple visits, Formal receptions",
                genderTarget = "Women"
            )
        ),
        CulturalItem(
            id = "royal_ceremonial_attire",
            title = "Chut Preah Reach Pithi",
            khmerTitle = "ឈុតព្រះរាជពិធី",
            category = CultureCategory.CLOTHING,
            shortDescription = "Opulent royal ceremonial dress featuring gold-embroidered Sbaai shawls and jewelry.",
            description = "Chut Preah Reach Pithi represents the grandest pinnacle of Cambodian high fashion worn during royal coronations, state banquets, and high-tier wedding rituals. Women wear an intricately beaded golden diagonal shawl (Sbaai) draped across the left shoulder over a gold-brocaded Sampot, complemented by ornate brass/gold armlets (Krom), necklaces, and waist belts.",
            historicalEra = "Angkorian Royalty to Modern Constitutional Monarchy",
            location = CulturalLocation(
                name = "Royal Palace Museum",
                province = "Phnom Penh",
                latitude = 11.5625,
                longitude = 104.9315
            ),
            imageUrl = "https://images.unsplash.com/photo-1515886657613-9f3515b0c78f",
            audioUrl = null,
            funFacts = listOf(
                "The Sbaai shawl is wrapped so meticulously that it takes two expert dressers up to 2 hours to fit the bride or dancer."
            ),
            significance = "Majesty of Khmer royal heritage and wedding ceremonies.",
            tags = listOf("Royal Attire", "Sbaai", "Gold Embroidery", "Wedding", "Royalty"),
            isFeatured = false,
            rating = 4.9,
            details = CategoryDetails.Clothing(
                garmentType = "Royal Ceremonial Ensemble",
                material = "Metallic Gold Thread, Silk Brocade, Precious Gems",
                wearingOccasion = "Coronations, Royal Weddings, Formal Diplomatic Galas",
                genderTarget = "Women (and complementary Royal Men Ensemble)"
            )
        ),

        // FESTIVALS
        CulturalItem(
            id = "khmer_new_year",
            title = "Choul Chnam Thmey",
            khmerTitle = "បុណ្យចូលឆ្នាំថ្មីប្រពៃណីជាតិ",
            category = CultureCategory.FESTIVALS,
            shortDescription = "Three-day solar New Year celebration in mid-April filled with games, water rituals, and joy.",
            description = "Choul Chnam Thmey ('Enter the New Year') is Cambodia's largest national holiday, celebrated for three days starting April 13th or 14th marking the end of the harvest season. Day 1 (Maha Songkran) welcomes the new New Year Angel (Devada). Day 2 (Virak Vanabat) is dedicated to charity and honoring parents. Day 3 (Vearak Loek Sak) involves bathing Buddha statues and elders with scented water (Srang Preah) for blessings.",
            historicalEra = "Ancient Solar Calendar (Angkorian Era)",
            location = CulturalLocation(
                name = "Nationwide (Angkor Sankranta in Siem Reap)",
                province = "Siem Reap",
                latitude = 13.4125,
                longitude = 103.8670
            ),
            imageUrl = "https://images.unsplash.com/photo-1530103862676-de8c9debad1d",
            audioUrl = "audio/khmer_new_year_trot.mp3",
            funFacts = listOf(
                "Villagers gather at pagodas to play ancient games like Bos Angkunh (nut tossing) and Leak Kanseng.",
                "Mounds of sand (Phnom Sandik) are built at temples to seek forgiveness for past mistakes."
            ),
            significance = "Grandest annual cultural reunion, renewal of family ties and spiritual clearing.",
            tags = listOf("Khmer New Year", "Sankranta", "April", "Water Ritual", "Angkor Sankranta"),
            isFeatured = true,
            rating = 5.0,
            details = CategoryDetails.Festivals(
                seasonOrDate = "April 13–16 (Solar New Year)",
                traditions = listOf(
                    "Welcoming the New Year Angel (Devada)",
                    "Building Sand Mounds (Phnom Sandik)",
                    "Bathing Buddha Statues & Parents (Srang Preah)",
                    "Traditional Folk Games (Bos Angkunh, Chhoung)"
                ),
                keyActivities = listOf("Angkor Sankranta festival", "Pagoda food offerings", "Robam Trot performances"),
                durationDays = 3
            )
        ),
        CulturalItem(
            id = "pchum_ben",
            title = "Phchum Ben (Ancestors' Day)",
            khmerTitle = "បុណ្យភ្ជុំបិណ្ឌ",
            category = CultureCategory.FESTIVALS,
            shortDescription = "15-day religious festival honoring seven generations of departed ancestors.",
            description = "Phchum Ben is a deeply moving 15-day Theravada Buddhist festival occurring in the 10th month of the Khmer lunar calendar (September/October). Cambodians visit at least seven pagodas to offer food, prayers, and merit to monks on behalf of deceased ancestors. Before dawn on the final day, devotees throw sweet rice balls (Bay Ben) into temple yards to feed hungry spirits (Preta).",
            historicalEra = "Angkorian Theravada Buddhist Tradition",
            location = CulturalLocation(
                name = "Wat Botum & Pagodas Nationwide",
                province = "Phnom Penh",
                latitude = 11.5583,
                longitude = 104.9311
            ),
            imageUrl = "https://images.unsplash.com/photo-1518709268805-4e9042af9f23",
            audioUrl = "audio/pchum_ben_chanting.mp3",
            funFacts = listOf(
                "It is believed the gates of hell open during this lunar period, allowing spirits to search for food offerings from living relatives.",
                "Devotees wake up at 3:00 AM to perform the 'Boh Bay Ben' rice tossing ritual."
            ),
            significance = "Deepest expression of filial piety, ancestor reverence, and community merit-making.",
            tags = listOf("Phchum Ben", "Ancestors", "Pagoda", "Buddhism", "September"),
            isFeatured = true,
            rating = 4.9,
            details = CategoryDetails.Festivals(
                seasonOrDate = "September / October (15th day of waning moon of Bhadrapada)",
                traditions = listOf(
                    "Visiting 7 different pagodas",
                    "Offering Bay Ben rice balls before dawn",
                    "Chanting Buddhist suttas for ancestors",
                    "Family reunion feasts"
                ),
                keyActivities = listOf("Boh Bay Ben pre-dawn ritual", "Pagoda alms giving", "Monk blessings"),
                durationDays = 15
            )
        ),
        CulturalItem(
            id = "water_festival",
            title = "Bon Om Touk (Water & Moon Festival)",
            khmerTitle = "បុណ្យអុំទូក បណ្តែតប្រទីប និងសំពះព្រះខែ",
            category = CultureCategory.FESTIVALS,
            shortDescription = "Exhilarating November festival celebrating the flow reversal of Tonle Sap River.",
            description = "Bon Om Touk takes place at the November full moon, marking the natural phenomenon where the Tonle Sap River reverses its current back into the Mekong. Millions gather along the Phnom Penh riverfront to watch hundreds of colorful dragon boats (Toukngeak) race. At night, illuminated royal floats (Bandaet Pratip) glide across the water while crowds eat Ak Ambok (flattened rice) during moon worship (Sampeas Preah Khae).",
            historicalEra = "Angkorian Era (Naval victory celebrations of King Jayavarman VII)",
            location = CulturalLocation(
                name = "Tonle Sap Riverfront",
                province = "Phnom Penh",
                latitude = 11.5683,
                longitude = 104.9350
            ),
            imageUrl = "https://images.unsplash.com/photo-1514525253161-7a46d19cd819",
            audioUrl = "audio/dragon_boat_cheering.mp3",
            funFacts = listOf(
                "Dragon boats carry up to 80 rowers clad in matching uniforms paddling to rhythmic drumbeats.",
                "The Tonle Sap is one of the only rivers in the world whose flow direction reverses twice a year."
            ),
            significance = "Celebration of agricultural abundance, Mekong river life, and naval prowess.",
            tags = listOf("Water Festival", "Bon Om Touk", "Boat Race", "Tonle Sap", "Phnom Penh"),
            isFeatured = true,
            rating = 4.9,
            details = CategoryDetails.Festivals(
                seasonOrDate = "November (Full Moon of Kadeuk lunar month)",
                traditions = listOf(
                    "Dragon Boat Races (Om Touk)",
                    "Illuminated River Floats (Bandaet Pratip)",
                    "Moon Salutation (Sampeas Preah Khae)",
                    "Eating Flattened Rice with Banana & Coconut (Eat Ak Ambok)"
                ),
                keyActivities = listOf("National boat racing championships", "Night fireworks show", "Riverfront concerts"),
                durationDays = 3
            )
        ),
        CulturalItem(
            id = "royal_ploughing_ceremony",
            title = "Preah Reach Pithi Chrot Preah Neangkoal",
            khmerTitle = "ព្រះរាជពិធីច្រត់ព្រះនង្គ័ល",
            category = CultureCategory.FESTIVALS,
            shortDescription = "Ancient agricultural ritual predicting harvests by observing sacred royal oxen.",
            description = "Held in May to mark the beginning of the rice planting season, this royal ritual features a ceremonial ploughing of sacred ground led by royal representatives. Afterwards, two sacred royal oxen (Preah Neangkoal) are offered seven trays of food: rice, corn, beans, sesame, grass, water, and wine. Astrologers interpret which crops the oxen eat to forecast annual rainfall, crop yields, and weather.",
            historicalEra = "Funan/Angkorian Royal Agricultural Rites",
            location = CulturalLocation(
                name = "Veal Preah Meru (Royal Park)",
                province = "Phnom Penh",
                latitude = 11.5647,
                longitude = 104.9292
            ),
            imageUrl = "https://images.unsplash.com/photo-1500382017468-9049fed747ef",
            audioUrl = null,
            funFacts = listOf(
                "If the royal oxen choose rice and corn, abundant grain harvests are predicted for the year.",
                "If they drink wine, astrologers warn of potential security disturbances or disputes."
            ),
            significance = "Royal blessing for the nation's farmers and agricultural prosperity.",
            tags = listOf("Royal Ploughing", "Agriculture", "Royal Oxen", "Rice Planting", "May"),
            isFeatured = false,
            rating = 4.7,
            details = CategoryDetails.Festivals(
                seasonOrDate = "May (4th day of waning moon of Visak lunar month)",
                traditions = listOf(
                    "Ceremonial triple ploughing of sacred field",
                    "Royal Oxen food selection prediction",
                    "Blessing of rice seeds distributed to farmers"
                ),
                keyActivities = listOf("Royal procession", "Oxen feeding ritual", "Astrological harvest declaration"),
                durationDays = 1
            )
        ),

        // CUISINE
        CulturalItem(
            id = "fish_amok",
            title = "Fish Amok",
            khmerTitle = "អាម៉ុកត្រី",
            category = CultureCategory.CUISINE,
            shortDescription = "The national dish of Cambodia: silky steamed fish curry wrapped in banana leaf cups.",
            description = "Fish Amok (Amok Trey) is Cambodia's undisputed culinary masterpiece. Fresh snakehead or catfish fillets are gently coated in rich coconut cream, fresh egg, fish sauce, and freshly pounded green Kroeung (lemongrass, galangal, kaffir lime zest, turmeric, garlic, shallots). The mixture is placed over torn wild noni leaves (Sleok Yor) in folded banana leaf bowls and gently steamed into a mousseline-like soufflé.",
            historicalEra = "Angkorian Royal Cuisine Tradition",
            location = CulturalLocation(
                name = "Traditional Khmer Restaurants",
                province = "Siem Reap",
                latitude = 13.3611,
                longitude = 103.8597
            ),
            imageUrl = "https://images.unsplash.com/photo-1540420773420-3366772f4999",
            audioUrl = null,
            funFacts = listOf(
                "Noni leaves give authentic Amok a subtle herbal bitterness that balances rich coconut cream.",
                "Steaming inside banana leaf cups infuses a delicate sweet floral aroma."
            ),
            significance = "National culinary icon representing the harmony of freshwater fish and aromatic herbs.",
            tags = listOf("Fish Amok", "National Dish", "Curry", "Steamed", "Kroeung", "Coconut"),
            isFeatured = true,
            rating = 5.0,
            details = CategoryDetails.Cuisine(
                flavorProfile = "Silky, aromatic, creamy coconut with subtle citrus and earthy turmeric notes",
                keyIngredients = listOf(
                    "Fresh river fish (Snakehead/Catfish)",
                    "Green Kroeung paste (Lemongrass, Galangal, Kaffir Lime, Turmeric)",
                    "Fresh Coconut Cream & Milk",
                    "Wild Noni leaves (Sleok Yor)",
                    "Prahok (Fermented fish paste)"
                ),
                recipeOverview = listOf(
                    "Pound fresh herbs into Kroeung paste using a stone mortar",
                    "Whisk coconut cream, egg, fish sauce, Kroeung, and fish fillets",
                    "Line folded banana leaf cups with fresh noni leaves",
                    "Pour mixture into cups and steam over boiling water for 20 minutes",
                    "Garnish with sliced red chili and kaffir lime ribbons"
                ),
                spiceLevel = "Mild"
            )
        ),
        CulturalItem(
            id = "samlor_korko",
            title = "Samlor Korko",
            khmerTitle = "សម្លកកូរ",
            category = CultureCategory.CUISINE,
            shortDescription = "Centuries-old nourishing harvest soup packed with green vegetables, fish, and toasted rice.",
            description = "Samlor Korko ('Stirring Soup') is widely considered Cambodia's true ancestral national dish. Traditionally consumed by farmers and royalty alike, it combines seasonal countryside vegetables (green papaya, green banana, eggplant, long beans, pumpkin, pumpkin leaves) with fresh river catfish or pork belly. The signature thickness and smoky flavor come from ground toasted rice (Rith) stirred into green Kroeung and Prahok broth.",
            historicalEra = "Pre-Angkorian Indigenous Culinary Tradition",
            location = CulturalLocation(
                name = "Kampong Thom & Countryside Kitchens",
                province = "Kampong Thom",
                latitude = 12.7111,
                longitude = 104.8889
            ),
            imageUrl = "https://images.unsplash.com/photo-1547592166-23ac45744acd",
            audioUrl = null,
            funFacts = listOf(
                "Legend says a true Samlor Korko should contain at least 10 different green vegetables and herbs.",
                "'Korko' means to continuously stir as ingredients are added in sequence."
            ),
            significance = "Ultimate comforting home-style soup showcasing Cambodian biodiversity.",
            tags = listOf("Samlor Korko", "Soup", "Harvest", "Health", "Traditional"),
            isFeatured = true,
            rating = 4.8,
            details = CategoryDetails.Cuisine(
                flavorProfile = "Savory, herbal, smoky, complex, deeply comforting",
                keyIngredients = listOf(
                    "Toasted ground rice (Rith)",
                    "Green Kroeung paste",
                    "Prahok fermented fish paste",
                    "River catfish or pork belly",
                    "Green papaya, raw banana, pumpkin, eggplant, Moringa leaves"
                ),
                recipeOverview = listOf(
                    "Sear fish/meat with Kroeung and Prahok until fragrant",
                    "Add hard green vegetables and simmer in stock",
                    "Stir in toasted ground rice to thicken broth",
                    "Add delicate green leaf vegetables right before serving"
                ),
                spiceLevel = "Mild"
            )
        ),
        CulturalItem(
            id = "nom_banh_chok",
            title = "Nom Banh Chok",
            khmerTitle = "នំបាញ់ចុក",
            category = CultureCategory.CUISINE,
            shortDescription = "Hand-pressed fermented rice noodles topped with warm lemongrass fish gravy and fresh herbs.",
            description = "Nom Banh Chok is Cambodia's beloved traditional breakfast. Fermented rice is laboriously stone-ground, pressed into fine noodles through copper dies into boiling water. Served at room temperature topped with a warm green fish curry gravy (Samlor Khmer) made from pounded river fish, coconut milk, yellow Kroeung, and fingerroot (Kchay), accompanied by a mountain of raw banana blossom, cucumbers, bean sprouts, and fresh mint.",
            historicalEra = "Angkorian Era (depicted in folklore tales of Devat-Nom Banh Chok)",
            location = CulturalLocation(
                name = "Preah Dak Village",
                province = "Siem Reap",
                latitude = 13.4333,
                longitude = 103.9500
            ),
            imageUrl = "https://images.unsplash.com/photo-1569718212165-3a8278d5f624",
            audioUrl = null,
            funFacts = listOf(
                "Preah Dak village near Banteay Srei is world-famous as the epicenter of handmade Nom Banh Chok.",
                "Women traditionally carried Nom Banh Chok baskets balanced on shoulder poles (Rong) through villages."
            ),
            significance = "Essential daily Khmer breakfast and celebratory feast dish.",
            tags = listOf("Nom Banh Chok", "Rice Noodles", "Breakfast", "Preah Dak", "Curry"),
            isFeatured = false,
            rating = 4.9,
            details = CategoryDetails.Cuisine(
                flavorProfile = "Fresh, earthy lemongrass, subtle fish richness, refreshing herbal crunch",
                keyIngredients = listOf(
                    "Hand-pressed fermented rice noodles",
                    "De-boned minced river fish",
                    "Kroeung with fingerroot (Kchay) & turmeric",
                    "Thin coconut milk",
                    "Raw banana blossom, water lily stems, cucumber, mint, wild basil"
                ),
                recipeOverview = listOf(
                    "Boil fish with lemongrass and de-bone flesh",
                    "Pound fish with Kroeung and fingerroot in mortar",
                    "Simmer fish paste in coconut milk broth",
                    "Ladle warm gravy over fresh rice noodles and garnish with herbs"
                ),
                spiceLevel = "Mild"
            )
        ),
        CulturalItem(
            id = "beef_lok_lak",
            title = "Beef Lok Lak",
            khmerTitle = "ឡុកឡាក់សាច់គោ",
            category = CultureCategory.CUISINE,
            shortDescription = "Wok-seared tender beef cubes served over crisp lettuce and Kampot pepper lime dip.",
            description = "Beef Lok Lak is a classic Cambodian wok stir-fry featuring tender marinated beef cubes seared on high heat. Served on a bed of crisp lettuce leaves, sliced ripe tomatoes, and sweet red onions. The soul of the dish is its dipping sauce: a zesty blend of freshly crushed Kampot black pepper, sea salt, and fresh lime juice.",
            historicalEra = "19th Century French Colonial era fusion with traditional Khmer seasoning",
            location = CulturalLocation(
                name = "Kampot & Phnom Penh Bistros",
                province = "Kampot",
                latitude = 10.6167,
                longitude = 104.1833
            ),
            imageUrl = "https://images.unsplash.com/photo-1544025162-d76694265947",
            audioUrl = null,
            funFacts = listOf(
                "'Lok Lak' refers to the rapid shaking action of the wok while flash-sear cooking the beef cubes.",
                "Authentic Khmer Lok Lak must be served with Kampot Pepper lime dip, not tomato ketchup."
            ),
            significance = "Popular celebration dish showcasing world-renowned Kampot pepper.",
            tags = listOf("Beef Lok Lak", "Kampot Pepper", "Stir-fry", "Wok", "Phnom Penh"),
            isFeatured = false,
            rating = 4.7,
            details = CategoryDetails.Cuisine(
                flavorProfile = "Savory, tangy, peppery citrus kick, tender and juicy",
                keyIngredients = listOf(
                    "Tenderloin beef cubes",
                    "Soy sauce, oyster sauce, garlic, palm sugar marinade",
                    "Crushed Kampot black pepper",
                    "Fresh lime juice",
                    "Crisp lettuce, tomato slices, onions"
                ),
                recipeOverview = listOf(
                    "Marinate beef cubes for 30 minutes in garlic soy mix",
                    "Mix Kampot pepper, salt, and fresh lime juice for dipping sauce",
                    "Flash sear beef cubes in smoking hot wok for 2 minutes",
                    "Plate over raw salad and serve hot with fried egg (optional)"
                ),
                spiceLevel = "Medium"
            )
        ),
        CulturalItem(
            id = "kralan",
            title = "Kralan Sticky Rice",
            khmerTitle = "ក្រឡាន",
            category = CultureCategory.CUISINE,
            shortDescription = "Glutinous sticky rice, coconut milk, and black beans roasted inside bamboo cylinders.",
            description = "Kralan is a famous Cambodian countryside street snack. Fragrant sticky rice is mixed with sweet coconut milk, grated coconut meat, black beans, and a pinch of salt, then packed tightly into hollow fragrant bamboo shafts (Thmor bamboo). The open bamboo ends are sealed with coconut husks or banana leaves and roasted slowly over charcoal embers.",
            historicalEra = "Ancient Angkorian Military Rations & Countryside Tradition",
            location = CulturalLocation(
                name = "Thma Kreb Kralan Village",
                province = "Kratie",
                latitude = 12.4833,
                longitude = 106.0167
            ),
            imageUrl = "https://images.unsplash.com/photo-1505253716362-afaea1d3d1af",
            audioUrl = null,
            funFacts = listOf(
                "Khmer soldiers carried Kralan during ancient military marches because the bamboo kept rice fresh for days.",
                "Thma Kreb in Kratie and Samrong Tong in Kampong Speu produce Cambodia's most prized Kralan."
            ),
            significance = "Iconic eco-friendly snack baked in natural bamboo.",
            tags = listOf("Kralan", "Sticky Rice", "Bamboo", "Kratie", "Street Food"),
            isFeatured = false,
            rating = 4.8,
            details = CategoryDetails.Cuisine(
                flavorProfile = "Sweet, rich coconut aroma, smoky wood-fired fragrance, chewy rice texture",
                keyIngredients = listOf(
                    "Sticky glutinous rice (Ngap)",
                    "Fresh coconut cream & grated coconut",
                    "Pre-cooked black beans",
                    "Palm sugar & sea salt",
                    "Wild bamboo shafts & banana leaf plugs"
                ),
                recipeOverview = listOf(
                    "Soak sticky rice and mix with coconut cream, black beans, sugar, salt",
                    "Pack rice mixture into green bamboo cylinders",
                    "Plug ends with coconut husk",
                    "Roast over low charcoal embers turning frequently for 90 minutes",
                    "Peel outer burnt bamboo strip to expose clean inner husk before eating"
                ),
                spiceLevel = "Sweet"
            )
        ),

        // INSTRUMENTS
        CulturalItem(
            id = "roneat_ek",
            title = "Roneat Ek",
            khmerTitle = "រនាតឯក",
            category = CultureCategory.INSTRUMENTS,
            shortDescription = "Primary lead wooden xylophone with 21 suspended bars over a curved boat soundbox.",
            description = "The Roneat Ek is the lead high-pitched xylophone of the sacred Pinpeat and Mahori orchestras. It consists of 21 rectangular wooden or bamboo bars (made of dense rosewood or bamboo) suspended by cord over an ornate boat-shaped sound resonator (Snaeng). The musician uses two mallets (padded for soft Mahori or hard for outdoor Pinpeat) to lead fast virtuosic melodic improvisations.",
            historicalEra = "Angkorian Era (bas-reliefs at Bayon and Angkor Wat)",
            location = CulturalLocation(
                name = "Royal University of Fine Arts",
                province = "Phnom Penh",
                latitude = 11.5667,
                longitude = 104.9283
            ),
            imageUrl = "https://images.unsplash.com/photo-1511671782779-c97d3d27a1d4",
            audioUrl = "audio/roneat_ek_solo.mp3",
            funFacts = listOf(
                "The boat-shaped soundbox symbolizes the dragon/naga navigating sacred waters.",
                "Bars are tuned by applying a mixture of beeswax and lead shavings underneath each bar end."
            ),
            significance = "Leader of the classic Khmer Pinpeat royal court orchestra.",
            tags = listOf("Roneat Ek", "Xylophone", "Pinpeat", "Mahori", "Rosewood"),
            isFeatured = true,
            rating = 4.9,
            details = CategoryDetails.Instruments(
                instrumentFamily = "Percussion Idiophone (Tuned Xylophone)",
                materialsUsed = listOf("Neang Nuon / Rosewood bars", "Carved teak soundbox", "Beeswax tuning weight", "Rawhide cord"),
                ensembleType = "Pinpeat & Mahori Orchestras",
                playingMethod = "Struck with two mallets (hard rawhide or padded cloth heads)"
            )
        ),
        CulturalItem(
            id = "chapei_dang_veng",
            title = "Chapei Dang Veng",
            khmerTitle = "ចាប៉ីដងវែង",
            category = CultureCategory.INSTRUMENTS,
            shortDescription = "Ancient long-necked plucked lute used in epic solo storytelling and song duels.",
            description = "The Chapei Dang Veng is a legendary two-stringed plucked lute featuring a long carved wooden neck (up to 1.8 meters) and a wooden flat soundbox. The musician plucks the strings using a horn plectrum attached to the index finger while improvising poetic lyrics, moral teachings, ancient myths, and humorous social commentaries.",
            historicalEra = "Angkorian Era (depicted on 12th-century temple lintels)",
            location = CulturalLocation(
                name = "Kampong Speu & Phnom Penh Arts Centers",
                province = "Kampong Speu",
                latitude = 11.4500,
                longitude = 104.5167
            ),
            imageUrl = "https://images.unsplash.com/photo-1465847899084-d164df4dedc6",
            audioUrl = "audio/chapei_storytelling.mp3",
            funFacts = listOf(
                "Grand Master Kong Nay was the most iconic blind master of Chapei Dang Veng, known as the 'Ray Charles of Cambodia'.",
                "Chapei masters can improvise rhyming lyrics on any topic given by the audience on the spot."
            ),
            significance = "UNESCO Intangible Cultural Heritage in Need of Urgent Safeguarding (2016).",
            tags = listOf("UNESCO", "Chapei", "Lute", "Kong Nay", "Storytelling"),
            isFeatured = true,
            rating = 5.0,
            details = CategoryDetails.Instruments(
                instrumentFamily = "Plucked Chordophone (Long-necked Lute)",
                materialsUsed = listOf("Kranhung hardwood neck", "Lightwood soundbox board", "Buffalo horn plectrum & tuning pegs"),
                ensembleType = "Solo Storytelling & Chapei Ensemble",
                playingMethod = "Plucked with a horn plectrum worn on the right index finger"
            )
        ),
        CulturalItem(
            id = "tro_khmer",
            title = "Tro Khmer",
            khmerTitle = "ទ្រខ្មែរ",
            category = CultureCategory.INSTRUMENTS,
            shortDescription = "Traditional three-stringed spike fiddle with coconut shell soundbox covered in snake skin.",
            description = "Tro Khmer is a delicate three-stringed vertical spike fiddle. Its resonator is crafted from a special coconut shell (Dung) covered with python or water snake skin. Played with a horsehair bow positioned between the strings, Tro Khmer produces a sweet, expressive, crying tone essential for classical Mahori court music and wedding ceremonies.",
            historicalEra = "Pre-Angkorian / Angkorian Era",
            location = CulturalLocation(
                name = "Department of Performing Arts",
                province = "Phnom Penh",
                latitude = 11.5600,
                longitude = 104.9250
            ),
            imageUrl = "https://images.unsplash.com/photo-1514525253161-7a46d19cd819",
            audioUrl = "audio/tro_khmer_melody.mp3",
            funFacts = listOf(
                "The bow hair is permanently woven between the strings so it cannot be separated from the instrument.",
                "A small wooden bridge rests on the python skin membrane to transfer string vibrations."
            ),
            significance = "Soul of traditional Khmer string chamber ensembles.",
            tags = listOf("Tro Khmer", "Fiddle", "Spike Fiddle", "Mahori", "Wedding Music"),
            isFeatured = false,
            rating = 4.8,
            details = CategoryDetails.Instruments(
                instrumentFamily = "Bowed Chordophone (Spike Fiddle)",
                materialsUsed = listOf("Elephant ivory / Rosewood neck", "Elephant coconut shell resonator", "Python skin soundboard", "Horsehair bow"),
                ensembleType = "Mahori Ensemble & Wedding Orchestra",
                playingMethod = "Bowed vertically while resting on the seated musician's lap"
            )
        ),
        CulturalItem(
            id = "kraapeu",
            title = "Kraapeu (Crocodile Zither)",
            khmerTitle = "ក្រពើ",
            category = CultureCategory.INSTRUMENTS,
            shortDescription = "Floor-plucked zither hollowed into the shape of a crocodile with 3 strings.",
            description = "The Kraapeu (also known as Takhe) is a floor zither carved from a solid log of jackfruit wood shaped to resemble a stylized crocodile. It features three strings (two silk/nylon and one brass) running across raised wooden frets. The player seated on the floor plucks the strings with a pointed ivory or bone plectrum tied to the index finger.",
            historicalEra = "Angkorian Court Era",
            location = CulturalLocation(
                name = "Siem Reap Music Conservation Center",
                province = "Siem Reap",
                latitude = 13.3622,
                longitude = 103.8590
            ),
            imageUrl = "https://images.unsplash.com/photo-1520523839897-bd0b52f945a0",
            audioUrl = "audio/kraapeu_zither.mp3",
            funFacts = listOf(
                "The head of the instrument is often carved into a crocodile head with mother-of-pearl teeth.",
                "It produces a resonant buzzing timbre due to raised bamboo frets."
            ),
            significance = "Unique Khmer string instrument bridging court and folk traditions.",
            tags = listOf("Kraapeu", "Crocodile Zither", "Takhe", "Zither", "Plucked"),
            isFeatured = false,
            rating = 4.7,
            details = CategoryDetails.Instruments(
                instrumentFamily = "Plucked Board Zither",
                materialsUsed = listOf("Hollowed Jackfruit wood body", "Mother-of-pearl inlay", "Brass & nylon strings", "Bone frets"),
                ensembleType = "Mahori & Ayai Ensembles",
                playingMethod = "Plucked with a bone plectrum tied to index finger while fretting with left hand"
            )
        ),
        CulturalItem(
            id = "chhing",
            title = "Chhing Finger Cymbals",
            khmerTitle = "ឈិង",
            category = CultureCategory.INSTRUMENTS,
            shortDescription = "Pair of small thick brass finger cymbals providing the foundational pulse for Khmer music.",
            description = "The Chhing consists of a pair of small, thick bowl-shaped cymbals forged from bronze or brass, joined by a cord. Held in both hands, one cymbal is struck against the edge of the other to produce two distinct sounds: an open ringing 'Chhing' sound and a muted dull 'Chhap' sound. The Chhing player acts as the conductor regulating the tempo and time cycle of the entire orchestra.",
            historicalEra = "Angkorian Era (carved on temple walls throughout Angkor)",
            location = CulturalLocation(
                name = "National Museum of Cambodia",
                province = "Phnom Penh",
                latitude = 11.5658,
                longitude = 104.9288
            ),
            imageUrl = "https://images.unsplash.com/photo-1519892300165-cb5542fb47c7",
            audioUrl = "audio/chhing_rhythm.mp3",
            funFacts = listOf(
                "Without the Chhing, a Pinpeat or Mahori orchestra cannot maintain rhythm.",
                "The alternating 'Chhing' (open) and 'Chhap' (closed) strikes define Khmer musical meter."
            ),
            significance = "Metronome and rhythmic heartbeat of Cambodian classical music.",
            tags = listOf("Chhing", "Cymbals", "Percussion", "Rhythm", "Pinpeat"),
            isFeatured = false,
            rating = 4.8,
            details = CategoryDetails.Instruments(
                instrumentFamily = "Percussion Idiophone (Vessel Cymbals)",
                materialsUsed = listOf("Heavy cast bronze / brass alloy", "Braided silk cord"),
                ensembleType = "All traditional Khmer ensembles (Pinpeat, Mahori, Lakhon Khol)",
                playingMethod = "Struck edge-to-edge for open ring or clamped together for damped stroke"
            )
        ),
        CulturalItem(
            id = "skor_thom",
            title = "Skor Thom Barrel Drums",
            khmerTitle = "ស្គរធំ",
            category = CultureCategory.INSTRUMENTS,
            shortDescription = "Pair of large double-headed barrel drums struck with thick wooden beaters in Pinpeat.",
            description = "Skor Thom are large paired barrel drums hollowed from solid hardwood logs and covered with buffalo skin heads tuned to different pitches (one high-pitched male drum, one low-pitched female drum). Positioned at an angle on wooden stands, the drummer strikes the drumheads and wooden shells with heavy wooden sticks, providing thunderous rhythmic energy during royal dance battles and shadow theater.",
            historicalEra = "Angkorian Era (bas-reliefs at Angkor Wat)",
            location = CulturalLocation(
                name = "Royal Palace Music Pavilion",
                province = "Phnom Penh",
                latitude = 11.5625,
                longitude = 104.9315
            ),
            imageUrl = "https://images.unsplash.com/photo-1519892300165-cb5542fb47c7",
            audioUrl = "audio/skor_thom_drums.mp3",
            funFacts = listOf(
                "The two drums are named Skor Thom Proh (Male Drum - high pitch) and Skor Thom Srey (Female Drum - low pitch).",
                "During dramatic battle scenes in Lakhon Khol, the Skor Thom rhythms mimic explosive thunder and warfare."
            ),
            significance = "Thunderous rhythm engine of the royal Pinpeat ensemble.",
            tags = listOf("Skor Thom", "Drums", "Pinpeat", "Percussion", "Royal Court"),
            isFeatured = false,
            rating = 4.8,
            details = CategoryDetails.Instruments(
                instrumentFamily = "Percussion Membranophone (Barrel Drum)",
                materialsUsed = listOf("Hollowed solid rosewood log", "Water buffalo skin heads", "Rattan tuning laces", "Hardwood drumsticks"),
                ensembleType = "Pinpeat & Lakhon Khol Ensembles",
                playingMethod = "Struck on drumheads and wooden rims with thick wooden sticks"
            )
        )
    )
}
