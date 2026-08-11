
package com.sms.ui;

import com.sms.dao.CourseDAO;
import com.sms.dao.EnrollmentDAO;
import com.sms.dao.FeeDAO;
import com.sms.dao.StudentDAO;
import com.sms.dao.ReportDAO;
import com.sms.model.Course;
import com.sms.model.Enrollment;
import com.sms.model.Fee;
import com.sms.model.Student;
import com.sms.model.Report;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;

public class StudentManagementFrame extends JFrame {

    // =========================================================
    // DAOs
    // =========================================================

    private final StudentDAO studentDAO;

    private final CourseDAO courseDAO;

    private final EnrollmentDAO enrollmentDAO;

    private final FeeDAO feeDAO;

    private final ReportDAO reportDAO;


    // =========================================================
    // STUDENT COMPONENTS
    // =========================================================

    private JTable studentTable;

    private DefaultTableModel tableModel;

    private JTextField searchField;


    // =========================================================
    // COURSE COMPONENTS
    // =========================================================

    private JTable courseTable;

    private DefaultTableModel courseTableModel;

    private JTextField courseSearchField;


    // =========================================================
    // CONSTRUCTOR
    // =========================================================

    public StudentManagementFrame() {

        studentDAO = new StudentDAO();

        courseDAO = new CourseDAO();

        enrollmentDAO = new EnrollmentDAO();
        feeDAO = new FeeDAO();
        reportDAO = new ReportDAO();

        initializeFrame();

        initializeComponents();

        loadStudents();
    }


    // =========================================================
    // FRAME
    // =========================================================

    private void initializeFrame() {

        setTitle(
                "Student Management System"
        );

        setSize(
                1100,
                650
        );

        setDefaultCloseOperation(
                JFrame.EXIT_ON_CLOSE
        );

        setLocationRelativeTo(null);

        setLayout(
                new BorderLayout(
                        10,
                        10
                )
        );
    }


    // =========================================================
    // MAIN GUI
    // =========================================================

    private void initializeComponents() {

        // -----------------------------------------------------
        // TOP PANEL
        // -----------------------------------------------------

        JPanel topPanel =
                new JPanel(
                        new BorderLayout(
                                10,
                                10
                        )
                );


        JLabel titleLabel =
                new JLabel(
                        "STUDENT MANAGEMENT SYSTEM"
                );


        titleLabel.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        24
                )
        );


        topPanel.add(
                titleLabel,
                BorderLayout.WEST
        );


        // -----------------------------------------------------
        // SEARCH PANEL
        // -----------------------------------------------------

        JPanel searchPanel =
                new JPanel(
                        new FlowLayout(
                                FlowLayout.RIGHT
                        )
                );


        JLabel searchLabel =
                new JLabel(
                        "Search:"
                );


        searchField =
                new JTextField(
                        20
                );


        JButton searchButton =
                new JButton(
                        "Search"
                );


        JButton refreshButton =
                new JButton(
                        "Refresh"
                );


        searchPanel.add(
                searchLabel
        );

        searchPanel.add(
                searchField
        );

        searchPanel.add(
                searchButton
        );

        searchPanel.add(
                refreshButton
        );


        topPanel.add(
                searchPanel,
                BorderLayout.EAST
        );


        // -----------------------------------------------------
        // STUDENT TABLE
        // -----------------------------------------------------

        String[] columns = {

                "ID",

                "Name",

                "Email",

                "Phone",

                "Gender",

                "Date of Birth",

                "Address"
        };


        tableModel =
                new DefaultTableModel(
                        columns,
                        0
                ) {

                    @Override
                    public boolean isCellEditable(
                            int row,
                            int column
                    ) {

                        return false;
                    }
                };


        studentTable =
                new JTable(
                        tableModel
                );


        studentTable.setRowHeight(
                25
        );


        studentTable
                .getTableHeader()
                .setFont(
                        new Font(
                                "Arial",
                                Font.BOLD,
                                14
                        )
                );


        JScrollPane scrollPane =
                new JScrollPane(
                        studentTable
                );


        // -----------------------------------------------------
        // BUTTON PANEL
        // -----------------------------------------------------

        JPanel buttonPanel =
                new JPanel(
                        new FlowLayout(
                                FlowLayout.CENTER,
                                15,
                                10
                        )
                );


        JButton addButton =
                new JButton(
                        "Add Student"
                );


        JButton updateButton =
                new JButton(
                        "Update Student"
                );


        JButton deleteButton =
                new JButton(
                        "Delete Student"
                );


        JButton courseButton =
                new JButton(
                        "Courses"
                );


        JButton enrollmentButton =
                new JButton(
                        "Enrollments"
                );

        JButton feeButton =
                new JButton(
                        "Fees"
                );

        JButton reportButton =
                new JButton(
                        "Reports"
                );


        buttonPanel.add(
                addButton
        );


        buttonPanel.add(
                updateButton
        );


        buttonPanel.add(
                deleteButton
        );


        buttonPanel.add(
                courseButton
        );


        buttonPanel.add(
                enrollmentButton
        );

        buttonPanel.add(
                feeButton
        );

        buttonPanel.add(
                reportButton
        );


        // -----------------------------------------------------
        // ADD TO FRAME
        // -----------------------------------------------------

        add(
                topPanel,
                BorderLayout.NORTH
        );


        add(
                scrollPane,
                BorderLayout.CENTER
        );


        add(
                buttonPanel,
                BorderLayout.SOUTH
        );


        // =====================================================
        // ACTION LISTENERS
        // =====================================================

        searchButton.addActionListener(
                e -> searchStudents()
        );


        refreshButton.addActionListener(
                e -> loadStudents()
        );


        addButton.addActionListener(
                e -> showAddStudentDialog()
        );


        updateButton.addActionListener(
                e -> showUpdateStudentDialog()
        );


        deleteButton.addActionListener(
                e -> deleteSelectedStudent()
        );


        courseButton.addActionListener(
                e -> showCourseManagement()
        );


        enrollmentButton.addActionListener(
                e -> showEnrollmentManagement()
        );

        feeButton.addActionListener(
                e -> showFeeManagement()
        );

        reportButton.addActionListener(
                e -> showReportManagement()
        );
    }


    // =========================================================
    // LOAD STUDENTS
    // =========================================================

    private void loadStudents() {

        tableModel.setRowCount(
                0
        );


        List<Student> students =
                studentDAO.getAllStudents();


        for (
                Student student :
                students
        ) {

            addStudentToTable(
                    student
            );
        }
    }


    // =========================================================
    // ADD STUDENT TO TABLE
    // =========================================================

    private void addStudentToTable(
            Student student
    ) {

        Object[] row = {

                student.getStudentId(),

                student.getName(),

                student.getEmail(),

                student.getPhone(),

                student.getGender(),

                student.getDateOfBirth(),

                student.getAddress()
        };


        tableModel.addRow(
                row
        );
    }


    // =========================================================
    // SEARCH STUDENTS
    // =========================================================

    private void searchStudents() {

        String keyword =
                searchField
                        .getText()
                        .trim();


        if (
                keyword.isEmpty()
        ) {

            loadStudents();

            return;
        }


        tableModel.setRowCount(
                0
        );


        List<Student> students =
                studentDAO.searchStudents(
                        keyword
                );


        for (
                Student student :
                students
        ) {

            addStudentToTable(
                    student
            );
        }


        if (
                students.isEmpty()
        ) {

            JOptionPane.showMessageDialog(
                    this,
                    "No students found.",
                    "Search Result",
                    JOptionPane.INFORMATION_MESSAGE
            );
        }
    }


    // =========================================================
    // ADD STUDENT
    // =========================================================

    private void showAddStudentDialog() {

        JDialog dialog =
                new JDialog(
                        this,
                        "Add Student",
                        true
                );


        dialog.setSize(
                500,
                500
        );


        dialog.setLocationRelativeTo(
                this
        );


        dialog.setLayout(
                new BorderLayout(
                        10,
                        10
                )
        );


        JPanel formPanel =
                new JPanel(
                        new GridBagLayout()
                );


        formPanel.setBorder(
                BorderFactory
                        .createEmptyBorder(
                                15,
                                15,
                                15,
                                15
                        )
        );


        GridBagConstraints gbc =
                new GridBagConstraints();


        gbc.insets =
                new Insets(
                        8,
                        8,
                        8,
                        8
                );


        gbc.fill =
                GridBagConstraints.HORIZONTAL;


        JLabel nameLabel =
                new JLabel(
                        "Name:"
                );


        JTextField nameField =
                new JTextField(
                        20
                );


        addFormRow(
                formPanel,
                gbc,
                0,
                nameLabel,
                nameField
        );


        JLabel emailLabel =
                new JLabel(
                        "Email:"
                );


        JTextField emailField =
                new JTextField(
                        20
                );


        addFormRow(
                formPanel,
                gbc,
                1,
                emailLabel,
                emailField
        );


        JLabel phoneLabel =
                new JLabel(
                        "Phone:"
                );


        JTextField phoneField =
                new JTextField(
                        20
                );


        addFormRow(
                formPanel,
                gbc,
                2,
                phoneLabel,
                phoneField
        );


        JLabel genderLabel =
                new JLabel(
                        "Gender:"
                );


        JComboBox<String> genderComboBox =
                new JComboBox<>(
                        new String[]{
                                "Select Gender",
                                "Male",
                                "Female",
                                "Other"
                        }
                );


        addFormRow(
                formPanel,
                gbc,
                3,
                genderLabel,
                genderComboBox
        );


        JLabel dobLabel =
                new JLabel(
                        "Date of Birth:"
                );


        JTextField dobField =
                new JTextField(
                        20
                );


        addFormRow(
                formPanel,
                gbc,
                4,
                dobLabel,
                dobField
        );


        JLabel addressLabel =
                new JLabel(
                        "Address:"
                );


        JTextField addressField =
                new JTextField(
                        20
                );


        addFormRow(
                formPanel,
                gbc,
                5,
                addressLabel,
                addressField
        );


        JPanel buttonPanel =
                new JPanel(
                        new FlowLayout()
                );


        JButton saveButton =
                new JButton(
                        "Save Student"
                );


        JButton cancelButton =
                new JButton(
                        "Cancel"
                );


        buttonPanel.add(
                saveButton
        );


        buttonPanel.add(
                cancelButton
        );


        dialog.add(
                formPanel,
                BorderLayout.CENTER
        );


        dialog.add(
                buttonPanel,
                BorderLayout.SOUTH
        );


        saveButton.addActionListener(
                e -> {

                    String name =
                            nameField
                                    .getText()
                                    .trim();


                    String email =
                            emailField
                                    .getText()
                                    .trim();


                    String phone =
                            phoneField
                                    .getText()
                                    .trim();


                    String gender =
                            (String)
                                    genderComboBox
                                            .getSelectedItem();


                    String dobText =
                            dobField
                                    .getText()
                                    .trim();


                    String address =
                            addressField
                                    .getText()
                                    .trim();


                    if (
                            name.isEmpty()
                                    || email.isEmpty()
                                    || phone.isEmpty()
                                    || dobText.isEmpty()
                                    || address.isEmpty()
                    ) {

                        JOptionPane.showMessageDialog(
                                dialog,
                                "Please fill all fields.",
                                "Validation Error",
                                JOptionPane.WARNING_MESSAGE
                        );

                        return;
                    }


                    if (
                            "Select Gender"
                                    .equals(
                                            gender
                                    )
                    ) {

                        JOptionPane.showMessageDialog(
                                dialog,
                                "Please select a gender.",
                                "Validation Error",
                                JOptionPane.WARNING_MESSAGE
                        );

                        return;
                    }


                    if (
                            !phone.matches(
                                    "\\d{10}"
                            )
                    ) {

                        JOptionPane.showMessageDialog(
                                dialog,
                                "Phone number must contain 10 digits.",
                                "Validation Error",
                                JOptionPane.WARNING_MESSAGE
                        );

                        return;
                    }


                    LocalDate dateOfBirth;


                    try {

                        dateOfBirth =
                                LocalDate.parse(
                                        dobText
                                );

                    } catch (
                            DateTimeParseException ex
                    ) {

                        JOptionPane.showMessageDialog(
                                dialog,
                                "Date must be YYYY-MM-DD.",
                                "Validation Error",
                                JOptionPane.WARNING_MESSAGE
                        );

                        return;
                    }


                    Student student =
                            new Student(
                                    name,
                                    email,
                                    phone,
                                    gender,
                                    dateOfBirth,
                                    address
                            );


                    boolean added =
                            studentDAO.addStudent(
                                    student
                            );


                    if (added) {

                        JOptionPane.showMessageDialog(
                                dialog,
                                "Student added successfully!"
                        );


                        dialog.dispose();


                        loadStudents();

                    } else {

                        JOptionPane.showMessageDialog(
                                dialog,
                                "Failed to add student.",
                                "Error",
                                JOptionPane.ERROR_MESSAGE
                        );
                    }
                }
        );


        cancelButton.addActionListener(
                e -> dialog.dispose()
        );


        dialog.setVisible(
                true
        );
    }


    // =========================================================
    // UPDATE STUDENT
    // =========================================================

    private void showUpdateStudentDialog() {

        int selectedRow =
                studentTable
                        .getSelectedRow();


        if (
                selectedRow == -1
        ) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please select a student first."
            );

            return;
        }


        int studentId =
                (int)
                        tableModel.getValueAt(
                                selectedRow,
                                0
                        );


        Student student =
                studentDAO.getStudentById(
                        studentId
                );


        if (
                student == null
        ) {

            JOptionPane.showMessageDialog(
                    this,
                    "Student not found."
            );

            return;
        }


        JDialog dialog =
                new JDialog(
                        this,
                        "Update Student",
                        true
                );


        dialog.setSize(
                500,
                500
        );


        dialog.setLocationRelativeTo(
                this
        );


        JPanel formPanel =
                new JPanel(
                        new GridBagLayout()
                );


        GridBagConstraints gbc =
                new GridBagConstraints();


        gbc.insets =
                new Insets(
                        8,
                        8,
                        8,
                        8
                );


        gbc.fill =
                GridBagConstraints.HORIZONTAL;


        JTextField nameField =
                new JTextField(
                        student.getName(),
                        20
                );


        JTextField emailField =
                new JTextField(
                        student.getEmail(),
                        20
                );


        JTextField phoneField =
                new JTextField(
                        student.getPhone(),
                        20
                );


        JComboBox<String> genderComboBox =
                new JComboBox<>(
                        new String[]{
                                "Male",
                                "Female",
                                "Other"
                        }
                );


        genderComboBox.setSelectedItem(
                student.getGender()
        );


        String dob =
                student.getDateOfBirth()
                        != null
                        ? student
                        .getDateOfBirth()
                        .toString()
                        : "";


        JTextField dobField =
                new JTextField(
                        dob,
                        20
                );


        JTextField addressField =
                new JTextField(
                        student.getAddress(),
                        20
                );


        addFormRow(
                formPanel,
                gbc,
                0,
                new JLabel("Name:"),
                nameField
        );


        addFormRow(
                formPanel,
                gbc,
                1,
                new JLabel("Email:"),
                emailField
        );


        addFormRow(
                formPanel,
                gbc,
                2,
                new JLabel("Phone:"),
                phoneField
        );


        addFormRow(
                formPanel,
                gbc,
                3,
                new JLabel("Gender:"),
                genderComboBox
        );


        addFormRow(
                formPanel,
                gbc,
                4,
                new JLabel("Date of Birth:"),
                dobField
        );


        addFormRow(
                formPanel,
                gbc,
                5,
                new JLabel("Address:"),
                addressField
        );


        JPanel buttonPanel =
                new JPanel();


        JButton updateButton =
                new JButton(
                        "Update Student"
                );


        JButton cancelButton =
                new JButton(
                        "Cancel"
                );


        buttonPanel.add(
                updateButton
        );


        buttonPanel.add(
                cancelButton
        );


        dialog.add(
                formPanel,
                BorderLayout.CENTER
        );


        dialog.add(
                buttonPanel,
                BorderLayout.SOUTH
        );


        updateButton.addActionListener(
                e -> {

                    LocalDate dateOfBirth;


                    try {

                        dateOfBirth =
                                LocalDate.parse(
                                        dobField
                                                .getText()
                                                .trim()
                                );

                    } catch (
                            DateTimeParseException ex
                    ) {

                        JOptionPane.showMessageDialog(
                                dialog,
                                "Date must be YYYY-MM-DD."
                        );

                        return;
                    }


                    student.setName(
                            nameField
                                    .getText()
                                    .trim()
                    );


                    student.setEmail(
                            emailField
                                    .getText()
                                    .trim()
                    );


                    student.setPhone(
                            phoneField
                                    .getText()
                                    .trim()
                    );


                    student.setGender(
                            (String)
                                    genderComboBox
                                            .getSelectedItem()
                    );


                    student.setDateOfBirth(
                            dateOfBirth
                    );


                    student.setAddress(
                            addressField
                                    .getText()
                                    .trim()
                    );


                    boolean updated =
                            studentDAO.updateStudent(
                                    student
                            );


                    if (updated) {

                        JOptionPane.showMessageDialog(
                                dialog,
                                "Student updated successfully!"
                        );


                        dialog.dispose();


                        loadStudents();

                    } else {

                        JOptionPane.showMessageDialog(
                                dialog,
                                "Failed to update student."
                        );
                    }
                }
        );


        cancelButton.addActionListener(
                e -> dialog.dispose()
        );


        dialog.setSize(
                500,
                500
        );


        dialog.setVisible(
                true
        );
    }


    // =========================================================
    // DELETE STUDENT
    // =========================================================

    private void deleteSelectedStudent() {

        int selectedRow =
                studentTable
                        .getSelectedRow();


        if (
                selectedRow == -1
        ) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please select a student first."
            );

            return;
        }


        int studentId =
                (int)
                        tableModel.getValueAt(
                                selectedRow,
                                0
                        );


        String name =
                String.valueOf(
                        tableModel.getValueAt(
                                selectedRow,
                                1
                        )
                );


        int confirmation =
                JOptionPane.showConfirmDialog(
                        this,
                        "Delete " + name + "?",
                        "Confirm Delete",
                        JOptionPane.YES_NO_OPTION
                );


        if (
                confirmation
                        == JOptionPane.YES_OPTION
        ) {

            boolean deleted =
                    studentDAO.deleteStudent(
                            studentId
                    );


            if (deleted) {

                JOptionPane.showMessageDialog(
                        this,
                        "Student deleted successfully!"
                );


                loadStudents();

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "Failed to delete student."
                );
            }
        }
    }


    // =========================================================
    // COURSE MANAGEMENT
    // =========================================================

    private void showCourseManagement() {

        JDialog dialog =
                new JDialog(
                        this,
                        "Course Management",
                        true
                );


        dialog.setSize(
                900,
                550
        );


        dialog.setLocationRelativeTo(
                this
        );


        dialog.setLayout(
                new BorderLayout(
                        10,
                        10
                )
        );


        JPanel topPanel =
                new JPanel(
                        new BorderLayout()
                );


        JLabel titleLabel =
                new JLabel(
                        "COURSE MANAGEMENT"
                );


        titleLabel.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        22
                )
        );


        topPanel.add(
                titleLabel,
                BorderLayout.WEST
        );


        JPanel searchPanel =
                new JPanel();


        courseSearchField =
                new JTextField(
                        18
                );


        JButton searchButton =
                new JButton(
                        "Search"
                );


        JButton refreshButton =
                new JButton(
                        "Refresh"
                );


        searchPanel.add(
                new JLabel("Search:")
        );


        searchPanel.add(
                courseSearchField
        );


        searchPanel.add(
                searchButton
        );


        searchPanel.add(
                refreshButton
        );


        topPanel.add(
                searchPanel,
                BorderLayout.EAST
        );


        String[] columns = {

                "ID",

                "Course Name",

                "Duration",

                "Total Fee"
        };


        courseTableModel =
                new DefaultTableModel(
                        columns,
                        0
                ) {

                    @Override
                    public boolean isCellEditable(
                            int row,
                            int column
                    ) {

                        return false;
                    }
                };


        courseTable =
                new JTable(
                        courseTableModel
                );


        JScrollPane scrollPane =
                new JScrollPane(
                        courseTable
                );


        JPanel buttonPanel =
                new JPanel();


        JButton addCourseButton =
                new JButton(
                        "Add Course"
                );


        JButton updateCourseButton =
                new JButton(
                        "Update Course"
                );


        JButton deleteCourseButton =
                new JButton(
                        "Delete Course"
                );


        buttonPanel.add(
                addCourseButton
        );


        buttonPanel.add(
                updateCourseButton
        );


        buttonPanel.add(
                deleteCourseButton
        );


        dialog.add(
                topPanel,
                BorderLayout.NORTH
        );


        dialog.add(
                scrollPane,
                BorderLayout.CENTER
        );


        dialog.add(
                buttonPanel,
                BorderLayout.SOUTH
        );


        loadCourses();


        searchButton.addActionListener(
                e -> searchCourses()
        );


        refreshButton.addActionListener(
                e -> loadCourses()
        );


        addCourseButton.addActionListener(
                e -> showAddCourseDialog()
        );


        updateCourseButton.addActionListener(
                e -> showUpdateCourseDialog()
        );


        deleteCourseButton.addActionListener(
                e -> deleteSelectedCourse()
        );


        dialog.setVisible(
                true
        );
    }


    // =========================================================
    // LOAD COURSES
    // =========================================================

    private void loadCourses() {

        if (
                courseTableModel == null
        ) {

            return;
        }


        courseTableModel.setRowCount(
                0
        );


        List<Course> courses =
                courseDAO.getAllCourses();


        for (
                Course course :
                courses
        ) {

            courseTableModel.addRow(
                    new Object[]{

                            course.getCourseId(),

                            course.getCourseName(),

                            course.getDuration(),

                            String.format(
                                    "₹%.2f",
                                    course.getTotalFee()
                            )
                    }
            );
        }
    }


    // =========================================================
    // SEARCH COURSES
    // =========================================================

    private void searchCourses() {

        String keyword =
                courseSearchField
                        .getText()
                        .trim();


        if (
                keyword.isEmpty()
        ) {

            loadCourses();

            return;
        }


        courseTableModel.setRowCount(
                0
        );


        List<Course> courses =
                courseDAO.searchCourses(
                        keyword
                );


        for (
                Course course :
                courses
        ) {

            courseTableModel.addRow(
                    new Object[]{

                            course.getCourseId(),

                            course.getCourseName(),

                            course.getDuration(),

                            String.format(
                                    "₹%.2f",
                                    course.getTotalFee()
                            )
                    }
            );
        }
    }


    // =========================================================
    // ADD COURSE
    // =========================================================

    private void showAddCourseDialog() {

        JDialog dialog =
                new JDialog(
                        this,
                        "Add Course",
                        true
                );


        dialog.setSize(
                500,
                350
        );


        dialog.setLocationRelativeTo(
                this
        );


        JPanel formPanel =
                new JPanel(
                        new GridBagLayout()
                );


        GridBagConstraints gbc =
                new GridBagConstraints();


        gbc.insets =
                new Insets(
                        8,
                        8,
                        8,
                        8
                );


        gbc.fill =
                GridBagConstraints.HORIZONTAL;


        JTextField nameField =
                new JTextField(
                        20
                );


        JTextField durationField =
                new JTextField(
                        20
                );


        JTextField feeField =
                new JTextField(
                        20
                );


        addFormRow(
                formPanel,
                gbc,
                0,
                new JLabel("Course Name:"),
                nameField
        );


        addFormRow(
                formPanel,
                gbc,
                1,
                new JLabel("Duration:"),
                durationField
        );


        addFormRow(
                formPanel,
                gbc,
                2,
                new JLabel("Total Fee:"),
                feeField
        );


        JPanel buttonPanel =
                new JPanel();


        JButton saveButton =
                new JButton(
                        "Save Course"
                );


        JButton cancelButton =
                new JButton(
                        "Cancel"
                );


        buttonPanel.add(
                saveButton
        );


        buttonPanel.add(
                cancelButton
        );


        dialog.add(
                formPanel,
                BorderLayout.CENTER
        );


        dialog.add(
                buttonPanel,
                BorderLayout.SOUTH
        );


        saveButton.addActionListener(
                e -> {

                    double fee;


                    try {

                        fee =
                                Double.parseDouble(
                                        feeField
                                                .getText()
                                                .trim()
                                );

                    } catch (
                            NumberFormatException ex
                    ) {

                        JOptionPane.showMessageDialog(
                                dialog,
                                "Enter a valid fee."
                        );

                        return;
                    }


                    Course course =
                            new Course(
                                    nameField
                                            .getText()
                                            .trim(),

                                    durationField
                                            .getText()
                                            .trim(),

                                    fee
                            );


                    if (
                            courseDAO.addCourse(
                                    course
                            )
                    ) {

                        JOptionPane.showMessageDialog(
                                dialog,
                                "Course added successfully!"
                        );


                        dialog.dispose();


                        loadCourses();
                    }
                }
        );


        cancelButton.addActionListener(
                e -> dialog.dispose()
        );


        dialog.setVisible(
                true
        );
    }


    // =========================================================
    // UPDATE COURSE
    // =========================================================

    private void showUpdateCourseDialog() {

        int row =
                courseTable
                        .getSelectedRow();


        if (
                row == -1
        ) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please select a course first."
            );

            return;
        }


        int courseId =
                (int)
                        courseTableModel
                                .getValueAt(
                                        row,
                                        0
                                );


        Course course =
                courseDAO.getCourseById(
                        courseId
                );


        if (
                course == null
        ) {

            return;
        }


        JDialog dialog =
                new JDialog(
                        this,
                        "Update Course",
                        true
                );


        dialog.setSize(
                500,
                350
        );


        dialog.setLocationRelativeTo(
                this
        );


        JPanel formPanel =
                new JPanel(
                        new GridBagLayout()
                );


        GridBagConstraints gbc =
                new GridBagConstraints();


        gbc.insets =
                new Insets(
                        8,
                        8,
                        8,
                        8
                );


        gbc.fill =
                GridBagConstraints.HORIZONTAL;


        JTextField nameField =
                new JTextField(
                        course.getCourseName(),
                        20
                );


        JTextField durationField =
                new JTextField(
                        course.getDuration(),
                        20
                );


        JTextField feeField =
                new JTextField(
                        String.valueOf(
                                course.getTotalFee()
                        ),
                        20
                );


        addFormRow(
                formPanel,
                gbc,
                0,
                new JLabel("Course Name:"),
                nameField
        );


        addFormRow(
                formPanel,
                gbc,
                1,
                new JLabel("Duration:"),
                durationField
        );


        addFormRow(
                formPanel,
                gbc,
                2,
                new JLabel("Total Fee:"),
                feeField
        );


        JPanel buttonPanel =
                new JPanel();


        JButton updateButton =
                new JButton(
                        "Update Course"
                );


        JButton cancelButton =
                new JButton(
                        "Cancel"
                );


        buttonPanel.add(
                updateButton
        );


        buttonPanel.add(
                cancelButton
        );


        dialog.add(
                formPanel,
                BorderLayout.CENTER
        );


        dialog.add(
                buttonPanel,
                BorderLayout.SOUTH
        );


        updateButton.addActionListener(
                e -> {

                    double fee;


                    try {

                        fee =
                                Double.parseDouble(
                                        feeField
                                                .getText()
                                                .trim()
                                );

                    } catch (
                            NumberFormatException ex
                    ) {

                        JOptionPane.showMessageDialog(
                                dialog,
                                "Enter a valid fee."
                        );

                        return;
                    }


                    course.setCourseName(
                            nameField
                                    .getText()
                                    .trim()
                    );


                    course.setDuration(
                            durationField
                                    .getText()
                                    .trim()
                    );


                    course.setTotalFee(
                            fee
                    );


                    if (
                            courseDAO.updateCourse(
                                    course
                            )
                    ) {

                        JOptionPane.showMessageDialog(
                                dialog,
                                "Course updated successfully!"
                        );


                        dialog.dispose();


                        loadCourses();
                    }
                }
        );


        cancelButton.addActionListener(
                e -> dialog.dispose()
        );


        dialog.setVisible(
                true
        );
    }


    // =========================================================
    // DELETE COURSE
    // =========================================================

    private void deleteSelectedCourse() {

        int row =
                courseTable
                        .getSelectedRow();


        if (
                row == -1
        ) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please select a course first."
            );

            return;
        }


        int courseId =
                (int)
                        courseTableModel
                                .getValueAt(
                                        row,
                                        0
                                );


        int confirmation =
                JOptionPane.showConfirmDialog(
                        this,
                        "Delete this course?",
                        "Confirm Delete",
                        JOptionPane.YES_NO_OPTION
                );


        if (
                confirmation
                        == JOptionPane.YES_OPTION
        ) {

            if (
                    courseDAO.deleteCourse(
                            courseId
                    )
            ) {

                JOptionPane.showMessageDialog(
                        this,
                        "Course deleted successfully!"
                );


                loadCourses();
            }
        }
    }


    // =========================================================
    // ENROLLMENT MANAGEMENT
    // =========================================================

    private void showEnrollmentManagement() {

        JDialog dialog =
                new JDialog(
                        this,
                        "Enrollment Management",
                        true
                );


        dialog.setSize(
                950,
                550
        );


        dialog.setLocationRelativeTo(
                this
        );


        dialog.setLayout(
                new BorderLayout(
                        10,
                        10
                )
        );


        JPanel topPanel =
                new JPanel(
                        new BorderLayout()
                );


        JLabel titleLabel =
                new JLabel(
                        "ENROLLMENT MANAGEMENT"
                );


        titleLabel.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        22
                )
        );


        topPanel.add(
                titleLabel,
                BorderLayout.WEST
        );


        JPanel searchPanel =
                new JPanel();


        JTextField searchField =
                new JTextField(
                        18
                );


        JButton searchButton =
                new JButton(
                        "Search"
                );


        JButton refreshButton =
                new JButton(
                        "Refresh"
                );


        searchPanel.add(
                new JLabel("Search:")
        );


        searchPanel.add(
                searchField
        );


        searchPanel.add(
                searchButton
        );


        searchPanel.add(
                refreshButton
        );


        topPanel.add(
                searchPanel,
                BorderLayout.EAST
        );


        String[] columns = {

                "ID",

                "Student ID",

                "Course ID",

                "Enrollment Date",

                "Status"
        };


        DefaultTableModel enrollmentTableModel =
                new DefaultTableModel(
                        columns,
                        0
                ) {

                    @Override
                    public boolean isCellEditable(
                            int row,
                            int column
                    ) {

                        return false;
                    }
                };


        JTable enrollmentTable =
                new JTable(
                        enrollmentTableModel
                );


        enrollmentTable.setRowHeight(
                25
        );


        JScrollPane scrollPane =
                new JScrollPane(
                        enrollmentTable
                );


        JPanel buttonPanel =
                new JPanel();


        JButton addButton =
                new JButton(
                        "Add Enrollment"
                );


        JButton updateButton =
                new JButton(
                        "Update Enrollment"
                );


        JButton deleteButton =
                new JButton(
                        "Delete Enrollment"
                );


        buttonPanel.add(
                addButton
        );


        buttonPanel.add(
                updateButton
        );


        buttonPanel.add(
                deleteButton
        );


        dialog.add(
                topPanel,
                BorderLayout.NORTH
        );


        dialog.add(
                scrollPane,
                BorderLayout.CENTER
        );


        dialog.add(
                buttonPanel,
                BorderLayout.SOUTH
        );


        Runnable loadEnrollments =
                () -> {

                    enrollmentTableModel
                            .setRowCount(
                                    0
                            );


                    List<Enrollment> enrollments =
                            enrollmentDAO
                                    .getAllEnrollments();


                    for (
                            Enrollment enrollment :
                            enrollments
                    ) {

                        enrollmentTableModel
                                .addRow(
                                        new Object[]{

                                                enrollment
                                                        .getEnrollmentId(),

                                                enrollment
                                                        .getStudentId(),

                                                enrollment
                                                        .getCourseId(),

                                                enrollment
                                                        .getEnrollmentDate(),

                                                enrollment
                                                        .getStatus()
                                        }
                                );
                    }
                };


        loadEnrollments.run();


        searchButton.addActionListener(
                e -> {

                    String keyword =
                            searchField
                                    .getText()
                                    .trim();


                    if (
                            keyword.isEmpty()
                    ) {

                        loadEnrollments.run();

                        return;
                    }


                    enrollmentTableModel
                            .setRowCount(
                                    0
                            );


                    List<Enrollment> results =
                            enrollmentDAO
                                    .searchEnrollments(
                                            keyword
                                    );


                    for (
                            Enrollment enrollment :
                            results
                    ) {

                        enrollmentTableModel
                                .addRow(
                                        new Object[]{

                                                enrollment
                                                        .getEnrollmentId(),

                                                enrollment
                                                        .getStudentId(),

                                                enrollment
                                                        .getCourseId(),

                                                enrollment
                                                        .getEnrollmentDate(),

                                                enrollment
                                                        .getStatus()
                                        }
                                );
                    }
                }
        );


        refreshButton.addActionListener(
                e -> loadEnrollments.run()
        );


        addButton.addActionListener(
                e -> showAddEnrollmentDialog(
                        dialog,
                        loadEnrollments
                )
        );


        updateButton.addActionListener(
                e -> {

                    int row =
                            enrollmentTable
                                    .getSelectedRow();


                    if (
                            row == -1
                    ) {

                        JOptionPane.showMessageDialog(
                                dialog,
                                "Please select an enrollment."
                        );

                        return;
                    }


                    int enrollmentId =
                            (int)
                                    enrollmentTableModel
                                            .getValueAt(
                                                    row,
                                                    0
                                            );


                    showUpdateEnrollmentDialog(
                            dialog,
                            enrollmentId,
                            loadEnrollments
                    );
                }
        );


        deleteButton.addActionListener(
                e -> {

                    int row =
                            enrollmentTable
                                    .getSelectedRow();


                    if (
                            row == -1
                    ) {

                        JOptionPane.showMessageDialog(
                                dialog,
                                "Please select an enrollment."
                        );

                        return;
                    }


                    int enrollmentId =
                            (int)
                                    enrollmentTableModel
                                            .getValueAt(
                                                    row,
                                                    0
                                            );


                    int confirmation =
                            JOptionPane.showConfirmDialog(
                                    dialog,
                                    "Delete this enrollment?",
                                    "Confirm Delete",
                                    JOptionPane.YES_NO_OPTION
                            );


                    if (
                            confirmation
                                    == JOptionPane.YES_OPTION
                    ) {

                        if (
                                enrollmentDAO
                                        .deleteEnrollment(
                                                enrollmentId
                                        )
                        ) {

                            JOptionPane.showMessageDialog(
                                    dialog,
                                    "Enrollment deleted successfully!"
                            );


                            loadEnrollments.run();
                        }
                    }
                }
        );


        dialog.setVisible(
                true
        );
    }


    // =========================================================
    // ADD ENROLLMENT
    // =========================================================

    private void showAddEnrollmentDialog(
            JDialog parent,
            Runnable refresh
    ) {

        JDialog dialog =
                new JDialog(
                        parent,
                        "Add Enrollment",
                        true
                );


        dialog.setSize(
                500,
                350
        );


        dialog.setLocationRelativeTo(
                parent
        );


        JPanel panel =
                new JPanel(
                        new GridBagLayout()
                );


        GridBagConstraints gbc =
                new GridBagConstraints();


        gbc.insets =
                new Insets(
                        10,
                        10,
                        10,
                        10
                );


        gbc.fill =
                GridBagConstraints.HORIZONTAL;


        // -----------------------------------------------------
        // STUDENT DROPDOWN
        // -----------------------------------------------------

        JComboBox<Student> studentComboBox =
                new JComboBox<>();


        List<Student> students =
                studentDAO.getAllStudents();


        for (
                Student student :
                students
        ) {

            studentComboBox.addItem(
                    student
            );
        }


        // -----------------------------------------------------
        // COURSE DROPDOWN
        // -----------------------------------------------------

        JComboBox<Course> courseComboBox =
                new JComboBox<>();


        List<Course> courses =
                courseDAO.getAllCourses();


        for (
                Course course :
                courses
        ) {

            courseComboBox.addItem(
                    course
            );
        }


        // -----------------------------------------------------
        // STATUS
        // -----------------------------------------------------

        JComboBox<String> statusComboBox =
                new JComboBox<>(
                        new String[]{
                                "Active",
                                "Completed",
                                "Cancelled"
                        }
                );


        addFormRow(
                panel,
                gbc,
                0,
                new JLabel("Student:"),
                studentComboBox
        );


        addFormRow(
                panel,
                gbc,
                1,
                new JLabel("Course:"),
                courseComboBox
        );


        addFormRow(
                panel,
                gbc,
                2,
                new JLabel("Status:"),
                statusComboBox
        );


        JPanel buttonPanel =
                new JPanel();


        JButton enrollButton =
                new JButton(
                        "Enroll"
                );


        JButton cancelButton =
                new JButton(
                        "Cancel"
                );


        buttonPanel.add(
                enrollButton
        );


        buttonPanel.add(
                cancelButton
        );


        dialog.add(
                panel,
                BorderLayout.CENTER
        );


        dialog.add(
                buttonPanel,
                BorderLayout.SOUTH
        );


        enrollButton.addActionListener(
                e -> {

                    Student student =
                            (Student)
                                    studentComboBox
                                            .getSelectedItem();


                    Course course =
                            (Course)
                                    courseComboBox
                                            .getSelectedItem();


                    String status =
                            (String)
                                    statusComboBox
                                            .getSelectedItem();


                    if (
                            student == null
                                    || course == null
                    ) {

                        JOptionPane.showMessageDialog(
                                dialog,
                                "Please select a student and course."
                        );

                        return;
                    }


                    boolean duplicate =
                            enrollmentDAO
                                    .isAlreadyEnrolled(
                                            student
                                                    .getStudentId(),
                                            course
                                                    .getCourseId()
                                    );


                    if (
                            duplicate
                    ) {

                        JOptionPane.showMessageDialog(
                                dialog,
                                "Student is already enrolled in this course.",
                                "Duplicate Enrollment",
                                JOptionPane.WARNING_MESSAGE
                        );

                        return;
                    }


                    Enrollment enrollment =
                            new Enrollment(
                                    student
                                            .getStudentId(),

                                    course
                                            .getCourseId(),

                                    LocalDate.now(),

                                    status
                            );


                    boolean added =
                            enrollmentDAO
                                    .addEnrollment(
                                            enrollment
                                    );


                    if (
                            added
                    ) {

                        JOptionPane.showMessageDialog(
                                dialog,
                                "Enrollment added successfully!"
                        );


                        dialog.dispose();


                        refresh.run();

                    } else {

                        JOptionPane.showMessageDialog(
                                dialog,
                                "Failed to add enrollment.",
                                "Error",
                                JOptionPane.ERROR_MESSAGE
                        );
                    }
                }
        );


        cancelButton.addActionListener(
                e -> dialog.dispose()
        );


        dialog.setVisible(
                true
        );
    }


    // =========================================================
    // UPDATE ENROLLMENT
    // =========================================================

    private void showUpdateEnrollmentDialog(
            JDialog parent,
            int enrollmentId,
            Runnable refresh
    ) {

        Enrollment enrollment =
                enrollmentDAO
                        .getEnrollmentById(
                                enrollmentId
                        );


        if (
                enrollment == null
        ) {

            JOptionPane.showMessageDialog(
                    parent,
                    "Enrollment not found."
            );

            return;
        }


        JDialog dialog =
                new JDialog(
                        parent,
                        "Update Enrollment",
                        true
                );


        dialog.setSize(
                500,
                350
        );


        dialog.setLocationRelativeTo(
                parent
        );


        JPanel panel =
                new JPanel(
                        new GridBagLayout()
                );


        GridBagConstraints gbc =
                new GridBagConstraints();


        gbc.insets =
                new Insets(
                        10,
                        10,
                        10,
                        10
                );


        gbc.fill =
                GridBagConstraints.HORIZONTAL;


        JComboBox<Student> studentComboBox =
                new JComboBox<>();


        List<Student> students =
                studentDAO.getAllStudents();


        for (
                Student student :
                students
        ) {

            studentComboBox.addItem(
                    student
            );


            if (
                    student.getStudentId()
                            == enrollment
                            .getStudentId()
            ) {

                studentComboBox
                        .setSelectedItem(
                                student
                        );
            }
        }


        JComboBox<Course> courseComboBox =
                new JComboBox<>();


        List<Course> courses =
                courseDAO.getAllCourses();


        for (
                Course course :
                courses
        ) {

            courseComboBox.addItem(
                    course
            );


            if (
                    course.getCourseId()
                            == enrollment
                            .getCourseId()
            ) {

                courseComboBox
                        .setSelectedItem(
                                course
                        );
            }
        }


        JComboBox<String> statusComboBox =
                new JComboBox<>(
                        new String[]{
                                "Active",
                                "Completed",
                                "Cancelled"
                        }
                );


        statusComboBox.setSelectedItem(
                enrollment.getStatus()
        );


        addFormRow(
                panel,
                gbc,
                0,
                new JLabel("Student:"),
                studentComboBox
        );


        addFormRow(
                panel,
                gbc,
                1,
                new JLabel("Course:"),
                courseComboBox
        );


        addFormRow(
                panel,
                gbc,
                2,
                new JLabel("Status:"),
                statusComboBox
        );


        JPanel buttonPanel =
                new JPanel();


        JButton updateButton =
                new JButton(
                        "Update"
                );


        JButton cancelButton =
                new JButton(
                        "Cancel"
                );


        buttonPanel.add(
                updateButton
        );


        buttonPanel.add(
                cancelButton
        );


        dialog.add(
                panel,
                BorderLayout.CENTER
        );


        dialog.add(
                buttonPanel,
                BorderLayout.SOUTH
        );


        updateButton.addActionListener(
                e -> {

                    Student student =
                            (Student)
                                    studentComboBox
                                            .getSelectedItem();


                    Course course =
                            (Course)
                                    courseComboBox
                                            .getSelectedItem();


                    String status =
                            (String)
                                    statusComboBox
                                            .getSelectedItem();


                    if (
                            student == null
                                    || course == null
                    ) {

                        return;
                    }


                    enrollment.setStudentId(
                            student.getStudentId()
                    );


                    enrollment.setCourseId(
                            course.getCourseId()
                    );


                    enrollment.setStatus(
                            status
                    );


                    boolean updated =
                            enrollmentDAO
                                    .updateEnrollment(
                                            enrollment
                                    );


                    if (
                            updated
                    ) {

                        JOptionPane.showMessageDialog(
                                dialog,
                                "Enrollment updated successfully!"
                        );


                        dialog.dispose();


                        refresh.run();

                    } else {

                        JOptionPane.showMessageDialog(
                                dialog,
                                "Failed to update enrollment."
                        );
                    }
                }
        );


        cancelButton.addActionListener(
                e -> dialog.dispose()
        );


        dialog.setVisible(
                true
        );
    }


    // =========================================================
    // FEE MANAGEMENT
    // =========================================================

    private void showFeeManagement() {

        JDialog dialog =
                new JDialog(
                        this,
                        "Fee Management",
                        true
                );

        dialog.setSize(
                1000,
                600
        );

        dialog.setLocationRelativeTo(
                this
        );

        dialog.setLayout(
                new BorderLayout(
                        10,
                        10
                )
        );


        // -----------------------------------------------------
        // TOP PANEL
        // -----------------------------------------------------

        JPanel topPanel =
                new JPanel(
                        new BorderLayout()
                );

        JLabel titleLabel =
                new JLabel(
                        "FEE MANAGEMENT"
                );

        titleLabel.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        22
                )
        );

        topPanel.add(
                titleLabel,
                BorderLayout.WEST
        );


        JPanel searchPanel =
                new JPanel();

        JTextField searchField =
                new JTextField(
                        18
                );

        JButton searchButton =
                new JButton(
                        "Search"
                );

        JButton refreshButton =
                new JButton(
                        "Refresh"
                );

        searchPanel.add(
                new JLabel("Search:")
        );

        searchPanel.add(
                searchField
        );

        searchPanel.add(
                searchButton
        );

        searchPanel.add(
                refreshButton
        );

        topPanel.add(
                searchPanel,
                BorderLayout.EAST
        );


        // -----------------------------------------------------
        // TABLE
        // -----------------------------------------------------

        String[] columns = {
                "ID",
                "Student ID",
                "Course ID",
                "Amount Paid",
                "Payment Date",
                "Payment Method"
        };

        DefaultTableModel feeTableModel =
                new DefaultTableModel(
                        columns,
                        0
                ) {

                    @Override
                    public boolean isCellEditable(
                            int row,
                            int column
                    ) {
                        return false;
                    }
                };


        JTable feeTable =
                new JTable(
                        feeTableModel
                );

        feeTable.setRowHeight(
                25
        );


        JScrollPane scrollPane =
                new JScrollPane(
                        feeTable
                );


        // -----------------------------------------------------
        // BUTTON PANEL
        // -----------------------------------------------------

        JPanel buttonPanel =
                new JPanel();

        JButton addButton =
                new JButton(
                        "Add Fee"
                );

        JButton updateButton =
                new JButton(
                        "Update Fee"
                );

        JButton deleteButton =
                new JButton(
                        "Delete Fee"
                );

        buttonPanel.add(
                addButton
        );

        buttonPanel.add(
                updateButton
        );

        buttonPanel.add(
                deleteButton
        );


        dialog.add(
                topPanel,
                BorderLayout.NORTH
        );

        dialog.add(
                scrollPane,
                BorderLayout.CENTER
        );

        dialog.add(
                buttonPanel,
                BorderLayout.SOUTH
        );


        // -----------------------------------------------------
        // LOAD FEES
        // -----------------------------------------------------

        Runnable loadFees =
                () -> {

                    feeTableModel.setRowCount(
                            0
                    );

                    List<Fee> fees =
                            feeDAO.getAllFees();

                    for (
                            Fee fee :
                            fees
                    ) {

                        feeTableModel.addRow(
                                new Object[]{
                                        fee.getFeeId(),
                                        fee.getStudentId(),
                                        fee.getCourseId(),
                                        String.format(
                                                "₹%.2f",
                                                fee.getAmountPaid()
                                        ),
                                        fee.getPaymentDate(),
                                        fee.getPaymentMethod()
                                }
                        );
                    }
                };


        loadFees.run();


        // -----------------------------------------------------
        // SEARCH
        // -----------------------------------------------------

        searchButton.addActionListener(
                e -> {

                    String keyword =
                            searchField
                                    .getText()
                                    .trim();

                    if (
                            keyword.isEmpty()
                    ) {

                        loadFees.run();

                        return;
                    }


                    feeTableModel.setRowCount(
                            0
                    );


                    List<Fee> results =
                            feeDAO.searchFees(
                                    keyword
                            );


                    for (
                            Fee fee :
                            results
                    ) {

                        feeTableModel.addRow(
                                new Object[]{
                                        fee.getFeeId(),
                                        fee.getStudentId(),
                                        fee.getCourseId(),
                                        String.format(
                                                "₹%.2f",
                                                fee.getAmountPaid()
                                        ),
                                        fee.getPaymentDate(),
                                        fee.getPaymentMethod()
                                }
                        );
                    }
                }
        );


        // -----------------------------------------------------
        // REFRESH
        // -----------------------------------------------------

        refreshButton.addActionListener(
                e -> loadFees.run()
        );


        // -----------------------------------------------------
        // ADD FEE
        // -----------------------------------------------------

        addButton.addActionListener(
                e -> showAddFeeDialog(
                        dialog,
                        loadFees
                )
        );


        // -----------------------------------------------------
        // UPDATE FEE
        // -----------------------------------------------------

        updateButton.addActionListener(
                e -> {

                    int row =
                            feeTable
                                    .getSelectedRow();


                    if (
                            row == -1
                    ) {

                        JOptionPane.showMessageDialog(
                                dialog,
                                "Please select a fee record."
                        );

                        return;
                    }


                    int feeId =
                            (int)
                                    feeTableModel
                                            .getValueAt(
                                                    row,
                                                    0
                                            );


                    showUpdateFeeDialog(
                            dialog,
                            feeId,
                            loadFees
                    );
                }
        );


        // -----------------------------------------------------
        // DELETE FEE
        // -----------------------------------------------------

        deleteButton.addActionListener(
                e -> {

                    int row =
                            feeTable
                                    .getSelectedRow();


                    if (
                            row == -1
                    ) {

                        JOptionPane.showMessageDialog(
                                dialog,
                                "Please select a fee record."
                        );

                        return;
                    }


                    int feeId =
                            (int)
                                    feeTableModel
                                            .getValueAt(
                                                    row,
                                                    0
                                            );


                    int confirmation =
                            JOptionPane.showConfirmDialog(
                                    dialog,
                                    "Delete this fee record?",
                                    "Confirm Delete",
                                    JOptionPane.YES_NO_OPTION
                            );


                    if (
                            confirmation
                                    == JOptionPane.YES_OPTION
                    ) {

                        if (
                                feeDAO.deleteFee(
                                        feeId
                                )
                        ) {

                            JOptionPane.showMessageDialog(
                                    dialog,
                                    "Fee deleted successfully!"
                            );

                            loadFees.run();

                        } else {

                            JOptionPane.showMessageDialog(
                                    dialog,
                                    "Failed to delete fee.",
                                    "Error",
                                    JOptionPane.ERROR_MESSAGE
                            );
                        }
                    }
                }
        );


        dialog.setVisible(
                true
        );
    }


    // =========================================================
    // ADD FEE
    // =========================================================

    private void showAddFeeDialog(
            JDialog parent,
            Runnable refresh
    ) {

        JDialog dialog =
                new JDialog(
                        parent,
                        "Add Fee",
                        true
                );

        dialog.setSize(
                500,
                400
        );

        dialog.setLocationRelativeTo(
                parent
        );


        JPanel panel =
                new JPanel(
                        new GridBagLayout()
                );

        GridBagConstraints gbc =
                new GridBagConstraints();

        gbc.insets =
                new Insets(
                        10,
                        10,
                        10,
                        10
                );

        gbc.fill =
                GridBagConstraints.HORIZONTAL;


        // -----------------------------------------------------
        // STUDENT
        // -----------------------------------------------------

        JComboBox<Student> studentComboBox =
                new JComboBox<>();

        List<Student> students =
                studentDAO.getAllStudents();

        for (
                Student student :
                students
        ) {

            studentComboBox.addItem(
                    student
            );
        }


        // -----------------------------------------------------
        // COURSE
        // -----------------------------------------------------

        JComboBox<Course> courseComboBox =
                new JComboBox<>();

        List<Course> courses =
                courseDAO.getAllCourses();

        for (
                Course course :
                courses
        ) {

            courseComboBox.addItem(
                    course
            );
        }


        // -----------------------------------------------------
        // AMOUNT
        // -----------------------------------------------------

        JTextField amountField =
                new JTextField(
                        20
                );


        // -----------------------------------------------------
        // PAYMENT DATE
        // -----------------------------------------------------

        JTextField dateField =
                new JTextField(
                        LocalDate.now().toString(),
                        20
                );


        // -----------------------------------------------------
        // PAYMENT METHOD
        // -----------------------------------------------------

        JComboBox<String> paymentMethodComboBox =
                new JComboBox<>(
                        new String[]{
                                "Cash",
                                "UPI",
                                "Credit Card",
                                "Debit Card",
                                "Bank Transfer"
                        }
                );


        addFormRow(
                panel,
                gbc,
                0,
                new JLabel("Student:"),
                studentComboBox
        );

        addFormRow(
                panel,
                gbc,
                1,
                new JLabel("Course:"),
                courseComboBox
        );

        addFormRow(
                panel,
                gbc,
                2,
                new JLabel("Amount Paid:"),
                amountField
        );

        addFormRow(
                panel,
                gbc,
                3,
                new JLabel("Payment Date:"),
                dateField
        );

        addFormRow(
                panel,
                gbc,
                4,
                new JLabel("Payment Method:"),
                paymentMethodComboBox
        );


        JPanel buttonPanel =
                new JPanel();

        JButton saveButton =
                new JButton(
                        "Save Fee"
                );

        JButton cancelButton =
                new JButton(
                        "Cancel"
                );

        buttonPanel.add(
                saveButton
        );

        buttonPanel.add(
                cancelButton
        );


        dialog.add(
                panel,
                BorderLayout.CENTER
        );

        dialog.add(
                buttonPanel,
                BorderLayout.SOUTH
        );


        saveButton.addActionListener(
                e -> {

                    Student student =
                            (Student)
                                    studentComboBox
                                            .getSelectedItem();

                    Course course =
                            (Course)
                                    courseComboBox
                                            .getSelectedItem();


                    if (
                            student == null
                                    || course == null
                    ) {

                        JOptionPane.showMessageDialog(
                                dialog,
                                "Please select a student and course."
                        );

                        return;
                    }


                    double amount;

                    try {

                        amount =
                                Double.parseDouble(
                                        amountField
                                                .getText()
                                                .trim()
                                );

                    } catch (
                            NumberFormatException ex
                    ) {

                        JOptionPane.showMessageDialog(
                                dialog,
                                "Enter a valid amount."
                        );

                        return;
                    }


                    if (
                            amount <= 0
                    ) {

                        JOptionPane.showMessageDialog(
                                dialog,
                                "Amount must be greater than zero."
                        );

                        return;
                    }


                    LocalDate paymentDate;

                    try {

                        paymentDate =
                                LocalDate.parse(
                                        dateField
                                                .getText()
                                                .trim()
                                );

                    } catch (
                            DateTimeParseException ex
                    ) {

                        JOptionPane.showMessageDialog(
                                dialog,
                                "Date must be YYYY-MM-DD."
                        );

                        return;
                    }


                    String paymentMethod =
                            (String)
                                    paymentMethodComboBox
                                            .getSelectedItem();


                    Fee fee =
                            new Fee(
                                    student.getStudentId(),
                                    course.getCourseId(),
                                    amount,
                                    paymentDate,
                                    paymentMethod
                            );


                    boolean added =
                            feeDAO.addFee(
                                    fee
                            );


                    if (
                            added
                    ) {

                        JOptionPane.showMessageDialog(
                                dialog,
                                "Fee added successfully!"
                        );

                        dialog.dispose();

                        refresh.run();

                    } else {

                        JOptionPane.showMessageDialog(
                                dialog,
                                "Failed to add fee.",
                                "Error",
                                JOptionPane.ERROR_MESSAGE
                        );
                    }
                }
        );


        cancelButton.addActionListener(
                e -> dialog.dispose()
        );


        dialog.setVisible(
                true
        );
    }


    // =========================================================
    // UPDATE FEE
    // =========================================================

    private void showUpdateFeeDialog(
            JDialog parent,
            int feeId,
            Runnable refresh
    ) {

        Fee fee =
                feeDAO.getFeeById(
                        feeId
                );


        if (
                fee == null
        ) {

            JOptionPane.showMessageDialog(
                    parent,
                    "Fee record not found."
            );

            return;
        }


        JDialog dialog =
                new JDialog(
                        parent,
                        "Update Fee",
                        true
                );

        dialog.setSize(
                500,
                400
        );

        dialog.setLocationRelativeTo(
                parent
        );


        JPanel panel =
                new JPanel(
                        new GridBagLayout()
                );

        GridBagConstraints gbc =
                new GridBagConstraints();

        gbc.insets =
                new Insets(
                        10,
                        10,
                        10,
                        10
                );

        gbc.fill =
                GridBagConstraints.HORIZONTAL;


        JComboBox<Student> studentComboBox =
                new JComboBox<>();

        List<Student> students =
                studentDAO.getAllStudents();

        for (
                Student student :
                students
        ) {

            studentComboBox.addItem(
                    student
            );


            if (
                    student.getStudentId()
                            == fee.getStudentId()
            ) {

                studentComboBox
                        .setSelectedItem(
                                student
                        );
            }
        }


        JComboBox<Course> courseComboBox =
                new JComboBox<>();

        List<Course> courses =
                courseDAO.getAllCourses();

        for (
                Course course :
                courses
        ) {

            courseComboBox.addItem(
                    course
            );


            if (
                    course.getCourseId()
                            == fee.getCourseId()
            ) {

                courseComboBox
                        .setSelectedItem(
                                course
                        );
            }
        }


        JTextField amountField =
                new JTextField(
                        String.valueOf(
                                fee.getAmountPaid()
                        ),
                        20
                );


        JTextField dateField =
                new JTextField(
                        fee.getPaymentDate()
                                != null
                                ? fee.getPaymentDate()
                                        .toString()
                                : LocalDate.now()
                                        .toString(),
                        20
                );


        JComboBox<String> paymentMethodComboBox =
                new JComboBox<>(
                        new String[]{
                                "Cash",
                                "UPI",
                                "Credit Card",
                                "Debit Card",
                                "Bank Transfer"
                        }
                );


        paymentMethodComboBox
                .setSelectedItem(
                        fee.getPaymentMethod()
                );


        addFormRow(
                panel,
                gbc,
                0,
                new JLabel("Student:"),
                studentComboBox
        );

        addFormRow(
                panel,
                gbc,
                1,
                new JLabel("Course:"),
                courseComboBox
        );

        addFormRow(
                panel,
                gbc,
                2,
                new JLabel("Amount Paid:"),
                amountField
        );

        addFormRow(
                panel,
                gbc,
                3,
                new JLabel("Payment Date:"),
                dateField
        );

        addFormRow(
                panel,
                gbc,
                4,
                new JLabel("Payment Method:"),
                paymentMethodComboBox
        );


        JPanel buttonPanel =
                new JPanel();

        JButton updateButton =
                new JButton(
                        "Update Fee"
                );

        JButton cancelButton =
                new JButton(
                        "Cancel"
                );

        buttonPanel.add(
                updateButton
        );

        buttonPanel.add(
                cancelButton
        );


        dialog.add(
                panel,
                BorderLayout.CENTER
        );

        dialog.add(
                buttonPanel,
                BorderLayout.SOUTH
        );


        updateButton.addActionListener(
                e -> {

                    Student student =
                            (Student)
                                    studentComboBox
                                            .getSelectedItem();

                    Course course =
                            (Course)
                                    courseComboBox
                                            .getSelectedItem();


                    if (
                            student == null
                                    || course == null
                    ) {

                        JOptionPane.showMessageDialog(
                                dialog,
                                "Please select a student and course."
                        );

                        return;
                    }


                    double amount;

                    try {

                        amount =
                                Double.parseDouble(
                                        amountField
                                                .getText()
                                                .trim()
                                );

                    } catch (
                            NumberFormatException ex
                    ) {

                        JOptionPane.showMessageDialog(
                                dialog,
                                "Enter a valid amount."
                        );

                        return;
                    }


                    if (
                            amount <= 0
                    ) {

                        JOptionPane.showMessageDialog(
                                dialog,
                                "Amount must be greater than zero."
                        );

                        return;
                    }


                    LocalDate paymentDate;

                    try {

                        paymentDate =
                                LocalDate.parse(
                                        dateField
                                                .getText()
                                                .trim()
                                );

                    } catch (
                            DateTimeParseException ex
                    ) {

                        JOptionPane.showMessageDialog(
                                dialog,
                                "Date must be YYYY-MM-DD."
                        );

                        return;
                    }


                    String paymentMethod =
                            (String)
                                    paymentMethodComboBox
                                            .getSelectedItem();


                    fee.setStudentId(
                            student.getStudentId()
                    );

                    fee.setCourseId(
                            course.getCourseId()
                    );

                    fee.setAmountPaid(
                            amount
                    );

                    fee.setPaymentDate(
                            paymentDate
                    );

                    fee.setPaymentMethod(
                            paymentMethod
                    );


                    boolean updated =
                            feeDAO.updateFee(
                                    fee
                            );


                    if (
                            updated
                    ) {

                        JOptionPane.showMessageDialog(
                                dialog,
                                "Fee updated successfully!"
                        );

                        dialog.dispose();

                        refresh.run();

                    } else {

                        JOptionPane.showMessageDialog(
                                dialog,
                                "Failed to update fee.",
                                "Error",
                                JOptionPane.ERROR_MESSAGE
                        );
                    }
                }
        );


        cancelButton.addActionListener(
                e -> dialog.dispose()
        );


        dialog.setVisible(
                true
        );
    }


    // =========================================================
    // FORM ROW HELPER
    // =========================================================

    private void addFormRow(
            JPanel panel,
            GridBagConstraints gbc,
            int row,
            JLabel label,
            JComponent component
    ) {

        gbc.gridx = 0;

        gbc.gridy = row;

        gbc.weightx = 0;


        panel.add(
                label,
                gbc
        );


        gbc.gridx = 1;

        gbc.weightx = 1;


        panel.add(
                component,
                gbc
        );
    }

    // =========================================================
    // REPORT MANAGEMENT
    // =========================================================

    private void showReportManagement() {

        JDialog dialog =
                new JDialog(
                        this,
                        "Reports",
                        true
                );

        dialog.setSize(
                1100,
                650
        );

        dialog.setLocationRelativeTo(
                this
        );

        dialog.setLayout(
                new BorderLayout(
                        10,
                        10
                )
        );

        JLabel titleLabel =
                new JLabel(
                        "STUDENT MANAGEMENT REPORTS",
                        SwingConstants.CENTER
                );

        titleLabel.setFont(
                new Font(
                        "Arial",
                        Font.BOLD,
                        24
                )
        );

        dialog.add(
                titleLabel,
                BorderLayout.NORTH
        );

        DefaultTableModel reportTableModel =
                new DefaultTableModel(
                        new String[]{"Report"},
                        0
                ) {
                    @Override
                    public boolean isCellEditable(
                            int row,
                            int column
                    ) {
                        return false;
                    }
                };

        JTable reportTable =
                new JTable(
                        reportTableModel
                );

        reportTable.setRowHeight(25);

        JScrollPane scrollPane =
                new JScrollPane(
                        reportTable
                );

        dialog.add(
                scrollPane,
                BorderLayout.CENTER
        );

        JPanel buttonPanel =
                new JPanel(
                        new FlowLayout(
                                FlowLayout.CENTER,
                                8,
                                8
                        )
                );

        JButton summaryButton =
                new JButton("Summary Report");

        JButton studentButton =
                new JButton("Student Report");

        JButton courseButton =
                new JButton("Course Report");

        JButton enrollmentButton =
                new JButton("Enrollment Report");

        JButton feeReportButton =
                new JButton("Fee Report");

        JButton clearButton =
                new JButton("Clear");

        JButton closeButton =
                new JButton("Close");

        buttonPanel.add(summaryButton);
        buttonPanel.add(studentButton);
        buttonPanel.add(courseButton);
        buttonPanel.add(enrollmentButton);
        buttonPanel.add(feeReportButton);
        buttonPanel.add(clearButton);
        buttonPanel.add(closeButton);

        dialog.add(
                buttonPanel,
                BorderLayout.SOUTH
        );

        summaryButton.addActionListener(e -> {

            reportTableModel.setRowCount(0);
            reportTableModel.setColumnIdentifiers(
                    new String[]{"Metric", "Value"}
            );

            try {
                Report report =
                        reportDAO.getSummaryReport();

                reportTableModel.addRow(
                        new Object[]{
                                "Total Students",
                                report.getTotalStudents()
                        }
                );

                reportTableModel.addRow(
                        new Object[]{
                                "Total Courses",
                                report.getTotalCourses()
                        }
                );

                reportTableModel.addRow(
                        new Object[]{
                                "Total Enrollments",
                                report.getTotalEnrollments()
                        }
                );

                reportTableModel.addRow(
                        new Object[]{
                                "Total Fees Collected",
                                String.format(
                                        "₹%.2f",
                                        report.getTotalFeesCollected()
                                )
                        }
                );

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(
                        dialog,
                        "Unable to generate summary report.\n"
                                + ex.getMessage(),
                        "Report Error",
                        JOptionPane.ERROR_MESSAGE
                );
            }
        });

        studentButton.addActionListener(e -> {

            reportTableModel.setRowCount(0);
            reportTableModel.setColumnIdentifiers(
                    new String[]{
                            "Student ID",
                            "Name",
                            "Email",
                            "Phone",
                            "Gender",
                            "Date of Birth",
                            "Address",
                            "Admission Date"
                    }
            );

            try {
                List<Object[]> rows =
                        reportDAO.getStudentReport();

                for (Object[] row : rows) {
                    reportTableModel.addRow(row);
                }

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(
                        dialog,
                        "Unable to generate student report.\n"
                                + ex.getMessage(),
                        "Report Error",
                        JOptionPane.ERROR_MESSAGE
                );
            }
        });

        courseButton.addActionListener(e -> {

            reportTableModel.setRowCount(0);
            reportTableModel.setColumnIdentifiers(
                    new String[]{
                            "Course ID",
                            "Course Name",
                            "Duration",
                            "Total Fee"
                    }
            );

            try {
                List<Object[]> rows =
                        reportDAO.getCourseReport();

                for (Object[] row : rows) {
                    reportTableModel.addRow(row);
                }

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(
                        dialog,
                        "Unable to generate course report.\n"
                                + ex.getMessage(),
                        "Report Error",
                        JOptionPane.ERROR_MESSAGE
                );
            }
        });

        enrollmentButton.addActionListener(e -> {

            reportTableModel.setRowCount(0);
            reportTableModel.setColumnIdentifiers(
                    new String[]{
                            "Enrollment ID",
                            "Student ID",
                            "Student Name",
                            "Course ID",
                            "Course Name",
                            "Enrollment Date",
                            "Status"
                    }
            );

            try {
                List<Object[]> rows =
                        reportDAO.getEnrollmentReport();

                for (Object[] row : rows) {
                    reportTableModel.addRow(row);
                }

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(
                        dialog,
                        "Unable to generate enrollment report.\n"
                                + ex.getMessage(),
                        "Report Error",
                        JOptionPane.ERROR_MESSAGE
                );
            }
        });

        feeReportButton.addActionListener(e -> {

            reportTableModel.setRowCount(0);
            reportTableModel.setColumnIdentifiers(
                    new String[]{
                            "Fee ID",
                            "Student ID",
                            "Student Name",
                            "Course ID",
                            "Course Name",
                            "Amount Paid",
                            "Payment Date",
                            "Payment Method"
                    }
            );

            try {
                List<Object[]> rows =
                        reportDAO.getFeeReport();

                for (Object[] row : rows) {
                    reportTableModel.addRow(row);
                }

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(
                        dialog,
                        "Unable to generate fee report.\n"
                                + ex.getMessage(),
                        "Report Error",
                        JOptionPane.ERROR_MESSAGE
                );
            }
        });

        clearButton.addActionListener(e -> {
            reportTableModel.setRowCount(0);
            reportTableModel.setColumnIdentifiers(
                    new String[]{"Report"}
            );
        });

        closeButton.addActionListener(
                e -> dialog.dispose()
        );

        dialog.setVisible(true);
    }

}

