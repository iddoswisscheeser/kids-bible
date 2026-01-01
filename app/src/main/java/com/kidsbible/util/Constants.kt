package com.kidsbible.util

object Constants {
    const val PREF_NAME = "kids_bible_prefs"
    const val PREF_LAST_BOOK = "last_book_number"
    const val PREF_LAST_CHAPTER = "last_chapter"
    const val PREF_LAST_VERSE = "last_verse"
    const val PREF_FONT_SIZE = "font_size"
    
    const val FONT_SIZE_SMALL = "small"
    const val FONT_SIZE_MEDIUM = "medium"
    const val FONT_SIZE_LARGE = "large"
    
    val BOOK_MAP = mapOf(
        1 to BookInfo("01", "Gn", "창", "Genesis", "창세기", 50),
        2 to BookInfo("02", "Ex", "출", "Exodus", "출애굽기", 40),
        3 to BookInfo("03", "Lv", "레", "Leviticus", "레위기", 27),
        4 to BookInfo("04", "Nm", "민", "Numbers", "민수기", 36),
        5 to BookInfo("05", "Dt", "신", "Deuteronomy", "신명기", 34),
        6 to BookInfo("06", "Jos", "수", "Joshua", "여호수아", 24),
        7 to BookInfo("07", "Jdg", "삿", "Judges", "사사기", 21),
        8 to BookInfo("08", "Ru", "룻", "Ruth", "룻기", 4),
        9 to BookInfo("09", "1Sm", "삼상", "1 Samuel", "사무엘상", 31),
        10 to BookInfo("10", "2Sm", "삼하", "2 Samuel", "사무엘하", 24),
        11 to BookInfo("11", "1Kg", "왕상", "1 Kings", "열왕기상", 22),
        12 to BookInfo("12", "2Kg", "왕하", "2 Kings", "열왕기하", 25),
        13 to BookInfo("13", "1Ch", "대상", "1 Chronicles", "역대상", 29),
        14 to BookInfo("14", "2Ch", "대하", "2 Chronicles", "역대하", 36),
        15 to BookInfo("15", "Ezr", "스", "Ezra", "에스라", 10),
        16 to BookInfo("16", "Neh", "느", "Nehemiah", "느헤미야", 13),
        17 to BookInfo("17", "Est", "에", "Esther", "에스더", 10),
        18 to BookInfo("18", "Jb", "욥", "Job", "욥기", 42),
        19 to BookInfo("19", "Ps", "시", "Psalms", "시편", 150),
        20 to BookInfo("20", "Pr", "잠", "Proverbs", "잠언", 31),
        21 to BookInfo("21", "Ec", "전", "Ecclesiastes", "전도서", 12),
        22 to BookInfo("22", "Sg", "아", "Song of Solomon", "아가", 8),
        23 to BookInfo("23", "Is", "사", "Isaiah", "이사야", 66),
        24 to BookInfo("24", "Jr", "렘", "Jeremiah", "예레미야", 52),
        25 to BookInfo("25", "Lm", "애", "Lamentations", "예레미야애가", 5),
        26 to BookInfo("26", "Ezk", "겔", "Ezekiel", "에스겔", 48),
        27 to BookInfo("27", "Dn", "단", "Daniel", "다니엘", 12),
        28 to BookInfo("28", "Hs", "호", "Hosea", "호세아", 14),
        29 to BookInfo("29", "Jl", "욜", "Joel", "요엘", 3),
        30 to BookInfo("30", "Am", "암", "Amos", "아모스", 9),
        31 to BookInfo("31", "Ob", "옵", "Obadiah", "오바댜", 1),
        32 to BookInfo("32", "Jnh", "욘", "Jonah", "요나", 4),
        33 to BookInfo("33", "Mc", "미", "Micah", "미가", 7),
        34 to BookInfo("34", "Nah", "나", "Nahum", "나훔", 3),
        35 to BookInfo("35", "Hab", "합", "Habakkuk", "하박국", 3),
        36 to BookInfo("36", "Zph", "습", "Zephaniah", "스바냐", 3),
        37 to BookInfo("37", "Hg", "학", "Haggai", "학개", 2),
        38 to BookInfo("38", "Zch", "슥", "Zechariah", "스가랴", 14),
        39 to BookInfo("39", "Mal", "말", "Malachi", "말라기", 4),
        40 to BookInfo("40", "Mt", "마", "Matthew", "마태복음", 28),
        41 to BookInfo("41", "Mk", "막", "Mark", "마가복음", 16),
        42 to BookInfo("42", "Lk", "눅", "Luke", "누가복음", 24),
        43 to BookInfo("43", "Jn", "요", "John", "요한복음", 21),
        44 to BookInfo("44", "Ac", "행", "Acts", "사도행전", 28),
        45 to BookInfo("45", "Rm", "롬", "Romans", "로마서", 16),
        46 to BookInfo("46", "1Co", "고전", "1 Corinthians", "고린도전서", 16),
        47 to BookInfo("47", "2Co", "고후", "2 Corinthians", "고린도후서", 13),
        48 to BookInfo("48", "Gl", "갈", "Galatians", "갈라디아서", 6),
        49 to BookInfo("49", "Eph", "엡", "Ephesians", "에베소서", 6),
        50 to BookInfo("50", "Php", "빌", "Philippians", "빌립보서", 4),
        51 to BookInfo("51", "Col", "골", "Colossians", "골로새서", 4),
        52 to BookInfo("52", "1Th", "살전", "1 Thessalonians", "데살로니가전서", 5),
        53 to BookInfo("53", "2Th", "살후", "2 Thessalonians", "데살로니가후서", 3),
        54 to BookInfo("54", "1Ti", "딤전", "1 Timothy", "디모데전서", 6),
        55 to BookInfo("55", "2Ti", "딤후", "2 Timothy", "디모데후서", 4),
        56 to BookInfo("56", "Ti", "딛", "Titus", "디도서", 3),
        57 to BookInfo("57", "Phm", "몬", "Philemon", "빌레몬서", 1),
        58 to BookInfo("58", "Heb", "히", "Hebrews", "히브리서", 13),
        59 to BookInfo("59", "Jms", "약", "James", "야고보서", 5),
        60 to BookInfo("60", "1Pt", "벧전", "1 Peter", "베드로전서", 5),
        61 to BookInfo("61", "2Pt", "벧후", "2 Peter", "베드로후서", 3),
        62 to BookInfo("62", "1Jn", "요일", "1 John", "요한일서", 5),
        63 to BookInfo("63", "2Jn", "요이", "2 John", "요한이서", 1),
        64 to BookInfo("64", "3Jn", "요삼", "3 John", "요한삼서", 1),
        65 to BookInfo("65", "Jd", "유", "Jude", "유다서", 1),
        66 to BookInfo("66", "Rv", "계", "Revelation", "요한계시록", 22)
    )
}

data class BookInfo(
    val code: String,
    val abbrevEn: String,
    val abbrevKo: String,
    val nameEn: String,
    val nameKo: String,
    val chapterCount: Int
)
