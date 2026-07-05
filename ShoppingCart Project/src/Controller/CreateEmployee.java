package Controller;

import Model.Database;
import Model.Employee;

public class CreateEmployee {
    public CreateEmployee(Employee e, Database d){
        String insert = "INSERT INTO `supermarket`.`employees` (`ID`,`FirstName`,`Lastname`,`Email`,`PhoneNumber`,`Address`,`Salary`,"
                        + "`Department`,`Password`) VALUES (<{ID: }>, <{FirstName: }>,
                <{Lastname: }>,
                <{Email: }>,
                <{PhoneNumber: }>,
                <{Address: }>,
                <{Salary: }>,
                <{Department: }>,
                <{Password: }>);""";

    }
}
