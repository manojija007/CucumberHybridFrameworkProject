package utils;

import java.util.Date;

public class CommonUtils {

	public static String getEmailWithTimeStamp() {
		
		Date date = new Date();
		return 	"manoj"+date.toString().replace(" "," ").replace(" "," ")+"@gmail.com";
	}
}
