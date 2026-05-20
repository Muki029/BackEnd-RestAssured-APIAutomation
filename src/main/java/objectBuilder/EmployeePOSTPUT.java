package objectBuilder;

import models.request.EmployeeRequestPOSTPUT;

public class EmployeePOSTPUT {

    public static EmployeeRequestPOSTPUT createBodyEmployee() {
        return EmployeeRequestPOSTPUT.builder()
                .employee_name("Default Employee")
                .employee_salary("1000")
                .employee_age("25")
                .build();
    }
}
