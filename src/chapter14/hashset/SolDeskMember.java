package chapter14.hashset;

public class SolDeskMember {

	private int memberId;
	private int memberName;

	public SolDeskMember() {

	}

	public int getMemberId() {
		return memberId;
	}

	public void setMemberId(int memberId) {
		this.memberId = memberId;
	}

	public int getMemberName() {
		return memberName;
	}

	public void setMemberName(int memberName) {
		this.memberName = memberName;
	}

	public SolDeskMember(int memberId, int memberName) {
		super();
		this.memberId = memberId;
		this.memberName = memberName;

	}

	@Override
	public int hashCode() {
		return memberId;
	}

	@Override
	public boolean equals(Object obj) {
		
		if(obj instanceof SolDeskMember) {
			SolDeskMember member = (SolDeskMember)obj;
			return this.memberId == member.memberId || this.memberName.equals(member.getMemberName())
		}
		return super.equals(obj);
}
	
}
