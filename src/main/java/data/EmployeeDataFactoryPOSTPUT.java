package data;

import models.request.EmployeeRequestPOSTPUT;

public class EmployeeDataFactoryPOSTPUT {
    private EmployeeRequestPOSTPUT request;

    public EmployeeDataFactoryPOSTPUT(EmployeeRequestPOSTPUT requestBody) {
        request = requestBody;
    }

    public EmployeeDataFactoryPOSTPUT setEmployeeName(String value) {
        request.setEmployee_name(value);
        return this;
    }

    public EmployeeDataFactoryPOSTPUT setEmployeeSalary(String value) {
        request.setEmployee_salary(value);
        return this;
    }

    public EmployeeDataFactoryPOSTPUT setEmployeeAge(String value) {
        request.setEmployee_age(value);
        return this;
    }

    public EmployeeRequestPOSTPUT createRequest() {
        return request;
    }

}
