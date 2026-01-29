# Sample Input/Output Demonstration

This document shows complete examples of how the Student Result & Performance Management System works.

---

## Example 1: Adding a Student

### Input:

```
Menu Choice: 1 (Add New Student)

Enter Student ID (format: STU001): STU001
Enter Student Name: John Doe
Enter Email: john.doe@university.edu
Enter Age: 20

How many subjects? 3

Subject 1 name: Mathematics
Marks for Mathematics (0-100): 85.5

Subject 2 name: Physics
Marks for Physics (0-100): 78.0

Subject 3 name: Chemistry
Marks for Chemistry (0-100): 92.0
```

### Output:

```
✅ Student added successfully!

╔════════════════════════════════════════════════════════╗
  Student ID    : STU001
  Name          : John Doe
  Email         : john.doe@university.edu
  Age           : 20
├────────────────────────────────────────────────────────┤
  📚 SUBJECT MARKS:
     Mathematics         : 85.50/100
     Physics             : 78.00/100
     Chemistry           : 92.00/100
├────────────────────────────────────────────────────────┤
  📊 Total Marks  : 255.50 / 300.00
  📈 Percentage   : 85.17%
  🎓 Grade        : A
  ⭐ GPA          : 3.70 / 4.0
╚════════════════════════════════════════════════════════╝
```

### Explanation:

- **Total Marks**: 85.5 + 78.0 + 92.0 = 255.5
- **Percentage**: (255.5 / 300) × 100 = 85.17%
- **Grade**: 85.17% falls in 80-89% range = Grade A
- **GPA**: Grade A corresponds to 3.70 on 4.0 scale

### Data Stored in CSV:

```csv
STU001|John Doe|john.doe@university.edu|20|3
STU001|Chemistry|92.00
STU001|Mathematics|85.50
STU001|Physics|78.00
```

---

## Example 2: Adding More Students

### Student 2: Alice Johnson

```
Student ID: STU002
Name: Alice Johnson
Email: alice.j@university.edu
Age: 21
Subjects: 3

Mathematics: 95.0    →
Physics: 88.5        → Total: 274.5/300
Chemistry: 91.0      → Percentage: 91.50%
                     → Grade: A+
                     → GPA: 4.00
```

### Student 3: Bob Smith

```
Student ID: STU003
Name: Bob Smith
Email: bob.smith@university.edu
Age: 19
Subjects: 3

Mathematics: 72.0    →
Physics: 68.5        → Total: 215.5/300
Chemistry: 75.0      → Percentage: 71.83%
                     → Grade: B+
                     → GPA: 3.30
```

---

## Example 3: Searching Student by ID

### Input:

```
Menu Choice: 4 (Search by Student ID)
Enter Student ID: STU002
```

### Output:

```
✅ Student Found:

╔════════════════════════════════════════════════════════╗
  Student ID    : STU002
  Name          : Alice Johnson
  Email         : alice.j@university.edu
  Age           : 21
├────────────────────────────────────────────────────────┤
  📚 SUBJECT MARKS:
     Mathematics         : 95.00/100
     Physics             : 88.50/100
     Chemistry           : 91.00/100
├────────────────────────────────────────────────────────┤
  📊 Total Marks  : 274.50 / 300.00
  📈 Percentage   : 91.50%
  🎓 Grade        : A+
  ⭐ GPA          : 4.00 / 4.0
╚════════════════════════════════════════════════════════╝
```

---

## Example 4: Searching Students by Name

### Input:

```
Menu Choice: 5 (Search by Name)
Enter name (or partial name): john
```

### Output:

```
✅ Found 2 student(s):

╔════════════════════════════════════════════════════════╗
  Student ID    : STU001
  Name          : John Doe
  Email         : john.doe@university.edu
  Age           : 20
├────────────────────────────────────────────────────────┤
  📚 SUBJECT MARKS:
     Mathematics         : 85.50/100
     Physics             : 78.00/100
     Chemistry           : 92.00/100
├────────────────────────────────────────────────────────┤
  📊 Total Marks  : 255.50 / 300.00
  📈 Percentage   : 85.17%
  🎓 Grade        : A
  ⭐ GPA          : 3.70 / 4.0
╚════════════════════════════════════════════════════════╝

╔════════════════════════════════════════════════════════╗
  Student ID    : STU002
  Name          : Alice Johnson
  Email         : alice.j@university.edu
  Age           : 21
├────────────────────────────────────────────────────────┤
  📚 SUBJECT MARKS:
     Mathematics         : 95.00/100
     Physics             : 88.50/100
     Chemistry           : 91.00/100
├────────────────────────────────────────────────────────┤
  📊 Total Marks  : 274.50 / 300.00
  📈 Percentage   : 91.50%
  🎓 Grade        : A+
  ⭐ GPA          : 4.00 / 4.0
╚════════════════════════════════════════════════════════╝
```

**Explanation**: Partial match found "john" in "John Doe" and "Alice Johnson"

---

## Example 5: Displaying All Students

### Input:

```
Menu Choice: 6 (Display All Students)
```

### Output:

```
╔════════════════════════════════════════════════════════╗
║                   📋 ALL STUDENTS                       ║
╚════════════════════════════════════════════════════════╝

Total Students: 3

================================================================================
ID         | Name                 | Percent | Grade | GPA
================================================================================
STU001     | John Doe             |  85.17% | A   | 3.70 GPA
STU002     | Alice Johnson        |  91.50% | A+  | 4.00 GPA
STU003     | Bob Smith            |  71.83% | B+  | 3.30 GPA
================================================================================
```

---

## Example 6: Displaying Ranked Students (by GPA)

### Input:

```
Menu Choice: 7 (Display Ranked Students)
```

### Output:

```
╔════════════════════════════════════════════════════════╗
║              🏆 STUDENTS RANKED BY GPA                  ║
╚════════════════════════════════════════════════════════╝

Total Students: 3

===================================================================================
Rank   | ID         | Name                 | Percent | Grade | GPA
===================================================================================
1 🥇  | STU002     | Alice Johnson        |  91.50% | A+  | 4.00 GPA
2 🥈  | STU001     | John Doe             |  85.17% | A   | 3.70 GPA
3 🥉  | STU003     | Bob Smith            |  71.83% | B+  | 3.30 GPA
===================================================================================
```

**Explanation**:

- Alice has highest GPA (4.00) → Rank 1 🥇
- John has second highest (3.70) → Rank 2 🥈
- Bob has lowest GPA (3.30) → Rank 3 🥉

---

## Example 7: Class Statistics

### Input:

```
Menu Choice: 8 (Display Class Statistics)
```

### Output:

```
╔═══════════════════════════════════════════╗
           📊 CLASS STATISTICS
╠═══════════════════════════════════════════╣
  Total Students     : 3
  Class Average      : 82.83%
  Highest GPA        : 4.00
  Lowest GPA         : 3.30
╚═══════════════════════════════════════════╝
```

**Calculations**:

- **Total Students**: 3
- **Class Average**: (85.17 + 91.50 + 71.83) / 3 = 82.83%
- **Highest GPA**: Alice's 4.00
- **Lowest GPA**: Bob's 3.30

---

## Example 8: Updating Student Information

### Input:

```
Menu Choice: 2 (Update Student)
Enter Student ID to update: STU003

Current Information:
[Shows Bob Smith's current data]

What would you like to update?
1. Basic Information (Name, Email, Age)
2. Subject Marks
3. Add New Subject
4. Remove Subject

Choice: 2

Current Subjects:
1. Mathematics: 72.00
2. Physics: 68.50
3. Chemistry: 75.00

Enter subject name to update: Physics
New marks for Physics: 82.0
```

### Output:

```
✅ Student updated successfully!

╔════════════════════════════════════════════════════════╗
  Student ID    : STU003
  Name          : Bob Smith
  Email         : bob.smith@university.edu
  Age           : 19
├────────────────────────────────────────────────────────┤
  📚 SUBJECT MARKS:
     Mathematics         : 72.00/100
     Physics             : 82.00/100   ← Updated!
     Chemistry           : 75.00/100
├────────────────────────────────────────────────────────┤
  📊 Total Marks  : 229.00 / 300.00
  📈 Percentage   : 76.33%
  🎓 Grade        : B+
  ⭐ GPA          : 3.30 / 4.0
╚════════════════════════════════════════════════════════╝
```

**Change**: Physics marks increased from 68.5 to 82.0
**Impact**: Percentage increased from 71.83% to 76.33%

---

## Example 9: Deleting a Student

### Input:

```
Menu Choice: 3 (Delete Student)
Enter Student ID to delete: STU003

Student to be deleted:
[Shows Bob Smith's information]

⚠️ Are you sure you want to delete this student? (yes/no): yes
```

### Output:

```
✅ Student deleted successfully
```

### Verification:

After deletion, displaying all students shows only 2 students (STU001 and STU002).

---

## Example 10: Error Handling Examples

### Invalid Student ID Format:

```
Input: STU01 (only 2 digits)
Output: ❌ Invalid Student ID format. Expected format: STU followed by at least 3 digits (e.g., STU001)
```

### Invalid Email:

```
Input: john@com (incomplete domain)
Output: ❌ Invalid email format. Expected format: user@domain.extension
```

### Invalid Marks:

```
Input: 105 (exceeds maximum)
Output: ❌ Marks cannot exceed 100
```

### Invalid Age:

```
Input: 12 (below minimum)
Output: ❌ Age must be at least 15 years
```

### Duplicate Student ID:

```
Input: STU001 (already exists)
Output: ❌ Student with ID STU001 already exists!
```

---

## Data Persistence Verification

### CSV File Contents (students_data.csv):

```csv
STU001|John Doe|john.doe@university.edu|20|3
STU001|Chemistry|92.00
STU001|Mathematics|85.50
STU001|Physics|78.00
STU002|Alice Johnson|alice.j@university.edu|21|3
STU002|Chemistry|91.00
STU002|Mathematics|95.00
STU002|Physics|88.50
STU003|Bob Smith|bob.smith@university.edu|19|3
STU003|Chemistry|75.00
STU003|Mathematics|72.00
STU003|Physics|68.50
```

### File Format Explanation:

- **First line per student**: StudentID|Name|Email|Age|SubjectCount
- **Following lines**: StudentID|SubjectName|Marks
- **Delimiter**: Pipe character (|) to avoid conflicts with commas in names

---

## Performance Analysis

### Time Complexity:

- **Add Student**: O(1) - HashMap insertion
- **Search by ID**: O(1) - HashMap lookup
- **Search by Name**: O(n) - Linear scan through all students
- **Delete Student**: O(1) - HashMap removal
- **Ranking**: O(n log n) - Collections.sort()
- **Display All**: O(n) - Iterate through all students

### Space Complexity:

- **Overall**: O(n × m) where n = students, m = average subjects per student
- **HashMap**: O(n) for storing n students
- **Subject Marks**: O(m) per student

---

## Edge Cases Handled

1. ✅ **Empty Database**: Gracefully handles when no students exist
2. ✅ **No Subjects**: Student with 0 subjects shows "N/A" for grade
3. ✅ **File Not Found**: Creates new file on first run
4. ✅ **Invalid Input**: Comprehensive error messages for all validations
5. ✅ **Duplicate IDs**: Prevents adding students with existing IDs
6. ✅ **Non-existent Student**: Returns appropriate error when searching
7. ✅ **File I/O Errors**: Catches and reports file operation failures

---

## Summary of Features Demonstrated

| Feature           | Status | Example                      |
| ----------------- | ------ | ---------------------------- |
| Add Student       | ✅     | Added STU001, STU002, STU003 |
| Update Student    | ✅     | Changed Bob's Physics marks  |
| Delete Student    | ✅     | Removed STU003               |
| Search by ID      | ✅     | Found STU002 (Alice)         |
| Search by Name    | ✅     | Found "john" → 2 results     |
| Display All       | ✅     | Listed all 3 students        |
| Ranking           | ✅     | Sorted by GPA (Alice 1st)    |
| Statistics        | ✅     | Class avg: 82.83%            |
| Auto-Calculations | ✅     | Total, %, Grade, GPA         |
| Data Persistence  | ✅     | Saved to CSV automatically   |
| Input Validation  | ✅     | All fields validated         |
| Error Handling    | ✅     | Graceful error messages      |

---

**All features working as expected! ✅**
