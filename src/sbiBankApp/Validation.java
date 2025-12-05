package sbiBankApp;

public class Validation {

    public static boolean isValidName(String name) {
    	if(name == null || name.length() < 2) {
    		return false;
    	}
    	
    	for(int i=0;i<name.length();i++) {
    		
    		if(name.charAt(i) == ' ') {
    			continue;
    		}
    		
    		if(!(name.charAt(i) >= 'A' && name.charAt(i) <= 'Z') && !(name.charAt(i) >= 'a' &&  name.charAt(i) <= 'z')) {
    			return false;
    		}
    		
    	}
    	return true;
    }

    public static boolean isValidEmail(String email) {
    	if(email == null || email.length() < 5) {
    		return false;
    	}
    	
    	if(!email.contains("@")) {
    		return false;
    	}
    	
    	if(!email.contains(".com") || !email.contains(".in")) {
    		return false;
    	}
    	return true;
    }

   public static boolean isValidContact(String contact) {
	   if(contact == null || contact.length() != 10) {
		   return false;
	   }
	   
	   for(int i=0;i<contact.length();i++) {
		   if(!(contact.charAt(i) >= '0' && contact.charAt(i) <= '9')) {
			   return false;
		   }
	   }
	   
	   return true;
   }

    public static boolean isValidAddress(String address) {
    	if(address == null || address.length() < 2) {
    		return false;
    	}
    	
    	for(int i=0;i<address.length();i++) {
    		
    		if(address.charAt(i) == ' ') {
    			continue;
    		}
    		
    		if(!(address.charAt(i) >= 'A' && address.charAt(i) <= 'Z') && !(address.charAt(i) >= 'a' &&  address.charAt(i) <= 'z')) {
    			return false;
    		}
    		
    	}
    	return true;
    }

    public static boolean isValidAmount(double amount) {
    	if(amount<0) {
    		return false;
    	}
    	
    	return true;
    }

    public static boolean isValidAccountNumber(String acn) {
    	if(acn == null || acn.length() != 10) {
    		return false;
    	}
    	
    	for(int i=0;i<acn.length();i++) {
    		if(!(acn.charAt(i) >= '0' && acn.charAt(i) <='9')) {
    			return false;
    		}
    	}
    	
    	return true;
    	
    }
}
