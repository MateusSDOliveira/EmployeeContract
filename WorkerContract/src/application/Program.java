package application;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.*;
import entities.HourContract;
import entities.Worker;
import entities.enums.WorkerLevel;
import entities.Department;
public class Program {

	public static void main(String[] args) throws ParseException {
		Scanner keyboard = new Scanner(System.in);
		SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
		
		System.out.print("Enter department`s name: ");
		String departmentName = keyboard.nextLine(); 
		
		System.out.println("Enter employee data: ");
		System.out.print("Name: ");
		String empName = keyboard.nextLine();
		System.out.print("Level: ");
		String empLevel = keyboard.nextLine();
		System.out.print("Base Salary: ");
		double baseSalary = keyboard.nextDouble();
		
		Worker worker = new Worker(empName, WorkerLevel.valueOf(empLevel),baseSalary, new Department(departmentName));
		
		System.out.print("How many contracts applyed to employee? ");
		int n=keyboard.nextInt();
			for(int i=1; i<=n;i++) {
				System.out.println("Enter contract #" + i + " data: ");
				System.out.print("Date (DD/MM/YYYY)");
				Date contractDate = sdf.parse(keyboard.next());
				System.out.print("value per hour: ");
				double valuePerHour = keyboard.nextDouble();
				System.out.print("Duration (hours):");
				int hours = keyboard.nextInt();
				HourContract contract = new HourContract(contractDate, valuePerHour, hours);
				worker.addContract(contract); // Associate class Worker with contract object
			}
			
			System.out.println();
			System.out.print("Enter month and year to calculate income (MM/YYYY)");
			String monthAndYear = keyboard.next();
			int month = Integer.parseInt(monthAndYear.substring(0,2));
			int year = Integer.parseInt(monthAndYear.substring(3));
			System.out.println("Name " + worker.getName());
			System.out.println("Department " + worker.getDepartment().getName());
			System.out.println("Income for "+ monthAndYear + ": " + String.format("%.2f", worker.income(year, month)));
			
			
			
			
			
		keyboard.close(); 
	}

}
