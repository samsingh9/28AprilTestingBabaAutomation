

class GstOld
{	
  public void calculateGST(int amount)
  {
	  float gst = (amount*5)/100;
	  System.out.println("old gst : " + gst);
  }
}

public class GstNew extends GstOld{
	public void calculateGST(int amount)
	  {
		  float gst = (amount*18)/100;
		  System.out.println("New GST : " + gst);
	  }
	
	public static void main(String[] args) {
		GstOld ob = new GstNew();
		ob.calculateGST(1000);
	}
}
