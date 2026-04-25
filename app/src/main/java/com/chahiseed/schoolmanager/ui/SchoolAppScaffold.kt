package com.chahiseed.schoolmanager.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Logout
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.unit.dp
import com.chahiseed.schoolmanager.data.AppRepository
import com.chahiseed.schoolmanager.data.Announcement
import com.chahiseed.schoolmanager.data.StudentRecord
import com.chahiseed.schoolmanager.ui.components.AnnouncementCard
import com.chahiseed.schoolmanager.ui.components.GlassCard
import com.chahiseed.schoolmanager.ui.components.ModuleCard
import com.chahiseed.schoolmanager.ui.components.StatTile
import com.chahiseed.schoolmanager.ui.components.StudentRow

@Composable
fun SchoolAppScaffold(
    onOpenDetail: (String) -> Unit,
    onLogout: () -> Unit
) {
    val clipboard = LocalClipboardManager.current
    var inputName by remember { mutableStateOf(TextFieldValue("")) }
    var inputClass by remember { mutableStateOf(TextFieldValue("")) }
    var inputStatus by remember { mutableStateOf(TextFieldValue("Active")) }
    val students = remember { mutableStateListOf<StudentRecord>().apply { addAll(AppRepository.students()) } }
    val announcements = remember { mutableStateListOf<Announcement>().apply { addAll(AppRepository.announcements()) } }
    var editIndex by remember { mutableStateOf(-1) }

    Scaffold(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF08121C))
            .statusBarsPadding(),
        topBar = {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column {
                    Text("CHAHI SEED SECONDARY SCHOOL", style = MaterialTheme.typography.titleLarge)
                    Text("Dashboard with edit, delete, replace, copy, and paste actions", color = Color(0xFFB3C7DA))
                }
                IconButton(onClick = onLogout) {
                    Icon(Icons.Default.Logout, contentDescription = "Logout")
                }
            }
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(horizontal = 16.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp), modifier = Modifier.fillMaxWidth()) {
                AppRepository.stats().forEach { stat -> StatTile(stat) }
            }

            GlassCard(modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Text(if (editIndex >= 0) "Edit student" else "Add student", style = MaterialTheme.typography.titleLarge)
                    OutlinedTextField(value = inputName, onValueChange = { inputName = it }, label = { Text("Student name") }, modifier = Modifier.fillMaxWidth())
                    OutlinedTextField(value = inputClass, onValueChange = { inputClass = it }, label = { Text("Class") }, modifier = Modifier.fillMaxWidth())
                    OutlinedTextField(value = inputStatus, onValueChange = { inputStatus = it }, label = { Text("Status") }, modifier = Modifier.fillMaxWidth())
                    Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                        Button(onClick = {
                            val student = StudentRecord(inputName.text, inputClass.text, inputStatus.text)
                            if (editIndex >= 0) {
                                students[editIndex] = student
                            } else {
                                students.add(0, student)
                            }
                            inputName = TextFieldValue("")
                            inputClass = TextFieldValue("")
                            inputStatus = TextFieldValue("Active")
                            editIndex = -1
                        }) {
                            Text(if (editIndex >= 0) "Save changes" else "Add record")
                        }
                        TextButton(onClick = {
                            inputName = TextFieldValue("")
                            inputClass = TextFieldValue("")
                            inputStatus = TextFieldValue("Active")
                            editIndex = -1
                        }) {
                            Text("Clear")
                        }
                    }
                }
            }

            Text("Student records", style = MaterialTheme.typography.titleLarge)
            students.forEachIndexed { index, student ->
                StudentRow(
                    student = student,
                    onEdit = {
                        inputName = TextFieldValue(student.name)
                        inputClass = TextFieldValue(student.className)
                        inputStatus = TextFieldValue(student.status)
                        editIndex = index
                    },
                    onDelete = { students.removeAt(index) },
                    onCopy = { clipboard.setText(AnnotatedString("${student.name} | ${student.className} | ${student.status}")) },
                    onPaste = {
                        val pasted = clipboard.getText()?.text.orEmpty().split("|").map { it.trim() }
                        if (pasted.size >= 3) {
                            inputName = TextFieldValue(pasted[0])
                            inputClass = TextFieldValue(pasted[1])
                            inputStatus = TextFieldValue(pasted[2])
                        }
                    },
                    onReplace = {
                        val replacement = StudentRecord(student.name.replace("a", "@", ignoreCase = true), student.className, student.status)
                        students[index] = replacement
                    }
                )
            }

            Text("Announcements", style = MaterialTheme.typography.titleLarge)
            announcements.forEachIndexed { index, announcement ->
                AnnouncementCard(
                    announcement = announcement,
                    onCopy = { clipboard.setText(AnnotatedString("${announcement.title}: ${announcement.message}")) },
                    onDelete = { announcements.removeAt(index) }
                )
            }

            Text("Modules", style = MaterialTheme.typography.titleLarge)
            AppRepository.modules().forEach { module ->
                ModuleCard(module = module, onClick = { onOpenDetail(module.id) })
            }
            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}
