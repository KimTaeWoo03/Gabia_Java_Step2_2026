package chapter13;

public class GenericValue <T>{
// 제네릭 지금선언하지않고 나중에 선언
	// 멤버변수
	T value;

	//메서드
	public T getValue() {
		return value;
	}

	public void setValue(T value) {
		this.value = value;
	
	}
}
