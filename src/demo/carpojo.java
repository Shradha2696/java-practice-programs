package demo;

public class carpojo {
@Override
	public String toString() {
		return "carpojo [modelnumber=" + modelnumber + ", price=" + price + "]";
	}
/**
	 * @param modelnumber
	 * @param price
	 */
	public carpojo(int modelnumber, int price) {
		super();
		this.modelnumber = modelnumber;
		this.price = price;
	}
int modelnumber;
int price;
public int getModelnumber() {
	return modelnumber;
}
public void setModelnumber(int modelnumber) {
	this.modelnumber = modelnumber;
}
public int getPrice() {
	return price;
}
public void setPrice(int price) {
	this.price = price;
}
}
