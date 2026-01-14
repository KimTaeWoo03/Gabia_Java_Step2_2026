package chapter09;


public class ComputerMain {

	public static void main(String[] args) {
		// 추상 클래스는 객체를 만들 수 없다
		//Computer comp1 = new Computer() {
		//Computer comp1 = new NontBook() {
		
		Computer cm3 = new DeskTop();
		Computer cm4 = new MyNoteBook();
		
		
		cm3.typing();
		cm4.display();
		
		
		
		
			
			
	
		
	}	
}
