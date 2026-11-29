package GUI;

import java.util.ArrayList;

import Department.*;
import DepartmentManager.DepartmentManager;
import Employee.Employee;
import Employee.FulltimeEmployee;
import Employee.ParttimeEmployee;
import EmployeeManagment.EmployeeManager;
import enums.DepartmentType;
import enums.PositionType;

public class Main {
    public static void main(String args[]){
        //add departments 
        DepartmentManager manager = DepartmentManager.getInstance();
        manager.addDepartment(HR.getInstance());
        manager.addDepartment(IT.getInstance());
        manager.addDepartment(Finance.getInstance());
        manager.addDepartment(Marketing.getInstance());
        manager.addDepartment(Sales.getInstance());

        //Testing.populate();   // run once
        LoginFrame.getInstance().showFrame();
       
}
}
