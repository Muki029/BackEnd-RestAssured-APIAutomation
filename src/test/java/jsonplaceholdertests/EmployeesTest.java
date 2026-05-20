package jsonplaceholdertests;

import client.EmployeeClient;
import data.EmployeeDataFactoryPOSTPUT;
import io.restassured.response.Response;
import models.request.EmployeeRequestPOSTPUT;
import models.response.EmployeeResponseDelete;
import models.response.EmployeeResponseGET;
import models.response.EmployeeResponsePOSTPUT;
import objectBuilder.EmployeePOSTPUT;
import org.junit.Test;

import java.util.List;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;

public class EmployeesTest {
    @Test
    public void getAllEmployees() {
        Response getAllEmployees = new EmployeeClient()
                .getAllEmployees();

        List<EmployeeResponseGET> responseList = getAllEmployees.body().jsonPath().getList("data", EmployeeResponseGET.class);

        assertEquals(200, getAllEmployees.getStatusCode());
        assertFalse(responseList.isEmpty());
    }

    @Test
    public void getSingleEmployee() {
        Response getSingleEmployee = new EmployeeClient()
                .getSingleEmployee("5");

        EmployeeResponseGET response = getSingleEmployee.body().jsonPath().getObject("data", EmployeeResponseGET.class);

        assertEquals(200, getSingleEmployee.getStatusCode());
        assertEquals("Airi Satou", response.getEmployee_name());
        assertEquals(5, response.getId());
        assertEquals("162700", response.getEmployee_salary());
        assertEquals("33", response.getEmployee_age());
    }

    @Test
    public void postNewEmployeeDefault() {
        EmployeeRequestPOSTPUT requestbody = new EmployeeDataFactoryPOSTPUT(EmployeePOSTPUT.createBodyEmployee())
                .createRequest();


        Response responseBody = new EmployeeClient()
                .postNewEmployee(requestbody);

        EmployeeResponsePOSTPUT response = responseBody.jsonPath().getObject("data", EmployeeResponsePOSTPUT.class);


        assertEquals(200, responseBody.getStatusCode());
        assertEquals("Default Employee", response.getEmployee_name());
        assertEquals("1000", response.getEmployee_salary());
        assertEquals("25", response.getEmployee_age());

    }


    @Test
    public void postNewEmployeeCustom() {
        EmployeeRequestPOSTPUT requestbody = new EmployeeDataFactoryPOSTPUT(EmployeePOSTPUT.createBodyEmployee())
                .setEmployeeName("Muhamed Mavmudoski")
                .setEmployeeSalary("24500")
                .setEmployeeAge("26")
                .createRequest();


        Response responsebody = new EmployeeClient()
                .postNewEmployee(requestbody);

        EmployeeResponsePOSTPUT response = responsebody.jsonPath().getObject("data", EmployeeResponsePOSTPUT.class);


        assertEquals(200, responsebody.getStatusCode());
        assertEquals("Muhamed Mavmudoski", response.getEmployee_name());
        assertEquals("24500", response.getEmployee_salary());
        assertEquals("26", response.getEmployee_age());

    }

    @Test
    public void updateEmployee() {

        EmployeeRequestPOSTPUT requestbody = new EmployeeDataFactoryPOSTPUT(EmployeePOSTPUT.createBodyEmployee())
                .setEmployeeName("Zhivko Petkov")
                .setEmployeeSalary("15000")
                .setEmployeeAge("41")
                .createRequest();

        Response responsebody = new EmployeeClient()
                .updateEmployee(requestbody,"3");

        EmployeeResponsePOSTPUT response = responsebody.jsonPath().getObject("data", EmployeeResponsePOSTPUT.class);

        assertEquals(200, responsebody.getStatusCode());
        assertEquals("Zhivko Petkov", response.getEmployee_name());
        assertEquals("15000", response.getEmployee_salary());
        assertEquals("41", response.getEmployee_age());

    }

    @Test
    public void deleteEmployee() {
        Response deleteEmployee = new EmployeeClient()
                .deleteEmployee("15");

        EmployeeResponseDelete responsedel = deleteEmployee.jsonPath().getObject("", EmployeeResponseDelete.class);

        assertEquals(200, deleteEmployee.getStatusCode());
        assertEquals("Successfully! Record has been deleted", responsedel.getMessage());
        assertEquals("15", responsedel.getData());
        assertEquals("success", responsedel.getStatus());

    }


}
