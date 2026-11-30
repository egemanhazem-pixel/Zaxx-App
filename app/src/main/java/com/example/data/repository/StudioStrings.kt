package com.example.data.repository

import com.example.data.model.LocalizedText

object StudioStrings {
    val brandName = LocalizedText("Zaxx Studio", "زاكس ستوديو")
    val brandTagline = LocalizedText(
        "Your Vision. Our Creative Universe.",
        "رؤيتك. عالمنا الإبداعي."
    )
    val studioDescriptor = LocalizedText(
        "Multimedia Solutions & Creative Production Studio",
        "استوديو حلول الوسائط المتعددة والإنتاج الإبداعي"
    )

    // Navigation
    val navHome = LocalizedText("Home", "الرئيسية")
    val navServices = LocalizedText("Services", "الخدمات")
    val navPortfolio = LocalizedText("Portfolio", "الأعمال")
    val navAbout = LocalizedText("About", "عن الاستوديو")
    val navContact = LocalizedText("Contact", "تواصل معنا")
    val startAProject = LocalizedText("Start a Project", "ابدأ مشروعك")
    val languageToggleToAr = LocalizedText("عربي", "عربي")
    val languageToggleToEn = LocalizedText("EN", "EN")

    // Hero
    val heroBadge = LocalizedText("CREATIVE PRODUCTION STUDIO", "استوديو إنتاج إبداعي")
    val heroHeadline = LocalizedText(
        "We Turn Ideas Into Visual Experiences.",
        "نحوّل الأفكار إلى تجارب بصرية."
    )
    val heroSubtitle = LocalizedText(
        "Zaxx Studio blends cinematic storytelling, motion design, AI-assisted visual craft, and modern digital experiences to help ambitious brands stand out with precision.",
        "يمزج زاكس ستوديو بين السرد السينمائي، وتصميم الحركة، والابتكار البصري المدعوم بالذكاء الاصطناعي، والتجارب الرقمية الحديثة ليصنع للعلامات الطموحة حضوراً استثنائياً."
    )
    val primaryCta = LocalizedText("Explore Our Services", "استكشف خدماتنا")
    val secondaryCta = LocalizedText("Start Your Project", "ابدأ مشروعك الآن")

    // Home sections
    val featuredServicesKicker = LocalizedText("CAPABILITIES", "القدرات الإبداعية")
    val featuredServicesTitle = LocalizedText("Featured Services", "الخدمات المميزة")
    val featuredServicesSubtitle = LocalizedText(
        "Nine specialized disciplines built for high-impact visual communication.",
        "تسعة تخصصات إبداعية متكاملة مصممة لصناعة أثر بصري عميق."
    )
    val viewAllServices = LocalizedText("View All 9 Services", "عرض جميع الخدمات (٩)")

    val selectedWorkKicker = LocalizedText("SHOWREEL CONCEPTS", "نماذج العرض")
    val selectedWorkTitle = LocalizedText("Selected Portfolio Concepts", "نماذج مختارة من الأعمال")
    val selectedWorkSubtitle = LocalizedText(
        "Clearly labeled sample placeholder concepts demonstrating studio formats and visual direction.",
        "نماذج توضيحية مصنفة بوضوح لاستعراض صيغ الإنتاج والتوجه البصري للاستوديو."
    )
    val explorePortfolio = LocalizedText("Explore Portfolio", "استعراض معرض الأعمال")

    val studioIntroKicker = LocalizedText("THE STUDIO", "عن الاستوديو")
    val studioIntroTitle = LocalizedText("Crafted Where Cinema Meets Strategy", "حيث تلتقي السينما بالاستراتيجية")
    val studioIntroBody = LocalizedText(
        "Built on visual discipline and modern production workflows, Zaxx Studio partners with founders, brands, and creative teams to direct, design, and deliver media that resonates.",
        "يرتكز زاكس ستوديو على الدقة البصرية ومسارات الإنتاج الحديثة، ليكون شريكاً إبداعياً للمؤسسين والعلامات التجارية في الإخراج والتصميم وتقديم محتوى يترك أثراً."
    )
    val discoverStudioAndProcess = LocalizedText("About & Our Process", "عن الاستوديو وآلية العمل")

    val finalCtaKicker = LocalizedText("COLLABORATE", "تعاون معنا")
    val finalCtaTitle = LocalizedText(
        "Ready to Shape Your Next Visual Story?",
        "هل أنت مستعد لصناعة قصتك البصرية القادمة؟"
    )
    val finalCtaBody = LocalizedText(
        "Share your creative direction, timeline, and scope using our structured project brief.",
        "شاركنا رؤيتك الإبداعية والجدول الزمني ونطاق المشروع عبر نموذج طلب المشروع المنظم."
    )

    // Services screen
    val servicesPageKicker = LocalizedText("STUDIO SERVICES", "خدمات الاستوديو")
    val servicesPageTitle = LocalizedText("Multimedia Solutions", "حلول الوسائط المتعددة")
    val servicesPageSubtitle = LocalizedText(
        "Select any service to inspect deliverables, turnaround, and creative scope.",
        "اختر أي خدمة للاطلاع على المخرجات والمدة التقديرية ونطاق العمل الإبداعي."
    )
    val learnMore = LocalizedText("Learn More", "اعرف المزيد")
    val requestThisService = LocalizedText("Request This Service", "اطلب هذه الخدمة")
    val keyDeliverables = LocalizedText("Key Deliverables", "المخرجات الرئيسية")
    val idealForLabel = LocalizedText("Ideal For", "مناسب لـ")
    val turnaroundLabel = LocalizedText("Typical Timeline", "المدة التقديرية")
    val close = LocalizedText("Close", "إغلاق")

    // Portfolio screen
    val portfolioPageKicker = LocalizedText("PORTFOLIO GALLERY", "معرض الأعمال")
    val portfolioPageTitle = LocalizedText("Creative Showcase", "العرض الإبداعي")
    val portfolioPageSubtitle = LocalizedText(
        "Sample project placeholders prepared for live studio reels and client case studies.",
        "مشاريع نماذج أولية توضيحية مهيأة للربط مع أعمال الاستوديو ودراسات الحالة الفعلية."
    )
    val samplePlaceholderBadge = LocalizedText("SAMPLE PLACEHOLDER", "نموذج توضيحي")
    val emptyPortfolioTitle = LocalizedText("No matching concepts", "لا توجد نماذج مطابقة")
    val emptyPortfolioBody = LocalizedText(
        "Try selecting another category filter to view available studio concepts.",
        "جرّب اختيار تصنيف آخر لاستعراض النماذج الإبداعية المتاحة."
    )
    val resetFilter = LocalizedText("Show All", "عرض الكل")
    val previewPlaceholderTitle = LocalizedText("Video Preview Placeholder", "معاينة فيديو توضيحية")
    val previewPlaceholderHint = LocalizedText(
        "Interactive storyboard preview player — connect CMS media URL when live assets are ready.",
        "مشغل معاينة تفاعلي — سيتم ربط رابط الفيديو الفعلي عند إضافة ملفات الوسائط."
    )
    val clientLabel = LocalizedText("Client", "العميل")
    val creditsLabel = LocalizedText("Production Credits", "فريق الإنتاج")
    val requestSimilarProject = LocalizedText("Request Similar Project", "اطلب مشروعاً مشابهاً")

    // About & Process
    val aboutPageKicker = LocalizedText("WHO WE ARE", "من نحن")
    val aboutPageTitle = LocalizedText("About Zaxx Studio", "عن زاكس ستوديو")
    val aboutSynthesisTitle = LocalizedText(
        "Creativity, Technology & Cinematic Storytelling",
        "الإبداع، التكنولوجيا، والسرد السينمائي"
    )
    val aboutSynthesisBody = LocalizedText(
        "Every project begins with narrative intent. We pair director-level framing, disciplined motion, and emerging AI visual tools with clean engineering so technology amplifies emotion rather than replacing it.",
        "يبدأ كل مشروع بهدف سردي واضح. نجمع بين الإخراج البصري المتقن، والحركة المدروسة، وأدوات الذكاء الاصطناعي الحديثة لنصنع تجربة تضع الشعور الإنساني والجودة في المقدمة."
    )
    val processKicker = LocalizedText("PRODUCTION WORKFLOW", "منهجية الإنتاج")
    val processTitle = LocalizedText("Our 6-Step Process", "مسار العمل في ٦ مراحل")
    val processSubtitle = LocalizedText(
        "Tap any stage to inspect deliverables and how we collaborate from brief to delivery.",
        "اضغط على أي مرحلة لاستعراض المخرجات وآلية التعاون من الفكرة حتى التسليم."
    )
    val stageDeliverables = LocalizedText("Stage Focus & Outputs", "مخرجات هذه المرحلة")

    // Contact & Project Inquiry
    val contactPageKicker = LocalizedText("PROJECT INQUIRY", "طلب مشروع")
    val contactPageTitle = LocalizedText("Start Your Project", "ابدأ مشروعك")
    val contactPageSubtitle = LocalizedText(
        "Complete the creative brief below to structure your project requirements.",
        "أكمل نموذج طلب المشروع أدناه لتوثيق متطلباتك الإبداعية بدقة."
    )
    val studioChannelsNoticeTitle = LocalizedText("Studio Contact & Endpoint Status", "حالة قنوات التواصل والربط")
    val studioChannelsNoticeBody = LocalizedText(
        "Direct studio phone, address, social links, and live submission endpoint are left unconfigured until connected to your CMS/backend. Submitting below validates and prepares a structured project brief locally without pretending it was sent to a server.",
        "بيانات الهاتف والعنوان وحسابات التواصل ونقطة الإرسال المباشر غير مفعلة حتى يتم ربطها بالخادم الخاص بك. عند الإرسال أدناه يتم التحقق من النموذج وتجهيز ملخص مشروع منظم محلياً دون ادعاء إرساله لخادم غير متصل."
    )

    // Form fields
    val requiredLegend = LocalizedText("* Required field", "* حقل مطلوب")
    val fullNameLabel = LocalizedText("Full Name *", "الاسم الكامل *")
    val fullNameHint = LocalizedText("Enter your full name", "أدخل اسمك الكامل")
    val emailLabel = LocalizedText("Email Address *", "البريد الإلكتروني *")
    val emailHint = LocalizedText("name@company.com", "name@company.com")
    val phoneLabel = LocalizedText("Phone Number (Optional)", "رقم الهاتف (اختياري)")
    val phoneHint = LocalizedText("+00 000 000 0000", "+00 000 000 0000")
    val companyLabel = LocalizedText("Company / Brand Name (Optional)", "اسم الشركة أو العلامة (اختياري)")
    val companyHint = LocalizedText("Studio, brand, or organization", "اسم الشركة أو الجهة")
    val serviceRequiredLabel = LocalizedText("Service Required *", "الخدمة المطلوبة *")
    val serviceSelectHint = LocalizedText("Select a Zaxx Studio service", "اختر إحدى خدمات زاكس ستوديو")
    val projectTypeLabel = LocalizedText("Project Type *", "نوع المشروع *")
    val projectDescriptionLabel = LocalizedText("Project Description *", "وصف المشروع *")
    val projectDescriptionHint = LocalizedText(
        "Describe your vision, goals, target audience, and key visual references...",
        "اشرح رؤيتك وأهدافك والجمهور المستهدف وأي تفاصيل بصرية..."
    )
    val budgetLabel = LocalizedText("Estimated Budget *", "الميزانية التقديرية *")
    val deadlineLabel = LocalizedText("Desired Deadline (Optional)", "الموعد المستهدف (اختياري)")
    val deadlineHint = LocalizedText("e.g., 4 weeks, Q2 launch, or flexible", "مثال: ٤ أسابيع، الربع القادم، أو مرن")
    val referenceLinksLabel = LocalizedText("Reference Links (Optional)", "روابط مرجعية (اختياري)")
    val referenceLinksHint = LocalizedText("Paste moodboard, video, or website URLs", "أضف روابط لأعمال مرجعية أو مواقع")
    val additionalNotesLabel = LocalizedText("Additional Notes (Optional)", "ملاحظات إضافية (اختياري)")
    val additionalNotesHint = LocalizedText("Any special format, language, or delivery notes", "أي ملاحظات حول الصيغ أو اللغة أو التسليم")

    val submitBriefButton = LocalizedText("Validate & Prepare Brief", "تجهيز والتحقق من الطلب")
    val preparingButton = LocalizedText("Preparing Brief...", "جاري تجهيز الطلب...")
    val clearFormButton = LocalizedText("Clear Form", "مسح النموذج")

    // Validation messages
    val errNameRequired = LocalizedText("Please enter your full name.", "يرجى إدخال الاسم الكامل.")
    val errEmailInvalid = LocalizedText("Please enter a valid email address.", "يرجى إدخال بريد إلكتروني صحيح.")
    val errServiceRequired = LocalizedText("Please select a primary service.", "يرجى اختيار الخدمة المطلوبة.")
    val errProjectTypeRequired = LocalizedText("Please select a project type.", "يرجى اختيار نوع المشروع.")
    val errDescriptionShort = LocalizedText(
        "Please provide at least 20 characters describing your project.",
        "يرجى كتابة وصف لا يقل عن ٢٠ حرفاً للمشروع."
    )
    val errBudgetRequired = LocalizedText("Please choose an estimated budget range.", "يرجى اختيار نطاق الميزانية التقديرية.")

    // Honest confirmation
    val confirmationTitle = LocalizedText(
        "Project Brief Prepared Locally",
        "تم تجهيز ملخص المشروع محلياً"
    )
    val confirmationBadge = LocalizedText(
        "BACKEND ENDPOINT NOT CONNECTED",
        "نقطة الربط بالخادم غير متصلة حالياً"
    )
    val confirmationBody = LocalizedText(
        "Your project details passed validation and have been compiled into a structured brief ready for future backend or email API integration. Because no live studio endpoint is connected yet, this brief has NOT been transmitted to Zaxx Studio.",
        "تم التحقق من كافة الحقول وتنسيق طلبك في ملخص منظم جاهز للربط المستقبلي مع الخادم أو خدمة البريد. نظراً لعدم ربط خادم إرسال فعلي حالياً، لم يتم إرسال الطلب إلى زاكس ستوديو بعد."
    )
    val copyBriefAction = LocalizedText("Copy Structured Brief", "نسخ ملخص المشروع")
    val copiedSnackbar = LocalizedText("Project brief copied to clipboard.", "تم نسخ ملخص المشروع إلى الحافظة.")
    val editOrNewBrief = LocalizedText("Edit or Prepare Another Brief", "تعديل أو إنشاء طلب جديد")
    val briefReferenceLabel = LocalizedText("Local Reference", "المرجع المحلي")

    // Background Music
    val musicOnDesc = LocalizedText("Ambient music on — tap to mute", "الموسيقى الخلفية قيد التشغيل — اضغط للكتم")
    val musicOffDesc = LocalizedText("Ambient music muted — tap to play", "الموسيقى الخلفية مكتومة — اضغط للتشغيل")

    // Gemini Creative Director
    val aiDirectorTitle = LocalizedText("Gemini Creative Director", "المخرج الإبداعي الذكي (Gemini)")
    val aiDirectorKicker = LocalizedText("POWERED BY GEMINI AI", "مدعوم بذكاء Gemini")
    val aiDirectorSubtitle = LocalizedText(
        "Describe a rough idea or product and stream a cinematic treatment, visual direction, and audio mood in seconds.",
        "اكتب فكرتك الأولية أو منتجك ليقوم المخرج الذكي بصياغة معالجة إبداعية، وتوجيه بصري، وهوية صوتية خلال ثوانٍ."
    )
    val aiPromptLabel = LocalizedText("Your Creative Idea *", "فكرتك الإبداعية *")
    val aiPromptHint = LocalizedText(
        "e.g., A 45-second dark luxury reveal film for a matte-black smartwatch...",
        "مثال: فيلم إعلاني فاخر لمدة ٤٥ ثانية لإطلاق ساعة ذكية سوداء بإضاءة سينمائية..."
    )
    val aiServiceFocusLabel = LocalizedText("Focus Discipline", "التخصص المستهدف")
    val aiGenerateTreatment = LocalizedText("Generate Treatment", "توليد المعالجة الإبداعية")
    val aiGenerating = LocalizedText("Directing Concept...", "جاري صياغة الرؤية...")
    val aiApplyToBrief = LocalizedText("Use Brief in Project Inquiry", "اعتماد الملخص في طلب المشروع")
    val aiOpenFromHome = LocalizedText("Try Gemini Creative Director", "جرّب المخرج الإبداعي الذكي")
    val aiPolishInContact = LocalizedText("Draft Brief with Gemini AI", "صياغة الوصف بالذكاء الاصطناعي")
    val aiErrEmptyIdea = LocalizedText("Enter a brief idea or concept prompt first.", "يرجى كتابة فكرة أو وصف مبدئي أولاً.")
    val aiTimeoutError = LocalizedText(
        "Gemini request timed out after 60 seconds. Please try again.",
        "انتهت مهلة الاتصال بـ Gemini بعد ٦٠ ثانية. يرجى المحاولة مرة أخرى."
    )
}
