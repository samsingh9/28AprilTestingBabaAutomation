package testingbaba;

class GstOld
{
 public void gstCalculate(int amount)
 {
	 float gst = (amount*5)/100;
	 System.out.println("old gst : " + gst);
 }

}

public class MethodOveriding extends GstOld{

	 public void gstCalculate(int amount)
	 {
		 float gst = (amount*18)/100;
		 System.out.println("new gst : " + gst);
	 }
	 public static void main(String[] args) {
		 GstOld ob = new MethodOveriding();
		 ob.gstCalculate(1000);
	}
}
