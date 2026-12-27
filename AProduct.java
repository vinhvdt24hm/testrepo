package ktgk6;


/**
 * This is a abstract class
 */
public abstract class AProduct implements IProduct {
	/**
	 * Properties
	 */
	protected String typeOfWood;
	protected double price;
	protected Size size;
	
	/**
	 * Constructors
	 * @param typeOfWood
	 * @param price
	 * @param size
	 */
	public AProduct(String typeOfWood, double price, Size size) {
		this.typeOfWood = typeOfWood;
		this.price = price;
		this.size = size;
	}
	
	@Override
	public double getPrice() {
		return this.price;
	}

	@Override
	public abstract boolean isTable();

	@Override
	public double shippingCostVolume() {
		if(this.size.volume() < 500) {
			return 5000;
		} else if (this.size.volume() >= 500 && this.size.volume() <= 1000) {
			return 10000;
		} else {
			return 20000;
		}
	}

	@Override
	public boolean lessPrice(IProduct i) {
		// TODO Auto-generated method stub
		return this.price <= i.getPrice();
	}

	public Size getSize() {
		return this.size;
	}
	@Override
	public boolean isLower(IProduct i) {
		// TODO Auto-generated method stub
		return this.size.equalsVolume(i.getSize());
	}
	
	
	
	
}
