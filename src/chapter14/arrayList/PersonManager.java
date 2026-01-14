package chapter14.arrayList;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Scanner;

public class PersonManager {

	public void personMgr() {

		int select;
		Person p;

		// Person객체들만 저장할 ArrayList (personarr)
		ArrayList<Person> peronarr = new ArrayList<Person>();

		while (true) {
			System.out.print("(1)회원가입, (2)정보삭제,(3)정보검색,(4)종료:");

			Scanner sc = new Scanner(System.in);
			select = sc.nextInt();

			switch (select) {
			case 1: {
				p = new Person();
				System.out.println("---정보를 추가합니다---");
				System.out.print("이름 : ");
				p.setName(sc.next());
				System.out.print("나이 : ");
				p.setAge(sc.nextInt());
				System.out.print("전화번호 : ");
				p.setTel(sc.next());
				peronarr.add(p);
				System.out.println("회원가입 완료");
			}
				break;

			case 2: {
				System.out.println("---정보를 삭제합니다---");

				System.out.println("---정보를 삭제합니다--");
				System.out.print("탈퇴회원 이름: ");
				String name = sc.next();

				for (int i = 0; i < peronarr.size(); i++) {
					if (peronarr.get(i).getName().equals(name)) {
						peronarr.remove(i);
						System.out.println(name + "님의 정보가 삭제되었습니다.");
						break;
					} else {
						if (i + 1 == peronarr.size());
						System.out.println(name + "님의 정보가 존재하지않는 이름.");
					}
				}
			}
				break;
			case 3: {
				System.out.println("---정보를 출력합니다--");
				System.out.println("등록인원은 " + peronarr.size() + "명");
				System.out.println("---정보를 검색합니다---");

				Iterator<Person> it = peronarr.iterator();

				while (it.hasNext()) {
					p = it.next();
					System.out.println("이름" + p.getName());
					System.out.println("나이" + p.getAge());
					System.out.println("전화번호" + p.getTel());
				}

			}

			default:
				System.out.println("프로그램 종료");
				return;
			}

		}
	}
}
