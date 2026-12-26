package java_task;

import java.util.List;

public class LibraryLoans {
	
	public static void main(String[] args) {
		
		Long totalFineCents = totalFineCents(List.of(0,2,3,7,9));
		
		System.out.println(totalFineCents);
		
	}
	
	public static Long totalFineCents(List<Integer> daysLate) {
		
		if(daysLate.isEmpty()) {
			return 0L;
			
		}
			
		Long  finalcents=0L;
		
		for(int a:daysLate) {
			Long cents=0L;
			for(int i=1;i<=a;i++) {
				
				
				if (i <= 2) {
				    
				} else if (i <= 7) {
				    cents += 50;
				} else {
				    cents += 100;
				}
				
				
			}
			finalcents+=cents;
			
		}
		
		return finalcents;
		
		
	}

}
