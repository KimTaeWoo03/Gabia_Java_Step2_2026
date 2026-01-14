package chapter09;

public class HttpServletMain_03 {

	public static void main(String[] args) {
		
		HttpServlet c1 = new LoginService();
		HttpServlet c2 = new FileDownloadService();
			
		c1.service();
		c2.service();
		
	}
	//public static void method(HttpServlet http) {
	//	http.service(); <-방식2
	
	//methode
	
}
