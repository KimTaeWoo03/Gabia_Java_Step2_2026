package chapter14.hashset;

public class SolDeskMemberMain_03 {
	public static void main(String[] args) {

		//SolDeskMember의 객체(멤버)가 저장될수 있는 hashSet이 생성
		SolDeskMemberManager manager = new SolDeskMemberManager();
		
		// 회원가입할때 필요한 정보를 저장
		SolDeskMember member1 = new SolDeskMember(1001, "이자바");
		SolDeskMember member2 = new SolDeskMember(1002, "삼자바");
		SolDeskMember member3 = new SolDeskMember(1003, "사자바");
		SolDeskMember member4 = new SolDeskMember(1004, "오자바");
		
		manager.addMember(member1);	
		manager.addMember(member2);	
		manager.addMember(member3);	
		manager.addMember(member4);	
		
		manager.showAIIMember();
		
		manager.addMember(new SolDeskMember(1003,"사자바"));
		
		System.out.println("");
	
	}
}
