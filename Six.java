class Employee {

    protected double salary = 50000; 
}

class HR {

    public void updateSalary(Employee e, double amount) {
        e.salary = amount; 
        System.out.println("HR updated salary: " + e.salary);
    }
}

class Finance {

    public void showSalary(Employee e) {
    System.out.println("Finance cannot access salary directly");
    }
}
class Manager extends Employee {

    public void viewSalary() {
        System.out.println("Manager sees salary: " + salary);
    }
}

public class Six {

    public static void main(String[] args) {

        Employee emp = new Employee();

        HR hr = new HR();
        hr.updateSalary(emp, 60000);

        Finance fin = new Finance();
        fin.showSalary(emp);

        Manager mgr = new Manager();
        mgr.viewSalary();
    }
}