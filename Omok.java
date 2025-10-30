package ohmok;

import java.util.Scanner;
// p1 -> 입력( , ) -> 빈칸여부 -> 넣고 -> 출력 -> 승리x -> p2
// p2 -> 입력( , ) -> 빈칸여부 -> 넣고 -> 출력 -> 승리x -> p1
// 승리체크(승리) -> 출력 후 ->종료
public class Omok {

	 public static void main(String[] args) {
	        Player user = new Player("사용자", "O");
	        Player computer = new Player("컴퓨터", "X");
	        Board board = new Board(19); //사이지 19
	        play(board, user, computer);
	    }
	    private static void play(Board board, Player user, Player computer) {
	    	Scanner sc = new Scanner(System.in);
	        Player current = user;
	    	board.print();
	    	
	    	while(true) {
	    		 System.out.printf("[%s/%s] 차례입니다. (행 열) 입력 → ", current.name, current.stone);
	             String line = sc.nextLine().trim(); // 한 줄 입력

	             if (line.isEmpty()) {
	                 System.out.println("빈 입력입니다. 예) 10 A");
	                 continue;
	             }
	             String[] parts = line.split("\\s+");
	             if(parts.length !=2) {
	            	 System.out.println("행과 열을 공백 하나로 구분. 예) 10 A");
	            	 continue;
	             }

	             int r, c;
	             // try-catch사용
	             try {
	            	 // 행 번호: 1부터 시작하므로 -1 해줌
					 // 걍 0으로 변경함
					r = Integer.parseInt(parts[0]);
	            	//r = Integer.parseInt(parts[0]) - 1;

	            	 // 열: 알파벳을 숫자로 변환 (A=0, B=1, ...)
	            	 String colInput = parts[1].toUpperCase();
	            	 if (colInput.length() != 1 || colInput.charAt(0) < 'A' || colInput.charAt(0) > 'Z') {
	            		 System.out.println("열은 알파벳(A-Z)으로 입력하세요. 예) 10 A");
	            		 continue;
	            	 }
	            	 c = colInput.charAt(0) - 'A';
	             }catch (NumberFormatException e) {
	                 System.out.println("올바른 형식으로 입력하세요. 예) 10 A");
	                 continue;
	             }
	             //유효성 검사
	             if (!board.inBounds(r, c)) {
	            	 System.out.println("바둑판 벗어남!!!!");
	            	 continue;
	             }
	             if (!board.isEmpty(r, c)) {
	            	 System.out.println("이미 자리 있음!!!");
	            	 continue;
	             }
	             // 놓음
	             board.placeStone(r, c, current.stone);
	             // 돌 올림
	             board.print();
	             
	             //승리 체크
	             if (board.checkWin(r, c, current.stone)) {
	                 System.out.printf("[%s/%s] 승리!\n", current.name, current.stone);
	                 break;
	             }
	             current = (current == user) ? computer : user;
	             
	    	}
	    	sc.close();
	    }
	    
	    
	}
