package com.example.data.repository

import com.example.R
import com.example.data.model.AboutPillar
import com.example.data.model.LocalizedText
import com.example.data.model.PortfolioCategory
import com.example.data.model.PortfolioItem
import com.example.data.model.ProcessStep
import com.example.data.model.SelectableOption
import com.example.data.model.ServiceIconKey
import com.example.data.model.ServiceItem

/**
 * Decoupled CMS-ready content repository.
 * Replace or hydrate these lists from a remote backend / JSON / Firestore source without altering UI components.
 */
class StudioContentRepository {

    val services: List<ServiceItem> = listOf(
        ServiceItem(
            id = "video_editing",
            number = "01",
            title = LocalizedText("Video Editing & Post-Production", "مونتاج الفيديو وما بعد الإنتاج"),
            shortDescription = LocalizedText(
                "Precision editorial pacing, color grading, and immersive sound design for narrative clarity.",
                "مونتاج دقيق، تصحيح ألوان سينمائي، وهندسة صوتية متكاملة لإبراز قوة القصة."
            ),
            fullDescription = LocalizedText(
                "We transform raw footage into cohesive, emotionally resonant films. From narrative assembly and rhythm shaping to cinema-grade color pipelines and multi-stem audio mastering, every cut serves the viewer's attention.",
                "نحوّل اللقطات الخام إلى أفلام متماسكة ذات إيقاع بصري مؤثر، بدءاً من بناء السرد والمونتاج وحتى تدريج الألوان السينمائي ومكساج الصوت الاحترافي."
            ),
            deliverables = listOf(
                LocalizedText("Narrative & Commercial Offline/Online Cut", "مونتاج إعلاني وسردي متكامل"),
                LocalizedText("Cinema Color Grading (Rec.709 / HDR)", "تصحيح وتدريج الألوان السينمائي"),
                LocalizedText("Sound Design, Mixing & Mastering", "تصميم ومكساج الصوت"),
                LocalizedText("Multi-aspect Social & Broadcast Exports", "تصدير متعدد المقاسات للمنصات والشاشات")
            ),
            idealFor = LocalizedText("Documentaries, Brand Films, Campaigns & Creator Series", "الأفلام الوثائقية، أفلام العلامات التجارية، والحملات"),
            estimatedTurnaround = LocalizedText("5–14 Business Days", "٥ إلى ١٤ يوم عمل"),
            imageRes = R.drawable.img_digital_studio,
            iconKey = ServiceIconKey.VIDEO_EDITING,
            featured = true
        ),
        ServiceItem(
            id = "motion_graphics",
            number = "02",
            title = LocalizedText("Motion Graphics & Animation", "الموشن جرافيك والرسوم المتحركة"),
            shortDescription = LocalizedText(
                "2D/3D kinetic typography, broadcast toolkits, and fluid visual explainers.",
                "تصميم الحركة ثنائي وثلاثي الأبعاد، الهويات المتحركة، وفيديوهات الشرح التفاعلية."
            ),
            fullDescription = LocalizedText(
                "Complex products and brand worlds need movement with intention. Our motion directors craft bespoke 2D/3D animation systems, title sequences, UI motion prototypes, and modular motion toolkits.",
                "نمنح العلامات التجارية والمنتجات المعقدة لغة حركية واضحة عبر تصميم مشاهد ثنائية وثلاثية الأبعاد، مقدمات سينمائية، وحزم حركة قابلة لإعادة الاستخدام."
            ),
            deliverables = listOf(
                LocalizedText("2D & 3D Product / Concept Animation", "تحريك المنتجات والمفاهيم ثنائي وثلاثي الأبعاد"),
                LocalizedText("Kinetic Typography & Title Sequences", "نصوص حركية ومقدمات بصرية"),
                LocalizedText("Animated Brand Identity Toolkits", "حزم هوية بصرية متحركة"),
                LocalizedText("Lottie / Transparent Alpha Assets", "ملفات حركة خفيفة للتطبيقات والويب")
            ),
            idealFor = LocalizedText("Tech Launches, Title Sequences, Explainers & UI Showcases", "إطلاقات التقنية، شروحات المنتجات، والهويات البصرية"),
            estimatedTurnaround = LocalizedText("1–3 Weeks", "أسبوع إلى ٣ أسابيع"),
            imageRes = R.drawable.img_motion_abstract,
            iconKey = ServiceIconKey.MOTION_GRAPHICS,
            featured = true
        ),
        ServiceItem(
            id = "cinematic_production",
            number = "03",
            title = LocalizedText("Cinematic Video Production", "الإنتاج السينمائي للفيديو"),
            shortDescription = LocalizedText(
                "End-to-end directing, cinematography, lighting design, and on-set execution.",
                "إخراج إبداعي، تصوير سينمائي، تصميم إضاءة، وإدارة إنتاج ميداني متكاملة."
            ),
            fullDescription = LocalizedText(
                "From script treatment and storyboarding to cinema-camera capture and atmospheric lighting, we direct full-scale productions designed to look timeless on any screen.",
                "من صياغة المعالجة الإبداعية والستوري بورد إلى التصوير بكاميرات السينما وتصميم الإضاءة الدرامية، ننفذ إنتاجاً بصرياً رفيع المستوى."
            ),
            deliverables = listOf(
                LocalizedText("Creative Treatment & Shot Lists", "المعالجة الإبداعية وقائمة اللقطات"),
                LocalizedText("Directing & Cinema Camera Crew", "الإخراج وفريق التصوير السينمائي"),
                LocalizedText("Studio & Location Lighting Design", "تصميم الإضاءة الداخلية والخارجية"),
                LocalizedText("Master 4K+ Graded Deliverables", "نسخ نهائية بدقة 4K وأعلى")
            ),
            idealFor = LocalizedText("Flagship Brand Anthems, Product Reveals & Event Films", "الأفلام الرئيسية للعلامات التجارية وتدشين المنتجات"),
            estimatedTurnaround = LocalizedText("2–5 Weeks", "أسبوعان إلى ٥ أسابيع"),
            imageRes = R.drawable.img_production_set,
            iconKey = ServiceIconKey.CINEMATIC_PRODUCTION,
            featured = true
        ),
        ServiceItem(
            id = "ai_creation",
            number = "04",
            title = LocalizedText("AI-Powered Image & Video Creation", "إنتاج الصور والفيديو بالذكاء الاصطناعي"),
            shortDescription = LocalizedText(
                "Art-directed generative visuals, concept lookbooks, and hybrid AI-cinema workflows.",
                "مرئيات توليدية موجهة فنياً، لوحات مفاهيم، ومسارات هجينة بين الذكاء الاصطناعي والسينما."
            ),
            fullDescription = LocalizedText(
                "We combine disciplined art direction with cutting-edge generative pipelines to prototype surreal worlds, pitch storyboards, stylized campaign visuals, and hybrid post-production sequences—always curated by human directors.",
                "ندمج التوجيه الفني الاحترافي مع أحدث تقنيات التوليد الذكي لإنتاج عوالم بصرية مبتكرة، لوحات إلهام، ومشاهد إعلانية هجينة بإشراف مخرجين متخصصين."
            ),
            deliverables = listOf(
                LocalizedText("Custom Visual Worlds & Lookbooks", "عوالم بصرية مخصصة ولوحات إلهام"),
                LocalizedText("Art-Directed AI Video Sequences", "مقاطع فيديو مولدة وموجهة فنياً"),
                LocalizedText("Hybrid Compositing & Retouching", "دمج ومعالجة بصرية احترافية"),
                LocalizedText("Consistent Style & Prompt Systems", "أنظمة أسلوب بصري متسقة للعلامة")
            ),
            idealFor = LocalizedText("Rapid Campaign Concepts, Spec Visuals & Experimental Art", "المفاهيم الإعلانية السريعة، العروض التجريبية، والفن البصري"),
            estimatedTurnaround = LocalizedText("4–10 Business Days", "٤ إلى ١٠ أيام عمل"),
            imageRes = R.drawable.img_motion_abstract,
            iconKey = ServiceIconKey.AI_CREATION,
            featured = true
        ),
        ServiceItem(
            id = "commercial_advertising",
            number = "05",
            title = LocalizedText("Commercial Advertising & Promotional Videos", "الإعلانات التجارية والفيديوهات الترويجية"),
            shortDescription = LocalizedText(
                "High-converting hero spots, launch trailers, and performance video suites.",
                "إعلانات رئيسية مؤثرة، عروض إطلاق ترويجية، وحملات فيديو موجهة للنتائج."
            ),
            fullDescription = LocalizedText(
                "Designed for clarity in the first three seconds and memorability long after. We build multi-cut promotional packages tailored for cinema screens, digital placements, and product launches.",
                "نصمم إعلانات تجذب الانتباه منذ الثواني الأولى وتترسخ في الذاكرة، مع حزم نسخ متعددة تلائم منصات العرض الرقمي والتلفزيوني."
            ),
            deliverables = listOf(
                LocalizedText("Hero 30s / 60s Commercial Spot", "إعلان رئيسي ٣٠ أو ٦٠ ثانية"),
                LocalizedText("6s & 15s Performance Cutdowns", "نسخ قصيرة سريعة الإيقاع للحملات"),
                LocalizedText("Hook Variations for A/B Testing", "تنويعات افتتاحية لاختبار الأداء"),
                LocalizedText("Bilingual Captions & Localization", "ترجمة ونصوص ثنائية اللغة")
            ),
            idealFor = LocalizedText("Product Launches, Seasonal Campaigns & Brand Awareness", "إطلاق المنتجات، الحملات الموسمية، وتعزيز الحضور"),
            estimatedTurnaround = LocalizedText("2–4 Weeks", "أسبوعان إلى ٤ أسابيع"),
            imageRes = R.drawable.img_hero_cinema,
            iconKey = ServiceIconKey.COMMERCIAL_ADS
        ),
        ServiceItem(
            id = "graphic_design",
            number = "06",
            title = LocalizedText("Graphic Design & Visual Identity", "التصميم الجرافيكي والهوية البصرية"),
            shortDescription = LocalizedText(
                "Distinctive brand marks, typography systems, key visuals, and brand guidelines.",
                "تصميم الشعارات، أنظمة الخطوط، المرئيات الرئيسية، وأدلة الهوية البصرية."
            ),
            fullDescription = LocalizedText(
                "A timeless brand speaks before a single word is read. We craft minimal, unmistakable visual identities—from geometric logomarks and color architectures to print and digital campaign key art.",
                "الهوية المتقنة تتحدث قبل الكلمات. نصمم هويات بصرية رصينة ومتفردة تشمل الشعارات الهندسية، أنظمة الألوان والخطوط، وأدلة الاستخدام الشاملة."
            ),
            deliverables = listOf(
                LocalizedText("Logo Suite & Geometric Monogram", "تصميم الشعار والرمز الهندسي"),
                LocalizedText("Color, Typography & Layout System", "نظام الألوان والخطوط والشبكة البصرية"),
                LocalizedText("Comprehensive Brand Guidelines PDF", "دليل الهوية البصرية الكامل"),
                LocalizedText("Campaign Posters & Key Art", "ملصقات الحملات والمرئيات الأساسية")
            ),
            idealFor = LocalizedText("New Ventures, Rebrands & Media Properties", "المشاريع الجديدة، إعادة التموضع، والمنصات الإعلامية"),
            estimatedTurnaround = LocalizedText("2–4 Weeks", "أسبوعان إلى ٤ أسابيع"),
            imageRes = R.drawable.img_digital_studio,
            iconKey = ServiceIconKey.GRAPHIC_DESIGN
        ),
        ServiceItem(
            id = "social_media_content",
            number = "07",
            title = LocalizedText("Social Media Content Creation", "صناعة محتوى منصات التواصل الاجتماعي"),
            shortDescription = LocalizedText(
                "Vertical reels, cohesive editorial carousels, and platform-native visual storytelling.",
                "مقاطع عمودية قصيرة، تصاميم متسلسلة متناسقة، وسرد بصري مخصص لكل منصة."
            ),
            fullDescription = LocalizedText(
                "Consistent aesthetic quality across vertical video and editorial feeds. We build monthly or campaign-based visual engines engineered for modern social platforms without sacrificing brand prestige.",
                "جودة بصرية ثابتة عبر الفيديوهات العمودية والمنشورات التفاعلية، مع منظومة محتوى تحافظ على فخامة العلامة وتناسب طبيعة كل منصة."
            ),
            deliverables = listOf(
                LocalizedText("Vertical 9:16 Reels & Shorts Series", "سلسلة مقاطع عمودية قصيرة"),
                LocalizedText("Editorial Carousel & Grid Templates", "قوالب منشورات متناسقة"),
                LocalizedText("Custom Motion Cover Frames", "أغلفة وفواصل بصرية متحركة"),
                LocalizedText("Monthly Content Direction Plan", "خطة توجيه بصري شهرية")
            ),
            idealFor = LocalizedText("Active Brands, Studios, Events & Creative Founders", "العلامات النشطة، الفعاليات، والمبدعين"),
            estimatedTurnaround = LocalizedText("1–2 Weeks / Retainer", "أسبوع إلى أسبوعين / باقات شهرية"),
            imageRes = R.drawable.img_production_set,
            iconKey = ServiceIconKey.SOCIAL_MEDIA
        ),
        ServiceItem(
            id = "web_experience",
            number = "08",
            title = LocalizedText("Website Design & Digital Experiences", "تصميم المواقع والتجارب الرقمية"),
            shortDescription = LocalizedText(
                "Interactive landing pages, portfolio platforms, and atmospheric dark-mode UI/UX.",
                "صفحات هبوط تفاعلية، منصات عرض أعمال، وتجارب واجهات مستخدم سينمائية."
            ),
            fullDescription = LocalizedText(
                "Your digital flagship should feel as directed as your flagship film. We design and architect responsive web and mobile interfaces with strong hierarchy, bilingual LTR/RTL readiness, and seamless motion.",
                "واجهة علامتك الرقمية يجب أن تعكس نفس مستوى الإخراج السينمائي. نصمم تجارب رقمية متجاوبة تدعم اللغتين العربية والإنجليزية بدقة وتناسق."
            ),
            deliverables = listOf(
                LocalizedText("UX Architecture & Interactive Prototypes", "هيكلة تجربة المستخدم والنماذج التفاعلية"),
                LocalizedText("High-Craft Responsive UI Design", "تصميم واجهات متجاوبة عالية الدقة"),
                LocalizedText("Design System & Component Specs", "نظام التصميم ومواصفات المكونات"),
                LocalizedText("Bilingual LTR / RTL Experience Design", "دعم تصميمي كامل للعربية والإنجليزية")
            ),
            idealFor = LocalizedText("Studios, Agencies, Product Flagships & Digital Platforms", "الاستوديوهات، المنتجات الرقمية، والمنصات التفاعلية"),
            estimatedTurnaround = LocalizedText("3–6 Weeks", "٣ إلى ٦ أسابيع"),
            imageRes = R.drawable.img_digital_studio,
            iconKey = ServiceIconKey.WEB_EXPERIENCE
        ),
        ServiceItem(
            id = "creative_consulting",
            number = "09",
            title = LocalizedText("Creative Consulting & Media Solutions", "الاستشارات الإبداعية والحلول الإعلامية"),
            shortDescription = LocalizedText(
                "Strategic art direction, production workflow architecture, and brand narrative audits.",
                "توجيه فني استراتيجي، هيكلة مسارات الإنتاج، وتطوير السرد الإعلامي للعلامات."
            ),
            fullDescription = LocalizedText(
                "We advise leadership and creative teams on visual positioning, content systems, production pipelines, and integrating modern AI/media tools without diluting creative standards.",
                "نقدّم استشارات إبداعية واستراتيجية لفرق العمل والقيادات لتطوير الهوية الإعلامية، تحسين جودة الإنتاج، وتوظيف التقنيات الحديثة بفاعلية."
            ),
            deliverables = listOf(
                LocalizedText("Creative & Visual Positioning Audit", "مراجعة التموضع البصري والإبداعي"),
                LocalizedText("Production Pipeline & Tooling Roadmap", "خارطة طريق لمسار الإنتاج والأدوات"),
                LocalizedText("Campaign Creative Direction Deck", "ملف التوجيه الإبداعي للحملات"),
                LocalizedText("Executive Creative Advisory Sessions", "جلسات استشارية متخصصة")
            ),
            idealFor = LocalizedText("Growing Teams, Media Startups & Realignment Initiatives", "الفرق النامية، المشاريع الإعلامية، ومبادرات التطوير"),
            estimatedTurnaround = LocalizedText("Flexible / Advisory Sprint", "مرن / جلسات استشارية مركزة"),
            imageRes = R.drawable.img_hero_cinema,
            iconKey = ServiceIconKey.CREATIVE_CONSULTING
        )
    )

    // Clearly labeled placeholder projects only — zero invented clients, awards, or completed credentials.
    val portfolioItems: List<PortfolioItem> = listOf(
        PortfolioItem(
            id = "sample_obsidian_horizon",
            title = LocalizedText("Obsidian Horizon — Spec Film Concept", "أفق الأوبسيديان — نموذج فيلم تجريبي"),
            category = PortfolioCategory.VIDEO_FILM,
            formatTag = LocalizedText("4K Anamorphic Reel", "عرض سينمائي 4K"),
            shortDescription = LocalizedText(
                "Atmospheric sci-fi product reveal concept exploring low-key rim lighting and acoustic pacing.",
                "نموذج إخراجي لفيلم كشف منتج بإضاءة خافتة وإيقاع صوتي سينمائي."
            ),
            fullDescription = LocalizedText(
                "Sample Placeholder Concept: Demonstrates Zaxx Studio's approach to high-contrast shadow shaping, anamorphic lens texture, and precision editorial sound design for flagship product reveals.",
                "نموذج توضيحي: يستعرض أسلوب زاكس ستوديو في تشكيل الظلال عالية التباين، وملامس العدسات السينمائية، وتصميم الصوت الدقيق لإطلاقات المنتجات الرئيسية."
            ),
            clientField = LocalizedText("Sample Client Placeholder (Internal Spec)", "نموذج عميل توضيحي (عمل تجريبي داخلي)"),
            productionCredits = LocalizedText("Direction, Edit & Grade: Zaxx Studio Placeholder Template", "الإخراج والمونتاج والألوان: قالب زاكس ستوديو التوضيحي"),
            durationLabel = "01:15",
            imageRes = R.drawable.img_hero_cinema,
            isSamplePlaceholder = true,
            featured = true
        ),
        PortfolioItem(
            id = "sample_prism_kinetic",
            title = LocalizedText("Prism Kinetic — Broadcast Motion Package", "موشور الحركة — حزمة بث وموشن"),
            category = PortfolioCategory.MOTION_3D,
            formatTag = LocalizedText("3D Glass & Typography", "ثري دي وتيبوغرافيا"),
            shortDescription = LocalizedText(
                "Modular 3D refraction idents and kinetic lower-thirds built for modern digital broadcasts.",
                "هوية بصرية متحركة ثلاثية الأبعاد وعناصر بث رقمي حديثة."
            ),
            fullDescription = LocalizedText(
                "Sample Placeholder Concept: Illustrates procedural glass shaders, restrained electric-blue light sweeps, and crisp bilingual motion typography rules.",
                "نموذج توضيحي: يعرض خامات الزجاج ثلاثية الأبعاد، وتموجات الضوء الأزرق الهادئ، وقواعد التحريك النصي الثنائي اللغة."
            ),
            clientField = LocalizedText("Sample Client Placeholder (Broadcast Concept)", "نموذج عميل توضيحي (مفهوم بث رقمي)"),
            productionCredits = LocalizedText("Motion Direction & 3D Lookdev: Zaxx Studio Placeholder Template", "إخراج الحركة والتصميم ثلاثي الأبعاد: قالب زاكس ستوديو التوضيحي"),
            durationLabel = "00:48",
            imageRes = R.drawable.img_motion_abstract,
            isSamplePlaceholder = true,
            featured = true
        ),
        PortfolioItem(
            id = "sample_aether_generative",
            title = LocalizedText("Aether Worlds — AI Lookbook Study", "عوالم الأثير — دراسة بصرية بالذكاء الاصطناعي"),
            category = PortfolioCategory.AI_VISUALS,
            formatTag = LocalizedText("Hybrid AI + Compositing", "توليد ذكي + دمج بصري"),
            shortDescription = LocalizedText(
                "Curated generative visual study blending architectural minimalism with volumetric light.",
                "دراسة بصرية توليدية تمزج البساطة المعمارية مع الإضاءة الحجمية."
            ),
            fullDescription = LocalizedText(
                "Sample Placeholder Concept: Showcases how Zaxx Studio directs generative AI frames into cohesive moodboards, pre-visualization reels, and retouched campaign stills.",
                "نموذج توضيحي: يوضح كيفية توجيه زاكس ستوديو للصور التوليدية وتحويلها إلى لوحات مفاهيم متسقة ومشاهد تمهيدية متقنة."
            ),
            clientField = LocalizedText("Sample Client Placeholder (R&D Showcase)", "نموذج عميل توضيحي (دراسة بحث وتطوير)"),
            productionCredits = LocalizedText("AI Art Direction & Comp: Zaxx Studio Placeholder Template", "التوجيه الفني الذكي والدمج: قالب زاكس ستوديو التوضيحي"),
            durationLabel = "00:35",
            imageRes = R.drawable.img_motion_abstract,
            isSamplePlaceholder = true,
            featured = false
        ),
        PortfolioItem(
            id = "sample_monolith_suite",
            title = LocalizedText("Monolith Studio — Digital Flagship UI", "مونوليث — واجهة تجربة رقمية"),
            category = PortfolioCategory.BRAND_WEB,
            formatTag = LocalizedText("Identity & Web Experience", "هوية وتجربة ويب"),
            shortDescription = LocalizedText(
                "Dark-mode editorial web interface paired with a minimal geometric brand system.",
                "واجهة ويب تحريرية داكنة مقترنة بنظام هوية هندسية بسيطة."
            ),
            fullDescription = LocalizedText(
                "Sample Placeholder Concept: Highlights responsive grid discipline, bilingual LTR/RTL typography pairing, and subtle glassmorphism surfaces designed for creative brands.",
                "نموذج توضيحي: يبرز انضباط الشبكة التفاعلية، وتناسق الخطوط العربية والإنجليزية، وأسطح الزجاج الهادئة للعلامات الإبداعية."
            ),
            clientField = LocalizedText("Sample Client Placeholder (Digital Concept)", "نموذج عميل توضيحي (مفهوم رقمي)"),
            productionCredits = LocalizedText("Brand System & UI/UX: Zaxx Studio Placeholder Template", "نظام الهوية وتجربة المستخدم: قالب زاكس ستوديو التوضيحي"),
            durationLabel = "01:02",
            imageRes = R.drawable.img_digital_studio,
            isSamplePlaceholder = true,
            featured = true
        ),
        PortfolioItem(
            id = "sample_pulse_campaign",
            title = LocalizedText("Midnight Pulse — Social Launch Suite", "نبض منتصف الليل — حزمة إطلاق ترويجية"),
            category = PortfolioCategory.SOCIAL_ADS,
            formatTag = LocalizedText("9:16 Vertical & 16:9 Spot", "مقاطع عمودية وإعلان رئيسي"),
            shortDescription = LocalizedText(
                "Multi-format promotional campaign template built for high retention on mobile feeds.",
                "قالب حملة ترويجية متعددة المقاسات مصممة لجذب الانتباه على الهواتف."
            ),
            fullDescription = LocalizedText(
                "Sample Placeholder Concept: Demonstrates hook-first vertical editing, bold rhythm transitions, and unified color grading across commercial and social cutdowns.",
                "نموذج توضيحي: يعرض المونتاج العمودي السريع، والانتقالات الإيقاعية الدقيقة، وتوحيد الألوان عبر الإعلانات والمنصات."
            ),
            clientField = LocalizedText("Sample Client Placeholder (Campaign Template)", "نموذج عميل توضيحي (قالب حملة)"),
            productionCredits = LocalizedText("Campaign Edit & Sound: Zaxx Studio Placeholder Template", "مونتاج الحملة والصوت: قالب زاكس ستوديو التوضيحي"),
            durationLabel = "00:30",
            imageRes = R.drawable.img_production_set,
            isSamplePlaceholder = true,
            featured = false
        )
    )

    val aboutPillars: List<AboutPillar> = listOf(
        AboutPillar(
            id = "intro",
            title = LocalizedText("Studio Introduction", "مقدمة عن الاستوديو"),
            body = LocalizedText(
                "Zaxx Studio is a modern multimedia solutions and creative production studio built for brands, creators, and organizations seeking cinematic craft with digital agility.",
                "زاكس ستوديو هو استوديو حديث للحلول الإعلامية والإنتاج الإبداعي، تأسس لتمكين العلامات التجارية والمؤسسات والمبدعين من تقديم أعمال تجمع بين الحرفية السينمائية والمرونة الرقمية."
            )
        ),
        AboutPillar(
            id = "philosophy",
            title = LocalizedText("Creative Philosophy", "فلسفتنا الإبداعية"),
            body = LocalizedText(
                "We believe restraint creates power. Instead of visual noise or generic templates, we sculpt light, pacing, typography, and silence so every frame earns attention.",
                "نؤمن بأن الرصانة والتركيز يصنعان القوة. بدلاً من الضجيج البصري أو القوالب المكررة، نصيغ الإضاءة والإيقاع والخطوط بدقة لتستحق كل لقطة اهتمام المشاهد."
            )
        ),
        AboutPillar(
            id = "storytelling",
            title = LocalizedText("Approach to Storytelling", "منهجنا في السرد البصري"),
            body = LocalizedText(
                "Every deliverable—whether a 15-second launch cut, a motion identity, or an interactive platform—follows a clear emotional arc rooted in audience clarity and brand truth.",
                "كل عمل ننتجه—سواء كان إعلاناً قصيراً أو هوية متحركة أو منصة رقمية—يبنى على قوس سردي واضح يخدم رسالة العلامة ويصل للجمهور بصدق."
            )
        ),
        AboutPillar(
            id = "quality",
            title = LocalizedText("Quality & Innovation", "التزامنا بالجودة والابتكار"),
            body = LocalizedText(
                "We pair time-tested cinematography and editorial discipline with modern AI-assisted workflows and responsive digital engineering to deliver repeatable excellence.",
                "نجمع بين أصول التصوير والمونتاج المتقن ومسارات الابتكار الحديثة المدعومة بالذكاء الاصطناعي والهندسة الرقمية لتحقيق جودة ثابتة ومتميزة."
            )
        )
    )

    val processSteps: List<ProcessStep> = listOf(
        ProcessStep(
            stepNumber = 1,
            code = "01",
            title = LocalizedText("Discovery & Creative Brief", "الاستكشاف والملخص الإبداعي"),
            summary = LocalizedText(
                "Aligning on vision, objectives, target audience, and success metrics.",
                "فهم الرؤية والأهداف والجمهور المستهدف ومعايير النجاح."
            ),
            details = LocalizedText(
                "We audit your brand context, gather visual references, define scope boundaries, and establish the core narrative direction before production begins.",
                "ندرس هوية العلامة وسياقها، ونجمع المراجع البصرية، ونحدد نطاق المشروع والرسالة الجوهرية قبل بدء التنفيذ."
            ),
            deliverables = listOf(
                LocalizedText("Creative Brief Alignment", "اعتماد الملخص الإبداعي"),
                LocalizedText("Audience & Channel Scope", "تحديد الجمهور وقنوات العرض"),
                LocalizedText("Production Milestone Plan", "خطة مراحل الإنتاج")
            )
        ),
        ProcessStep(
            stepNumber = 2,
            code = "02",
            title = LocalizedText("Concept Development", "تطوير المفهوم الإبداعي"),
            summary = LocalizedText(
                "Shaping treatments, visual moodboards, scripts, and motion direction.",
                "صياغة المعالجة الفنية، لوحات الإلهام، النصوص، وتوجه الحركة."
            ),
            details = LocalizedText(
                "Our directors translate strategy into tangible creative concepts—pairing mood frames, typography directions, and narrative beats for clear approval.",
                "يحوّل المخرجون الاستراتيجية إلى أفكار بصرية ملموسة عبر لوحات مزاجية واتجاهات تصميمية وسيناريو واضح للمراجعة."
            ),
            deliverables = listOf(
                LocalizedText("Director Treatment & Moodboard", "المعالجة الإخراجية ولوحة الإلهام"),
                LocalizedText("Script / Storyboard Outline", "النص والستوري بورد الأولي"),
                LocalizedText("Visual Look & Tone Direction", "تحديد الهوية اللونية والأسلوبية")
            )
        ),
        ProcessStep(
            stepNumber = 3,
            code = "03",
            title = LocalizedText("Planning & Production", "التخطيط والإنتاج الفعلي"),
            summary = LocalizedText(
                "Coordinating schedules, cinema capture, AI lookdev, or design architecture.",
                "تنظيم الجداول، التصوير السينمائي، التوليد البصري، أو بناء التصميم."
            ),
            details = LocalizedText(
                "With locked concepts, we execute principal photography, bespoke asset generation, or UI/brand system architecture with precision scheduling.",
                "بعد اعتماد المفهوم، ننفذ التصوير الميداني أو بناء الأصول ثلاثية الأبعاد والرقمية وفق جدول إنتاج دقيق."
            ),
            deliverables = listOf(
                LocalizedText("Production Schedule & Shot List", "جدول الإنتاج وقائمة اللقطات"),
                LocalizedText("Principal Capture / Asset Creation", "التصوير أو إنشاء الأصول البصرية"),
                LocalizedText("Organized Dailies & Raw Backups", "أرشفة وحفظ اللقطات والملفات الخام")
            )
        ),
        ProcessStep(
            stepNumber = 4,
            code = "04",
            title = LocalizedText("Editing & Creative Execution", "المونتاج والتنفيذ الإبداعي"),
            summary = LocalizedText(
                "Assembly, motion animation, color grading, sound design, and polish.",
                "التجميع، التحريك، تصحيح الألوان، تصميم الصوت، والصقل الفني."
            ),
            details = LocalizedText(
                "Everything comes together in post-production and digital assembly—balancing pacing, transitions, acoustic depth, and visual hierarchy.",
                "تتجمع كل العناصر في مرحلة ما بعد الإنتاج لموازنة الإيقاع والانتقالات والعمق الصوتي والتفاصيل البصرية."
            ),
            deliverables = listOf(
                LocalizedText("Editorial Cut & Motion Integration", "المونتاج ودمج الرسوم المتحركة"),
                LocalizedText("Color Pipeline & Sound Mix", "تدريج الألوان ومكساج الصوت"),
                LocalizedText("Interactive / UI Refinement", "ضبط التفاعل والواجهات الرقمية")
            )
        ),
        ProcessStep(
            stepNumber = 5,
            code = "05",
            title = LocalizedText("Review & Refinement", "المراجعة والتنقيح"),
            summary = LocalizedText(
                "Structured feedback rounds ensuring every detail meets studio standards.",
                "جولات مراجعة منظمة لضمان مطابقة كل تفصيل لمعايير الجودة."
            ),
            details = LocalizedText(
                "We present clean review builds with timecoded checkpoints so stakeholders can give focused notes and approve refinements smoothly.",
                "نشارك نسخ مراجعة واضحة بمؤشرات زمنية لتسهيل تقديم الملاحظات واعتماد التحسينات بسلاسة."
            ),
            deliverables = listOf(
                LocalizedText("Timecoded Review Builds", "نسخ مراجعة محددة بالتوقيت"),
                LocalizedText("Fine Cut & Detail Revisions", "التعديلات الدقيقة والتنقيح"),
                LocalizedText("Localization & Quality Check", "فحص الجودة والتدقيق اللغوي")
            )
        ),
        ProcessStep(
            stepNumber = 6,
            code = "06",
            title = LocalizedText("Final Delivery", "التسليم النهائي"),
            summary = LocalizedText(
                "Multi-format masters, source packages, and launch-ready documentation.",
                "تسليم النسخ الرئيسية متعددة الصيغ، حزم الأصول، وملفات الإطلاق."
            ),
            details = LocalizedText(
                "We export platform-optimized masters across 16:9, 9:16, 1:1, or web-ready bundles, accompanied by clean organization for future use.",
                "نسلّم الملفات النهائية مهيأة لجميع المقاسات والمنصات مع تنظيم واضح يسهل استخدامه وأرشفته مستقبلاً."
            ),
            deliverables = listOf(
                LocalizedText("Master 4K & Multi-Ratio Exports", "نسخ رئيسية 4K ومقاسات متعددة"),
                LocalizedText("Organized Delivery Archive", "أرشيف تسليم منظم"),
                LocalizedText("Handoff & Usage Notes", "إرشادات التسليم والاستخدام")
            )
        )
    )

    val projectTypeOptions: List<SelectableOption> = listOf(
        SelectableOption("brand_film", LocalizedText("Brand Film / Documentary", "فيلم علامة تجارية / وثائقي")),
        SelectableOption("commercial_campaign", LocalizedText("Commercial / Ad Campaign", "حملة إعلانية وترويجية")),
        SelectableOption("motion_package", LocalizedText("Motion Graphics / 3D Package", "حزمة موشن جرافيك / ثري دي")),
        SelectableOption("ai_concept", LocalizedText("AI Visuals & Concept Study", "مرئيات بالذكاء الاصطناعي")),
        SelectableOption("identity_system", LocalizedText("Visual Identity & Design", "هوية بصرية وتصميم جرافيكي")),
        SelectableOption("digital_platform", LocalizedText("Website / Digital Experience", "موقع إلكتروني / تجربة رقمية")),
        SelectableOption("social_retainer", LocalizedText("Social Content Retainer", "محتوى منصات التواصل")),
        SelectableOption("custom_consulting", LocalizedText("Creative Consulting / Custom", "استشارة إبداعية / مشروع مخصص"))
    )

    val budgetTiers: List<SelectableOption> = listOf(
        SelectableOption("under_2500", LocalizedText("Under $2,500", "أقل من ٢,٥٠٠ دولار")),
        SelectableOption("2500_7500", LocalizedText("$2,500 – $7,500", "٢,٥٠٠ – ٧,٥٠٠ دولار")),
        SelectableOption("7500_15000", LocalizedText("$7,500 – $15,000", "٧,٥٠٠ – ١٥,٠٠٠ دولار")),
        SelectableOption("15000_plus", LocalizedText("$15,000+", "أكثر من ١٥,٠٠٠ دولار")),
        SelectableOption("tbd", LocalizedText("To Be Discussed", "يتم تحديدها لاحقاً"))
    )

    val deadlinePresets: List<LocalizedText> = listOf(
        LocalizedText("2–3 Weeks", "٢–٣ أسابيع"),
        LocalizedText("1–2 Months", "شهر إلى شهرين"),
        LocalizedText("Flexible Timeline", "جدول زمني مرن")
    )
}
