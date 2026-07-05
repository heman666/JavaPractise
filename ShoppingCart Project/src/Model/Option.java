package Model;

import javax.xml.crypto.Data;
import java.util.Scanner;

public interface Option {
    abstract void oper(Employee user, Scanner s, Database database);
}
