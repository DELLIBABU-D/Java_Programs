
package com.Practice;

public class Practice1 {

    static int Amstrong(int n) {
        int sum = 0;
        int original = n;
        
        int t=n;
        int c=0;
        
        while(t>0) {
        	c++;
        	t=t/10;
        	
        }
        
        while (n > 0) {
        	int m = n % 10;
        	sum += (int)Math.pow(m,c);
        	n = n / 10;
        }
        
        if (sum == original) {
            return 1;
        } else {
            return 0;
        }
    }

    public static void main(String[] args) {
    	if (Amstrong(153) == 1) {
            System.out.println("This is Armstrong");
        } else {
            System.out.println("This is not an Armstrong");
        }
    }
}
