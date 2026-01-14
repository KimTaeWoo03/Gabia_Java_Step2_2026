package chapter14.hashset;

import java.util.HashSet;
import java.util.Set;

public class SolDeskMemberManager {

	// HashSet 공간을 이용해서 멤버정보를 관리
	private Set<SolDeskMember> members;

	// 메모리 확보
	public SolDeskMemberManager() {
		members = new HashSet<SolDeskMember>();

	}

	public void addMember(SolDeskMember member) {
		if(members.add(member)) {
		System.out.println(member.getMemberId() + "회원가입 완료");
	}else{
		System.out.println(member.getMemberId() + "존재");
	}

	public void showAIIMember(){
		for (SolDeskMember member : members) {
			System.out.println();
		}
	}
}
}