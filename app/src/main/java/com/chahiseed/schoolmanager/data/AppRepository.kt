package com.chahiseed.schoolmanager.data

object AppRepository {
    private val modules = listOf(
        SchoolModule(
            id = "students",
            title = "Students",
            subtitle = "Admissions, attendance, profiles",
            icon = "👩‍🎓",
            color = 0xFF1A5F8E,
            detail = "Manage student admissions, records, attendance, and class placement from one place."
        ),
        SchoolModule(
            id = "teachers",
            title = "Teachers",
            subtitle = "Staff profiles and assignments",
            icon = "👨‍🏫",
            color = 0xFF0F9D58,
            detail = "Track teacher details, subjects taught, and daily assignments."
        ),
        SchoolModule(
            id = "grades",
            title = "Grades",
            subtitle = "Marks, results, and reports",
            icon = "📝",
            color = 0xFFF2994A,
            detail = "Review results, track marks, and prepare end-of-term reports."
        ),
        SchoolModule(
            id = "finance",
            title = "Finance",
            subtitle = "Fees and payments",
            icon = "💰",
            color = 0xFF7B61FF,
            detail = "Monitor tuition balances, payments, and finance summaries."
        ),
        SchoolModule(
            id = "library",
            title = "Library",
            subtitle = "Books and resources",
            icon = "📚",
            color = 0xFFEC407A,
            detail = "Browse books, learning resources, and study materials."
        ),
        SchoolModule(
            id = "forums",
            title = "Forums",
            subtitle = "Class and learning discussions",
            icon = "💬",
            color = 0xFF26A69A,
            detail = "Support student and staff discussions around lessons and announcements."
        )
    )

    private val students = listOf(
        StudentRecord("Mugisha Alex", "S.4 North", "Active"),
        StudentRecord("Aline Uwimana", "S.3 East", "Active"),
        StudentRecord("Brian Tusiime", "S.5 Science", "Pending Fees")
    )

    private val announcements = listOf(
        Announcement("Midterm exams", "Exam timetable will be shared tomorrow morning.", "Today"),
        Announcement("Sports day", "House captains should submit team lists.", "Yesterday"),
        Announcement("Fees reminder", "Parents are encouraged to clear balances on time.", "2 days ago")
    )

    private val stats = listOf(
        StatCard("Students", "1,248", 0xFF1A5F8E),
        StatCard("Teachers", "56", 0xFF0F9D58),
        StatCard("Fees cleared", "78%", 0xFFF2994A),
        StatCard("Pending tasks", "14", 0xFFEC407A)
    )

    fun modules(): List<SchoolModule> = modules
    fun getModule(id: String): SchoolModule = modules.firstOrNull { it.id == id } ?: modules.first()
    fun students(): List<StudentRecord> = students
    fun announcements(): List<Announcement> = announcements
    fun stats(): List<StatCard> = stats
}
