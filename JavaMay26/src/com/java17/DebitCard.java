package com.java17;

public sealed class DebitCard extends Payment permits S {
	
	
//	sealed Non sealed  final
	public void getDebitCardPaymnet() {
		System.out.println("This is Debit cards payment");
	}

}
