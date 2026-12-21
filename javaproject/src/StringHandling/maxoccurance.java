package StringHandling;

public class maxoccurance {

	public static void main(String[] args) {
		
	String s1 = "aabbcccddd$$$$$";//abbcccdddd
	int[]arr = new int [256];
	
	for(int i=0;i<s1.length();i++) {
		char ch = s1.charAt(i);
		int x = ch;
		arr[x]++;
	}
		for(int i=0;i<256;i++) {
			if(arr[i]>0)
			System.out.println((char)i+":"+arr[i]);
		}
	}
	
	}


