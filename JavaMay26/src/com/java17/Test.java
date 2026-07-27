package com.java17;

import java.util.List;
import java.util.stream.Collectors;

public class Test {

	// record

	/*
	 * record Student(int id, String name) { }
	 * 
	 * record Payment(String type, double ammount) { }
	 * 
	 * public static void main(String[] args) {
	 * 
	 * 
	 * 
	 * String s ="Hi welcome in pune city\n" + " Pune city having education hub\n" +
	 * " Pune is metro city\n";
	 * 
	 * String s1= """ Hi welcome in pune city Pune city having education hub Pune is
	 * metro city """;
	 * 
	 * System.out.println(s1);
	 * 
	 * 
	 * Employee emp = new Employee(101, "Rahul"); emp.getId();
	 * System.out.println(emp);
	 * 
	 * Employee1 emp1 = new Employee1(105, "Sandip"); // emp1.getId(); DB >> store
	 * or transfer // emp1.setId(106); System.out.println(emp1.id()) ;
	 * 
	 * List.of(10,45,56);
	 * 
	 * List<Student> list= List.of(new Student(101, "Rahul"), new Student(103,
	 * "Sandip"), new Student(106, "Ram"), new Student(105, "Sachin"));
	 * 
	 * //id>103
	 * list.stream().filter(x->x.id>103).forEach(s->System.out.println(s.name));
	 * 
	 * 
	 * List<Payment> ls= List.of(new Payment("CREDIT", 4000.50), new Payment("UPI",
	 * 8000.50), new Payment("CREDIT", 7000.50)); //i want addition of CREDIT card
	 * payment
	 * 
	 * //ls.stream().collect(Collectors.groupingBy(x->x.ammount())) //group B
	 * 
	 * //ls.stream().allMatch(//Group A)
	 * 
	 * // ls.stream().filter(x->x.toString().startsWith("C")).forEach(s->System.out.
	 * println());// group C
	 * 
	 * double
	 * sumAmmount=ls.stream().filter(x->x.type.startsWith("C")).mapToDouble((s->s.
	 * ammount)).sum(); System.out.println(sumAmmount);
	 * 
	 * 
	 * Demo demo = null; System.out.println(demo.name);
	 * 
	 * 
	 * 
	 * 
	 * String status ="T";
	 * 
	 * String message= switch(status) { case "EM" -> "AAA"; case "KM" -> "BBB"; case
	 * "RT" -> "CCC"; case "CG" -> "CCC"; case "D" -> "Default"; default ->
	 * "pending";
	 * 
	 * };
	 * 
	 * System.out.println(message);
	 * 
	 * 
	 * projectId 14 Em KM RT CG US RC DD
	 * 
	 * String name ="D"; String studentName= switch(name) { case "Em" -> {
	 * //System.out.println("Name of student is starting from S");
	 * //System.out.println(); yield "SSSS"; } case "F" -> {
	 * //System.out.println("Name of student is starting from F");
	 * //System.out.println(); yield "FFFF"; } case "D" -> {
	 * System.out.println("Name of student is starting from D");
	 * //System.out.println(); yield "DDDD"; } default -> { System.out.println("");
	 * //System.out.println(); yield ""; } };
	 * 
	 * System.out.println(studentName); }
	 */
	
	
	
	
	public void paymentProcess(Object payment) {
		
		/*
		 * switch(payment) { case Credit c when c.getCardNumber().startsWith("") ->
		 * System.out.println("Credit card payment done with number "+
		 * c.getCardNumber());
		 * 
		 * case UPI u -> System.out.println("UPI payment"+u.getUpiId()); case NetBanking
		 * n -> System.out.println("Net Banking paymnet "+ n.getBankName()); default ->
		 * System.out.println("unknown Payment Method");
		 */
		/*
		 * switch(payment) { case CreditCard c && c.getCardNumber().startsWith("") ->
		 * System.out.println("Credit card payment done with number ");
		 * 
		 * case UPI u && u.getUpiId().contains("ABCD")->
		 * System.out.println("UPI payment"); case NetBanking n &&
		 * n.getBankName().equals("SBI") -> System.out.println("Net Banking paymnet ");
		 * default -> System.out.println("unknown Payment Method");
		 */
		
	}
	public static void main(String[] args) {
		
		Test test = new Test();
		
		CreditCard c1= new CreditCard("45585554");
		test.paymentProcess(c1);
	
	
}
}
