// Step 1: Request Class
class ExamRequest {
    String studentId;
    boolean feesClear;
    boolean attendanceMet;

    public ExamRequest(String studentId, boolean feesClear, boolean attendanceMet) {
        this.studentId = studentId;
        this.feesClear = feesClear;
        this.attendanceMet = attendanceMet;
    }
}

// Step 2: Handler Interface
interface ExamHandler {
    void setNext(ExamHandler nextHandler);
    void handle(ExamRequest request);
}

// Step 3: Base Handler
abstract class BaseExamHandler implements ExamHandler {
    protected ExamHandler next;

    @Override
    public void setNext(ExamHandler nextHandler) {
        this.next = nextHandler;
    }

    protected void forward(ExamRequest request) {
        if (next != null) {
            next.handle(request);
        } else {
            System.out.println("Student is eligible for the exam ✅");
        }
    }
}

// Step 4: Concrete Handlers

class StudentIdHandler extends BaseExamHandler {
    @Override
    public void handle(ExamRequest request) {
        if (request.studentId == null || !request.studentId.startsWith("STU-23")) {
            System.out.println("Invalid Student ID ❌");
        } else {
            System.out.println("Valid Student ID ✅");
            forward(request);
        }
    }
}

class ExamEligibilityHandler extends BaseExamHandler {
    @Override
    public void handle(ExamRequest request) {
        if (!request.feesClear || !request.attendanceMet) {
            System.out.println("Student is not eligible due to fees/attendance ❌");
        } else {
            System.out.println("Fees and Attendance Valid ✅");
            forward(request);
        }
    }
}

// Step 5: Main Class
public class chainOfResposcibility1 {
    public static void main(String[] args) {
        // Create handlers
        ExamHandler idCheck = new StudentIdHandler();
        ExamHandler eligibilityCheck = new ExamEligibilityHandler();

        // Set chain
        idCheck.setNext(eligibilityCheck);

        // Create exam request
        ExamRequest student1 = new ExamRequest("STU-23001", true, true);
        ExamRequest student2 = new ExamRequest("XYZ-001", true, true);
        ExamRequest student3 = new ExamRequest("STU-23002", false, true);

        // Process requests
        System.out.println("---- Student 1 ----");
        idCheck.handle(student1);

        System.out.println("---- Student 2 ----");
        idCheck.handle(student2);

        System.out.println("---- Student 3 ----");
        idCheck.handle(student3);
    }
}
