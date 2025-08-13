package employee.management.system;

import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.junit.jupiter.params.provider.CsvSource;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.List;

import static java.time.Duration.ofMillis;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class EmployeeManagementTest {

    private Connection mockConnection;
    private PreparedStatement mockStatement;
    private ResultSet mockResultSet;
    private EmployeeService service;

    private Employee emp1;
    private Employee emp2;

    @BeforeEach
    void setUp() throws Exception {
        mockConnection = mock(Connection.class);
        mockStatement = mock(PreparedStatement.class);
        mockResultSet = mock(ResultSet.class);

        service = new EmployeeService(mockConnection);
        when(mockConnection.prepareStatement(anyString())).thenReturn(mockStatement);

        emp1 = new Employee("Test", "Father", "2000-01-01", "50000", "Address",
                "0123456789", "test@email.com", "BSc", "Developer", "999999");

        emp2 = new Employee("Test2", "Father2", "1999-01-01", "60000", "Address2",
                "9876543210", "test2@email.com", "MSc", "Manager", "888888");
    }

    @AfterEach
    void afterEachTest() {
        System.out.println("Test completed.");
    }

    @AfterAll
    static void tearDown() {
        System.out.println("All tests completed.");
    }

    @Test
    void testAddEmployeeDoesNotThrow() throws Exception {
        when(mockStatement.executeUpdate()).thenReturn(1);
        assertDoesNotThrow(() -> service.addEmployee(emp1));
    }

    @Test
    void testAddEmployeeThrowsException() throws Exception {
        when(mockStatement.executeUpdate()).thenThrow(new RuntimeException("DB Error"));
        assertThrows(RuntimeException.class, () -> service.addEmployee(emp1));
    }

    @Test
    void testUpdateEmployee() throws Exception {
        when(mockStatement.executeUpdate()).thenReturn(1);
        Employee updatedEmp = new Employee("Test", "FatherUpdated", "2000-01-01", "60000",
                "AddressUpdated", "0123456789", "updated@email.com", "MSc", "Manager", "999999");
        assertDoesNotThrow(() -> service.updateEmployee(updatedEmp));
    }

    @ParameterizedTest
    @ValueSource(strings = {"admin", "user"})
    void testValidLoginParameterized(String username) throws Exception {
        when(mockStatement.executeQuery()).thenReturn(mockResultSet);
        when(mockResultSet.next()).thenReturn(true);

        assertTrue(service.validateLogin(username, "password"));
    }

    @ParameterizedTest
    @CsvSource({
            "wronguser1, wrongpass1",
            "wronguser2, wrongpass2"
    })
    void testInvalidLoginCsv(String username, String password) throws Exception {
        when(mockStatement.executeQuery()).thenReturn(mockResultSet);
        when(mockResultSet.next()).thenReturn(false);

        assertFalse(service.validateLogin(username, password));
    }

    @Test
    void testDeleteEmployee() throws Exception {
        when(mockStatement.executeUpdate()).thenReturn(1);
        assertDoesNotThrow(() -> service.deleteEmployee("999999"));
    }

    @Test
    void testViewEmployeeAssertions() throws Exception {
        when(mockStatement.executeQuery()).thenReturn(mockResultSet);
        when(mockResultSet.next()).thenReturn(true);
        when(mockResultSet.getString("name")).thenReturn("Test");
        when(mockResultSet.getString("designation")).thenReturn("Developer");

        Employee emp = service.getEmployeeById("999999");
        assertNotNull(emp);
        assertEquals("Test", emp.getName());
        assertNotEquals("WrongName", emp.getName());

        // assertSame / assertNotSame
        Employee empCopy = emp;
        Employee empDifferent = emp2;
        assertSame(emp, empCopy);
        assertNotSame(emp, empDifferent);

        // assertArrayEquals
        String[] expectedArray = {"Test", "Developer"};
        String[] actualArray = {emp.getName(), emp.getDesignation()};
        assertArrayEquals(expectedArray, actualArray);

        // assertLinesMatch
        List<String> expectedLines = List.of("Test", "Developer");
        List<String> actualLines = List.of(emp.getName(), emp.getDesignation());
        assertLinesMatch(expectedLines, actualLines);
    }

    @Test
    void testAddEmployeeWithinTimeout() throws Exception {
        when(mockStatement.executeUpdate()).thenReturn(1);

        Employee emp = new Employee("John Doe", "Father", "2000-01-01", "50000",
                "Address", "0123456789", "email@test.com", "BSc", "Dev", "777777");

        assertTimeout(ofMillis(500), () -> service.addEmployee(emp));
    }

    @Test
    void testFailExample() {
        if (emp1.getSalary().equals("0")) {
            fail("Salary cannot be zero");
        }
    }
}
