package com.abapp.applyflow.data

import com.abapp.applyflow.model.ClipboardItem
import com.abapp.applyflow.model.EmailTemplate


object StaticData {


    fun sampleClipboardItems(): List<ClipboardItem> = listOf(
        ClipboardItem("0", "Clipboard", "Click to see data", "", true ),
        ClipboardItem("1", "Name", "Amit", "", true),
        ClipboardItem("2", "Full Name", "Amit Bodaliya", "", true),
        ClipboardItem("3", "Mail", "amitbodaliyadev@gmail.com", "", true),
        ClipboardItem("4", "Phone No", "+91 8570983776", "", true),
        ClipboardItem("5", "Portfolio", "https://www.amitbodaliya.com", "https://www.amitbodaliya.com/favicon.ico", true),
        ClipboardItem("6", "LinkedIn", "https://www.linkedin.com/in/amitbodaliya/", "https://static.licdn.com/aero-v1/sc/h/8s162nmbcnfkg7a0k8nq9wwqo", true),
        ClipboardItem("7", "PlayStore", "https://play.google.com/store/apps/dev?id=8441030182648980706&hl=en_IN", "", true),
        ClipboardItem("8", "GitHub", "https://github.com/AmitBodaliya/", "https://github.githubassets.com/favicons/favicon.png", false),
        ClipboardItem("9", "LeetCode", "https://leetcode.com/u/amitbodaliya/", "", false),
        ClipboardItem("9", "StackOver Flow", "https://stackoverflow.com/users/15203550/amit-bodaliya/", "https://stackoverflow.com/Content/Sites/stackoverflow/Img/apple-touch-icon.png?v=c78bd457575a", false),
        ClipboardItem("10", "LinkedIn Message 1", "Interested\nPortfolio: amitbodaliya.com", "", false),
        ClipboardItem("11", "LinkedIn Message 2", "I’m Amit Bodaliya — an Android developer skilled in Java, Kotlin, and KMP. I’ve built and published several scalable apps on the Play Store under my developer ID, spanning IoT, admin, and customization domains. With MERN experience, I handle backend integrations and end-to-end app solutions, and I’ve solved 300+ LeetCode problems to strengthen my problem-solving skills.\n" +
                "\n" +
                "I’m currently exploring Android / KMP opportunities. If your company or someone in your network is hiring, could you please refer me or connect me with the right person?\n" +
                "\n" +
                "Portfolio – amitbodaliya.com\n" +
                "Resume: https://drive.google.com/file/d/1YTUbhazKAKBjO9LkkhnH7hTmjzgKW-we/view\n" +
                "\n" +
                "Thanks a lot for your time and help!\n" +
                "– Amit Bodaliya", "", false),
        ClipboardItem("12", "LinkedIn Message 3", "Appreciate your help — I’ll be waiting for your update.", "", false),
    )



    fun sampleEmailTemplates() = listOf(
        EmailTemplate(
            id = 1,
            title = "Android Developer",
            subject = "Application for Android Developer",
            body = "This is the body"
        ),
        EmailTemplate(
            id = 2,
            title = "Software Engineer",
            subject = "Application for Software Engineer",
            body = "this is the body"
        )
    )





}