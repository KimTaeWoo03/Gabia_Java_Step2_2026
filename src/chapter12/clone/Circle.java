package chapter12.clone;

import java.lang.ref.Cleaner.Cleanable;

public class Circle implements Cleanable {

	Point point;
	int radius;

	@Override
	protected Object clone() throws CloneNotSupportedException {
		// TODO Auto-generated method stub
		return super.clone();
	}

	@Override
	public String toString() {
		return "Circle [point=" + point + ", radius=" + radius + "]";
	}

	@Override
	public void clean() {
		// TODO Auto-generated method stub
		
	}

}
