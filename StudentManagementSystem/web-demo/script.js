// Sample student data (mimics the Java backend)
let students = [
  {
    studentId: "STU001",
    name: "Afroz Ali Shah",
    email: "afrozalishah60@gmail.com",
    age: 20,
    subjectMarks: {
      Mathematics: 85.5,
      Physics: 78.0,
      Chemistry: 92.0,
    },
  },
  {
    studentId: "STU002",
    name: "Alice Johnson",
    email: "alice.j@university.edu",
    age: 21,
    subjectMarks: {
      Mathematics: 95.0,
      Physics: 88.5,
      Chemistry: 91.0,
    },
  },
  {
    studentId: "STU003",
    name: "Bob Smith",
    email: "bob.smith@university.edu",
    age: 19,
    subjectMarks: {
      Mathematics: 72.0,
      Physics: 68.5,
      Chemistry: 75.0,
    },
  },
];

// Calculate student performance metrics (mimics GradeCalculator.java)
function calculatePerformance(subjectMarks) {
  const marks = Object.values(subjectMarks);
  const totalMarks = marks.reduce((sum, mark) => sum + mark, 0);
  const subjectCount = marks.length;
  const maxMarks = subjectCount * 100;
  const percentage = (totalMarks / maxMarks) * 100;

  let grade, gpa;

  if (percentage >= 90) {
    grade = "A+";
    gpa = 4.0;
  } else if (percentage >= 80) {
    grade = "A";
    gpa = 3.7;
  } else if (percentage >= 70) {
    grade = "B+";
    gpa = 3.3;
  } else if (percentage >= 60) {
    grade = "B";
    gpa = 3.0;
  } else if (percentage >= 50) {
    grade = "C+";
    gpa = 2.7;
  } else if (percentage >= 40) {
    grade = "C";
    gpa = 2.0;
  } else if (percentage >= 30) {
    grade = "D";
    gpa = 1.0;
  } else {
    grade = "F";
    gpa = 0.0;
  }

  return {
    totalMarks: totalMarks.toFixed(2),
    maxMarks,
    percentage: percentage.toFixed(2),
    grade,
    gpa: gpa.toFixed(2),
  };
}

// Render student cards
function renderStudents(studentsToRender = students) {
  const grid = document.getElementById("studentsGrid");
  grid.innerHTML = "";

  studentsToRender.forEach((student, index) => {
    const performance = calculatePerformance(student.subjectMarks);
    const gradeClass = `grade-${performance.grade
      .toLowerCase()
      .replace("+", "-plus")}`;

    const card = document.createElement("div");
    card.className = "student-card";
    card.style.animationDelay = `${index * 0.1}s`;

    card.innerHTML = `
            <div class="student-header">
                <div class="student-info">
                    <h3>${student.name}</h3>
                    <p class="student-id">${student.studentId}</p>
                </div>
                <div class="student-grade ${gradeClass}">${
      performance.grade
    }</div>
            </div>
            
            <div class="student-details">
                <div class="detail-row">
                    <span class="detail-label">Email</span>
                    <span class="detail-value">${student.email}</span>
                </div>
                <div class="detail-row">
                    <span class="detail-label">Age</span>
                    <span class="detail-value">${student.age} years</span>
                </div>
                <div class="detail-row">
                    <span class="detail-label">Total Marks</span>
                    <span class="detail-value">${performance.totalMarks}/${
      performance.maxMarks
    }</span>
                </div>
                <div class="detail-row">
                    <span class="detail-label">Percentage</span>
                    <span class="detail-value">${performance.percentage}%</span>
                </div>
                <div class="detail-row">
                    <span class="detail-label">GPA</span>
                    <span class="detail-value">${performance.gpa}/4.0</span>
                </div>
            </div>
            
            <div class="subjects-list">
                <h4>📚 Subject Marks</h4>
                ${Object.entries(student.subjectMarks)
                  .map(
                    ([subject, marks]) => `
                    <div class="subject-item">
                        <span class="subject-name">${subject}</span>
                        <span class="subject-marks">${marks.toFixed(
                          1
                        )}/100</span>
                    </div>
                `
                  )
                  .join("")}
            </div>
        `;

    grid.appendChild(card);
  });
}

// Update statistics
function updateStatistics() {
  const totalStudents = students.length;
  const performances = students.map((s) =>
    calculatePerformance(s.subjectMarks)
  );
  const classAvg =
    performances.reduce((sum, p) => sum + parseFloat(p.percentage), 0) /
    totalStudents;
  const highestGPA = Math.max(...performances.map((p) => parseFloat(p.gpa)));

  document.getElementById("totalStudents").textContent = totalStudents;
  document.getElementById("classAvg").textContent = classAvg.toFixed(2) + "%";
  document.getElementById("highestGPA").textContent = highestGPA.toFixed(2);
}

// Render rankings
function renderRankings() {
  const rankedStudents = students
    .map((s) => ({
      ...s,
      performance: calculatePerformance(s.subjectMarks),
    }))
    .sort(
      (a, b) => parseFloat(b.performance.gpa) - parseFloat(a.performance.gpa)
    );

  // Update podium
  if (rankedStudents[0]) {
    document.getElementById("rank1Name").textContent = rankedStudents[0].name;
    document.getElementById("rank1ID").textContent =
      rankedStudents[0].studentId;
    document.getElementById("rank1GPA").textContent =
      rankedStudents[0].performance.gpa;
  }

  if (rankedStudents[1]) {
    document.getElementById("rank2Name").textContent = rankedStudents[1].name;
    document.getElementById("rank2ID").textContent =
      rankedStudents[1].studentId;
    document.getElementById("rank2GPA").textContent =
      rankedStudents[1].performance.gpa;
  }

  if (rankedStudents[2]) {
    document.getElementById("rank3Name").textContent = rankedStudents[2].name;
    document.getElementById("rank3ID").textContent =
      rankedStudents[2].studentId;
    document.getElementById("rank3GPA").textContent =
      rankedStudents[2].performance.gpa;
  }
}

// Search functionality
document.getElementById("searchInput")?.addEventListener("input", (e) => {
  const searchTerm = e.target.value.toLowerCase();
  const filtered = students.filter(
    (s) =>
      s.name.toLowerCase().includes(searchTerm) ||
      s.studentId.toLowerCase().includes(searchTerm)
  );
  renderStudents(filtered);
});

// Add subject functionality
function addSubject() {
  const container = document.getElementById("subjectsContainer");
  const subjectRow = document.createElement("div");
  subjectRow.className = "subject-row";
  subjectRow.innerHTML = `
        <input type="text" class="subject-name" placeholder="Subject name" required>
        <input type="number" class="subject-marks" placeholder="Marks (0-100)" min="0" max="100" step="0.1" required>
        <button type="button" class="btn-remove" onclick="removeSubject(this)">✕</button>
    `;
  container.appendChild(subjectRow);
}

// Remove subject functionality
function removeSubject(button) {
  const container = document.getElementById("subjectsContainer");
  if (container.children.length > 1) {
    button.parentElement.remove();
  } else {
    showToast("At least one subject is required", "error");
  }
}

// Form submission
document.getElementById("addStudentForm")?.addEventListener("submit", (e) => {
  e.preventDefault();

  // Get form values
  const studentId = document.getElementById("studentId").value.trim();
  const name = document.getElementById("studentName").value.trim();
  const email = document.getElementById("studentEmail").value.trim();
  const age = parseInt(document.getElementById("studentAge").value);

  // Validate Student ID format
  if (!/^STU\d{3,}$/.test(studentId)) {
    showToast(
      "Invalid Student ID format. Use: STU followed by 3+ digits",
      "error"
    );
    return;
  }

  // Check for duplicate ID
  if (students.find((s) => s.studentId === studentId)) {
    showToast("Student ID already exists!", "error");
    return;
  }

  // Get subject marks
  const subjectRows = document.querySelectorAll(".subject-row");
  const subjectMarks = {};

  for (const row of subjectRows) {
    const subjectName = row.querySelector(".subject-name").value.trim();
    const marks = parseFloat(row.querySelector(".subject-marks").value);

    if (!subjectName || isNaN(marks)) {
      showToast("Please fill all subject fields", "error");
      return;
    }

    if (marks < 0 || marks > 100) {
      showToast("Marks must be between 0 and 100", "error");
      return;
    }

    subjectMarks[subjectName] = marks;
  }

  // Create new student
  const newStudent = {
    studentId,
    name,
    email,
    age,
    subjectMarks,
  };

  // Add to students array
  students.push(newStudent);

  // Update UI
  renderStudents();
  updateStatistics();
  renderRankings();

  // Reset form
  e.target.reset();

  // Clear extra subject rows
  const container = document.getElementById("subjectsContainer");
  while (container.children.length > 1) {
    container.removeChild(container.lastChild);
  }

  // Show success message
  showToast(`✅ ${name} added successfully!`, "success");

  // Scroll to students section
  document.getElementById("students").scrollIntoView({ behavior: "smooth" });
});

// Toast notification
function showToast(message, type = "success") {
  const toast = document.createElement("div");
  toast.className = `toast ${type}`;
  toast.textContent = message;
  document.body.appendChild(toast);

  setTimeout(() => {
    toast.style.animation = "slideOut 0.3s ease";
    setTimeout(() => toast.remove(), 300);
  }, 3000);
}

// Smooth scrolling for navigation
document.querySelectorAll(".nav-link").forEach((link) => {
  link.addEventListener("click", (e) => {
    e.preventDefault();
    const targetId = link.getAttribute("href").substring(1);
    const target = document.getElementById(targetId);

    if (target) {
      target.scrollIntoView({ behavior: "smooth" });

      // Update active link
      document
        .querySelectorAll(".nav-link")
        .forEach((l) => l.classList.remove("active"));
      link.classList.add("active");
    }
  });
});

// Add slideOut animation to CSS dynamically
const style = document.createElement("style");
style.textContent = `
    @keyframes slideOut {
        to {
            transform: translateX(400px);
            opacity: 0;
        }
    }
`;
document.head.appendChild(style);

// Initialize on page load
document.addEventListener("DOMContentLoaded", () => {
  renderStudents();
  updateStatistics();
  renderRankings();

  console.log("🎓 Student Management System initialized!");
  console.log(`📊 Loaded ${students.length} students`);
});
