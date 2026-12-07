///*
// * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
// * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
// */
//package studentmanagementsystem;
//
///**
// *
// * @author User
// */
//public class StudentManagementSystem {
//    /**
//     * @param args the command line arguments
//     */
//   public static Student[] students = {
//        // ---- Batch 105 ----
//        new Student("PR24105001", "199501012345", "Gunawardena Weerasinghe", 85, 66, "1995-01-01", "Dambulla"),
//        new Student("PR24105002", "199503153872", "Senanayake Silva", 39, 45, "1995-03-15", "Batticaloa"),
//        new Student("PR24105003", "199506202198", "Silva Kumara", -1, 93, "1995-06-20", "Puttalam"),
//        new Student("PR24105004", "199509102983", "Kumara Herath", 72, 58, "1995-09-10", "Kalutara"),
//        new Student("PR24105005", "199511258739", "Rathnayake Herath", 44, -1, "1995-11-25", "Kotte"),
//        new Student("PR24105006", "199512303498", "Wijesinghe Bandara", 91, 37, "1995-12-30", "Hambantota"),
//        new Student("PR24105007", "199502183764", "Rajapaksha Herath", 60, 88, "1995-02-18", "Nuwara Eliya"),
//        new Student("PR24105008", "199504223198", "Senanayake Karunaratne", 38, 21, "1995-04-22", "Kilinochchi"),
//        new Student("PR24105009", "199508153210", "Karunaratne Jayasinghe", 95, 79, "1995-08-15", "Monaragala"),
//        new Student("PR24105010", "199510293417", "Gunawardena Silva", 49, 40, "1995-10-29", "Kotte"),
//        new Student("OR24105011", "199601102375", "Weerasinghe Rajapaksha", -1, 76, "1996-01-10", "Gampaha"),
//        new Student("OR24105012", "199604182938", "Silva Rathnayake", 67, 54, "1996-04-18", "Puttalam"),
//        new Student("OR24105013", "199606243879", "Fernando Perera", 23, -1, "1996-06-24", "Ampara"),
//        new Student("OR24105014", "199608142178", "Kumara Abeysekera", 58, 69, "1996-08-14", "Jaffna"),
//        new Student("OR24105015", "199610312475", "Ekanayake Rathnayake", 88, 92, "1996-10-31", "Gampaha"),
//        new Student("PR24105016", "199611173452", "Herath Gunawardena", 81, 25, "1996-11-17", "Chilaw"),
//        new Student("PR24105017", "199603293481", "Abeysekera Silva", 73, 84, "1996-03-29", "Badulla"),
//        new Student("PR24105018", "199605083217", "Weerasinghe Silva", 29, 33, "1996-05-08", "Gampaha"),
//        new Student("OR24105019", "199607232198", "Jayasinghe Dias", 62, 60, "1996-07-23", "Kotte"),
//        new Student("OR24105020", "199609192375", "Bandara Rathnayake", -1, 71, "1996-09-19", "Matara"),
//        new Student("PR24105021", "199701212483", "Silva Perera", 79, 59, "1997-01-21", "Monaragala"),
//        new Student("PR24105022", "199703132487", "De Silva Dias", 53, -1, "1997-03-13", "Kotte"),
//        new Student("OR24105023", "199706253478", "Abeysekera Jayasinghe", 94, 98, "1997-06-25", "Chilaw"),
//        new Student("OR24105024", "199708083298", "Rajapaksha Senanayake", 47, 27, "1997-08-08", "Anuradhapura"),
//        new Student("PR24105025", "199710243651", "Kumara Karunaratne", 35, 48, "1997-10-24", "Ratnapura"),
//        // ---- Batch 106 ----
//        new Student("PR24106001", "199712152983", "Silva Abeysekera", 93, 35, "1997-12-15", "Vavuniya"),
//        new Student("PR24106002", "199702182734", "Jayasinghe Bandara", 15, 91, "1997-02-18", "Moratuwa"),
//        new Student("PR24106003", "199704293187", "Rathnayake Kumara", -1, 60, "1997-04-29", "Ampara"),
//        new Student("PR24106004", "199705142375", "Weerasinghe Rajapaksha", 82, -1, "1997-05-14", "Monaragala"),
//        new Student("PR24106005", "199709083751", "Senanayake Herath", 45, 72, "1997-09-08", "Kalutara"),
//        new Student("PR24106006", "199801032874", "Perera Ekanayake", 88, 49, "1998-01-03", "Vavuniya"),
//        new Student("PR24106007", "199803232871", "Herath Jayasinghe", 23, 26, "1998-03-23", "Homagama"),
//        new Student("PR24106008", "199806193428", "Kumara Gunawardena", 79, 80, "1998-06-19", "Kotte"),
//        new Student("PR24106009", "199808013764", "Abeysekera Silva", 37, 14, "1998-08-01", "Vavuniya"),
//        new Student("PR24106010", "199810242374", "Dias Fernando", -1, 89, "1998-10-24", "Gampaha"),
//        new Student("OR24106011", "199812302984", "Karunaratne Weerasinghe", 68, 67, "1998-12-30", "Kotte"),
//        new Student("OR24106012", "199802152348", "Ekanayake Bandara", 100, -1, "1998-02-15", "Matale"),
//        new Student("OR24106013", "199805213471", "Rajapaksha Kumara", 59, 31, "1998-05-21", "Gampaha"),
//        new Student("OR24106014", "199807172398", "Silva De Silva", 29, 94, "1998-07-17", "Galle"),
//        new Student("OR24106015", "199811283472", "Gunawardena Rathnayake", 92, 53, "1998-11-28", "Matale"),
//        new Student("PR24106016", "199901122471", "Bandara Karunaratne", 12, 78, "1999-01-12", "Kandy"),
//        new Student("PR24106017", "199903052984", "Fernando Perera", 77, 5, "1999-03-05", "Hambantota"),
//        new Student("PR24106018", "199906213874", "De Silva Silva", 38, 90, "1999-06-21", "Mannar"),
//        new Student("OR24106019", "199908093412", "Rajapaksha Gunawardena", 66, 24, "1999-08-09", "Vavuniya"),
//        new Student("OR24106020", "199910273894", "Herath Weerasinghe", 9, 86, "1999-10-27", "Kotte"),
//        new Student("PR24106021", "199912153482", "Karunaratne Dias", 84, 39, "1999-12-15", "Anuradhapura"),
//        new Student("PR24106022", "199902202394", "Jayasinghe Silva", 51, -1, "1999-02-20", "Ampara"),
//        new Student("OR24106023", "199904163874", "Senanayake Abeysekera", 32, 61, "1999-04-16", "Matale"),
//        new Student("OR24106024", "199907293481", "Silva Jayasinghe", -1, 73, "1999-07-29", "Nuwara Eliya"),
//        new Student("PR24106025", "199911083479", "Rathnayake Kumara", 97, 100, "1999-11-08", "Chilaw"),
//        // ---- Batch 107 ----
//        new Student("PR24107001", "200001112374", "Gunawardena Kumara", 95, 38, "2000-01-11", "Panadura"),
//        new Student("PR24107002", "200003143478", "Rajapaksha Silva", -1, 91, "2000-03-14", "Ratnapura"),
//        new Student("PR24107003", "200006293874", "Perera Jayasinghe", 63, -1, "2000-06-29", "Kalutara"),
//        new Student("PR24107004", "200008103471", "Silva Ekanayake", 88, 74, "2000-08-10", "Panadura"),
//        new Student("PR24107005", "200010252984", "Dias Senanayake", 32, 55, "2000-10-25", "Kilinochchi"),
//        new Student("PR24107006", "200012043894", "Herath Abeysekera", 76, 82, "2000-12-04", "Badulla"),
//        new Student("PR24107007", "200002193874", "Rathnayake Fernando", 97, 66, "2000-02-19", "Hambantota"),
//        new Student("PR24107008", "200004212374", "Kumara Herath", 54, 49, "2000-04-21", "Moratuwa"),
//        new Student("PR24107009", "200005183492", "Weerasinghe Silva", -1, 99, "2000-05-18", "Ampara"),
//        new Student("PR24107010", "200007153871", "Senanayake Karunaratne", 23, 13, "2000-07-15", "Ampara"),
//        new Student("OR24107011", "200101232984", "Abeysekera Silva", 90, 80, "2001-01-23", "Chilaw"),
//        new Student("OR24107012", "200103083471", "Bandara Gunawardena", 35, 70, "2001-03-08", "Trincomalee"),
//        new Student("OR24107013", "200106273894", "Karunaratne Weerasinghe", 81, 93, "2001-06-27", "Ratnapura"),
//        new Student("OR24107014", "200108123984", "Perera Herath", 61, 36, "2001-08-12", "Ampara"),
//        new Student("OR24107015", "200110043728", "Fernando Dias", 44, 59, "2001-10-04", "Gampaha"),
//        new Student("PR24107016", "200112213874", "Weerasinghe Gunawardena", 67, 85, "2001-12-21", "Jaffna"),
//        new Student("PR24107017", "200102253471", "Rathnayake Kumara", 100, 47, "2001-02-25", "Negombo"),
//        new Student("PR24107018", "200104103874", "Senanayake Fernando", 17, 90, "2001-04-10", "Batticaloa"),
//        new Student("OR24107019", "200105293784", "Silva Bandara", 85, -1, "2001-05-29", "Colombo"),
//        new Student("OR24107020", "200107202983", "Herath Rajapaksha", 29, 22, "2001-07-20", "Badulla"),
//        new Student("PR24107021", "200201013874", "Kumara Jayasinghe", 70, 77, "2002-01-01", "Avissawella"),
//        new Student("PR24107022", "200203253471", "Abeysekera Perera", 42, 34, "2002-03-25", "Nuwara Eliya"),
//        new Student("OR24107023", "200206143874", "Rathnayake Jayasinghe", -1, 63, "2002-06-14", "Monaragala"),
//        new Student("OR24107024", "200208083471", "Kumara Weerasinghe", 60, 100, "2002-08-08", "Matale"),
//        new Student("PR24107025", "200210293874", "Rajapaksha Ekanayake", 86, 29, "2002-10-29", "Kurunegala"),
//        // ---- Batch 108 ----
//        new Student("PR24108001", "200212183471", "Fernando Rajapaksha", 86, 79, "2002-12-18", "Kalutara"),
//        new Student("PR24108002", "200202103874", "Silva Gunawardena", 57, 62, "2002-02-10", "Kegalle"),
//        new Student("PR24108003", "200204123894", "Perera Wijesinghe", 91, 87, "2002-04-12", "Nuwara Eliya"),
//        new Student("PR24108004", "200205283471", "Herath Abeysekera", 35, -1, "2002-05-28", "Chilaw"),
//        new Student("PR24108005", "200207153874", "Rajapaksha Ekanayake", -1, 54, "2002-07-15", "Hambantota"),
//        new Student("PR24108006", "200301093874", "Karunaratne Silva", 76, 46, "2003-01-09", "Dambulla"),
//        new Student("PR24108007", "200303283471", "Weerasinghe Fernando", 48, 99, "2003-03-28", "Homagama"),
//        new Student("PR24108008", "200306153874", "Silva Bandara", 94, 39, "2003-06-15", "Kotte"),
//        new Student("PR24108009", "200308123471", "Abeysekera Weerasinghe", 23, 70, "2003-08-12", "Kalutara"),
//        new Student("PR24108010", "200310083874", "Kumara Karunaratne", 69, -1, "2003-10-08", "Jaffna"),
//        new Student("OR24108011", "200312243471", "Dias Rajapaksha", -1, 75, "2003-12-24", "Puttalam"),
//        new Student("OR24108012", "200302273874", "Herath Perera", 80, 83, "2003-02-27", "Puttalam"),
//        new Student("OR24108013", "200304203471", "Rathnayake Gunawardena", 55, 58, "2003-04-20", "Polonnaruwa"),
//        new Student("OR24108014", "200305123874", "Ekanayake Jayasinghe", 88, 92, "2003-05-12", "Ratnapura"),
//        new Student("OR24108015", "200307213471", "Gunawardena Silva", 32, 30, "2003-07-21", "Hambantota"),
//        new Student("PR24108016", "200401153874", "Rajapaksha Perera", 100, 91, "2004-01-15", "Negombo"),
//        new Student("PR24108017", "200403123471", "Karunaratne Jayasinghe", 67, 40, "2004-03-12", "Kilinochchi"),
//        new Student("PR24108018", "200406293874", "Weerasinghe Abeysekera", 43, 63, "2004-06-29", "Gampaha"),
//        new Student("OR24108019", "200408083471", "Rathnayake Fernando", -1, 95, "2004-08-08", "Kalutara"),
//        new Student("OR24108020", "200410213874", "Kumara Herath", 90, 68, "2004-10-21", "Moratuwa"),
//        new Student("PR24108021", "200412153471", "Silva Weerasinghe", 60, -1, "2004-12-15", "Batticaloa"),
//        new Student("PR24108022", "200402203874", "Herath Karunaratne", 77, 66, "2004-02-20", "Mannar"),
//        new Student("OR24108023", "200404273471", "Abeysekera Silva", 25, 21, "2004-04-27", "Matale"),
//        new Student("OR24108024", "200405143874", "Gunawardena Ekanayake", 71, 88, "2004-05-14", "Vavuniya"),
//        new Student("PR24108025", "200407183471", "Weerasinghe Kumara", 84, 37, "2004-07-18", "Monaragala"),
//        // ---- Batch 109 ----
//        new Student("PR24109001", "200501023874", "Weerasinghe Kumara", 92, 67, "2005-01-02", "Galle"),
//        new Student("PR24109002", "200503193471", "Rajapaksha Abeysekera", 68, 91, "2005-03-19", "Moratuwa"),
//        new Student("PR24109003", "200506153874", "Gunawardena Perera", 59, 85, "2005-06-15", "Jaffna"),
//        new Student("PR24109004", "200508213471", "Karunaratne Silva", 85, 73, "2005-08-21", "Anuradhapura"),
//        new Student("PR24109005", "200510083874", "Herath Wijesinghe", 63, 70, "2005-10-08", "Matale"),
//        new Student("PR24109006", "200512293471", "Rathnayake Ekanayake", 76, 63, "2005-12-29", "Matara"),
//        new Student("PR24109007", "200502123874", "Silva Fernando", 91, 76, "2005-02-12", "Ratnapura"),
//        new Student("PR24109008", "200504153471", "Abeysekera Rajapaksha", 70, 88, "2005-04-15", "Gampaha"),
//        new Student("PR24109009", "200505283874", "Fernando Bandara", 84, 55, "2005-05-28", "Kurunegala"),
//        new Student("PR24109010", "200507173471", "Perera Herath", 63, 64, "2005-07-17", "Mannar"),
//        new Student("OR24109011", "200203456782", "Weerasinghe Jayasinghe", 72, 79, "2002-03-07", "Batticaloa"),
//        new Student("OR24109012", "200305678901", "Silva Karunaratne", 89, 80, "2003-10-18", "Nuwara Eliya"),
//        new Student("OR24109013", "199601234567", "Rathnayake Gunawardena", 45, 59, "1996-01-23", "Kilinochchi"),
//        new Student("OR24109014", "199511223344", "Herath Kumara", 81, 92, "1995-11-22", "Trincomalee"),
//        new Student("OR24109015", "200412345678", "Abeysekera Silva", 77, 68, "2004-07-23", "Trincomalee"),
//        new Student("PR24109016", "200512345678", "Ekanayake Bandara", 68, 100, "2005-02-06", "Kurunegala"),
//        new Student("PR24109017", "199909876543", "Rajapaksha Fernando", 63, 77, "1999-09-17", "Ratnapura"),
//        new Student("PR24109018", "199812346789", "Gunawardena Weerasinghe", 88, 83, "1998-04-28", "Negombo"),
//        new Student("OR24109019", "200010203040", "Kumara Karunaratne", 75, 45, "2000-10-20", "Kandy"),
//        new Student("OR24109020", "200608789012", "Silva Dias", 90, 62, "2006-06-22", "Negombo"),
//        new Student("PR24109021", "200012345678", "Perera Weerasinghe", 57, 66, "2000-01-05", "Batticaloa"),
//        new Student("PR24109022", "199812345679", "Karunaratne Rajapaksha", 79, 59, "1998-08-16", "Vavuniya"),
//        new Student("OR24109023", "199902345678", "Jayasinghe Silva", 92, 78, "1999-03-27", "Colombo"),
//        new Student("OR24109024", "199712345670", "Rathnayake Perera", 62, 85, "1997-10-10", "Anuradhapura"),
//        new Student("PR24109025", "200102345671", "Silva Ekanayake", 100, 56, "2001-05-21", "Polonnaruwa"),
//        // ---- Batch 110 ----
//        new Student("PR24110001", "200203456782", "Silva Karunaratne", -2, -2, "2002-12-04", "Kandy"),
//        new Student("PR24110002", "200305678901", "Herath Fernando", -2, -2, "2003-07-15", "Batticaloa"),
//        new Student("PR24110003", "199601234567", "Kumara Jayasinghe", -2, -2, "1996-01-23", "Matara"),
//        new Student("PR24110004", "199511223344", "Weerasinghe Perera", -2, -2, "1995-11-22", "Negombo"),
//        new Student("PR24110005", "200412345678", "Abeysekera Rajapaksha", -2, -2, "2004-04-20", "Gampaha"),
//        new Student("PR24110006", "200512345678", "Rathnayake Karunaratne", -2, -2, "2005-11-03", "Gampaha"),
//        new Student("PR24110007", "199909876543", "Ekanayake Bandara", -2, -2, "1999-06-14", "Kalutara"),
//        new Student("PR24110008", "199812346789", "Gunawardena Perera", -2, -2, "1998-01-25", "Chilaw"),
//        new Student("PR24110009", "200010203040", "Silva Wijesinghe", -2, -2, "2000-10-20", "Batticaloa"),
//        new Student("PR24110010", "200608789012", "Rajapaksha Jayasinghe", -2, -2, "2006-03-19", "Dambulla"),
//        new Student("OR24110011", "200012345678", "Rathnayake Fernando", -2, -2, "2000-10-02", "Vavuniya"),
//        new Student("OR24110012", "199812345679", "Karunaratne Kumara", -2, -2, "1998-05-13", "Polonnaruwa"),
//        new Student("OR24110013", "199902345678", "Perera Silva", -2, -2, "1999-12-24", "Chilaw"),
//        new Student("OR24110014", "199712345670", "Gunawardena Ekanayake", -2, -2, "1997-07-07", "Avissawella"),
//        new Student("OR24110015", "200102345671", "Bandara Rajapaksha", -2, -2, "2001-02-18", "Gampaha"),
//        new Student("PR24110016", "200203456782", "Silva Herath", -2, -2, "2002-09-01", "Dehiwala"),
//        new Student("PR24110017", "200305678901", "Rathnayake Weerasinghe", -2, -2, "2003-04-12", "Avissawella"),
//        new Student("PR24110018", "199601234567", "Perera Gunawardena", -2, -2, "1996-01-23", "Kotte"),
//        new Student("OR24110019", "199511223344", "Herath Karunaratne", -2, -2, "1995-11-22", "Ratnapura"),
//        new Student("OR24110020", "200412345678", "Silva Rajapaksha", -2, -2, "2004-01-17", "Gampaha"),
//        new Student("PR24110021", "200203456782", "Ekanayake Kumara", -2, -2, "2002-08-28", "Trincomalee"),
//        new Student("PR24110022", "200305678901", "Bandara Herath", -2, -2, "2003-03-11", "Puttalam"),
//        new Student("OR24110023", "199601234567", "Weerasinghe Rajapaksha", -2, -2, "1996-01-23", "Dehiwala"),
//        new Student("OR24110024", "199511223344", "Karunaratne Abeysekera", -2, -2, "1995-11-22", "Kalutara"),
//        new Student("PR24110025", "200412345678", "Perera Dias", -2, -2, "2004-12-16", "Batticaloa")
//    };
//    public boolean addStudent(Student student) {
//        extendStudentArray();
//        students[students.length - 1] = student;
//        return true;
//    }
//
//    public void extendStudentArray() {
//        Student temp[] = new Student[students.length + 1];
//        for (int i = 0; i < students.length; i++) {
//            temp[i] = students[i];
//        }
//        students = temp;
//    }
//
//    public Student searchStudent(String studentID) {
//        for (int i = 0; i < students.length; i++) {
//            if (studentID.equalsIgnoreCase(students[i].getStudentId())) {
//                return students[i];
//            }
//        }
//        return null;
//    }
//
//    public boolean updateStudent(Student student) {
//        int index = search(student);
//        if (index != -1) {
//            students[index] = student;
//            return true;
//        }
//        return false;
//    }
//
//    public int search(Student student) {
//        for (int i = 0; i < students.length; i++) {
//            if (student.getStudentId().equalsIgnoreCase(students[i].getStudentId())) {
//                return i;
//            }
//        }
//        return -1;
//    }
//
//    public boolean deleteStudent(Student student) {
//        int index = search(student);
//        if (index != -1) {
//            Student[] temp = new Student[students.length - 1];
//            for (int i = 0; i < index; i++) {
//                temp[i] = students[i];
//            }
//            for (int i = index; i < students.length - 1; i++) {
//                temp[i] = students[i + 1];
//            }
//            students = temp;
//            return true;
//        }
//        return false;
//    }
//
//    public boolean addBatch(Batch batch) {
//        extendBatchArray();
//        AccessBatchCollection.getInstance().getBatchCollection().batches[AccessBatchCollection.getInstance().getBatchCollection().batches.length - 1] = batch;
//        return true;
//    }
//
//    public void extendBatchArray() {
//        Batch temp[] = new Batch[AccessBatchCollection.getInstance().getBatchCollection().batches.length + 1];
//        for (int i = 0; i < AccessBatchCollection.getInstance().getBatchCollection().batches.length; i++) {
//            temp[i] = AccessBatchCollection.getInstance().getBatchCollection().batches[i];
//        }
//        AccessBatchCollection.getInstance().getBatchCollection().batches = temp;
//    }
//
//    public int getStudentCount(int batchName) {
//        int count = 0;
//        String batch = String.valueOf(batchName);   // 105 -> "105"
//        for (int i = 0; i < students.length; i++) {
//            if (students[i] != null) {
//                String id = students[i].getStudentId();
//                // ID format: PR24105001 -> characters 4 to 7 = "105"
//                if (id != null && id.length() >= 7 && id.substring(4, 7).equals(batch)) {
//                    count++;
//                }
//            }
//        }
//        return count;
//    }
//
//    public Student[] getAllStudent() {
//        Student[] temp = new Student[students.length];
//        for (int i = 0; i < students.length; i++) {
//            temp[i] = students[i];
//        }
//        return temp;
//    }
//
//    public static void main(String args[]) {
//        new HomePage().setVisible(true);
//    }
//}
