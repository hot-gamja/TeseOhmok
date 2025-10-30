package TestOmack;

public class Board {
	int size;
	String[][] map;
	//보드 비칸
	Board(int size){ 
		this.size = size;
		map = new String[size][size];
		for (int row = 0; row < size; row++)
			for(int col = 0; col <size; col++) {
				map[row][col] = " . ";
			}
	}
	
	public void print() {
		// 보드 내용 출력 (각 행 앞에 행 번호 표시)
		for (int row = 0; row < size; row++) {
			System.out.printf("%2d ", row);  // 행 번호 (0부터 시작)
			for (int col = 0; col < size; col++) {
				System.out.print(" " + map[row][col]);
			}
			System.out.println();
		}

		// 열 레이블 출력 (아래 부분에 A, B, C, ... 표시)
		System.out.print("   ");  // 행 번호 공간만큼 들여쓰기
		for (int col = 0; col < size; col++) {
			System.out.printf("  %c ", (char)('A' + col));
		}
		System.out.println();
	}
	void placeStone(int r, int c, String stone) {
	    map[r][c] = " " + stone + " ";   // " O " 또는 " X "
	}

	// 보드 사이즈 벗어나느지 메소드
	boolean inBounds(int r, int c) {
		return r >= 0 && r< size && c>=0 && c< size;
	}
	// 보드  비워져 있는지 메소드
	boolean isEmpty(int r, int c) {
		return map[r][c].equals(" . ");
	}
	//승리체크
	boolean checkWin(int r, int c, String stone) {
		// stone 형식을 맵에 저장된 형식과 맞춤 (" O " 또는 " X ")
		String formattedStone = " " + stone + " ";

		int[][] dirs = {{0,1} ,{1,0},{1,1},{-1,1} };

		for (int [] d: dirs) {
			int dr = d[0];
			int dc = d[1];
			int count =1 ; // 현재 놓은 돌

			int nr = r + dr;
			int nc = c + dc;

			// + 방향 돌 세기
			while (inBounds(nr, nc) && map[nr][nc].equals(formattedStone)) {
				count++;
				nr += dr;
				nc += dc;
			}
			// - 방향 돌 세기
			nr = r - dr;
			nc = c - dc;

			while (inBounds(nr, nc) && map[nr][nc].equals(formattedStone)) {
				count++;
				nr -= dr;
				nc -= dc;
			}
			// 정확히 5개일 때만 승리
			if(count == 5) {
				return true;
			}
		}
		//아니면 false
		return false;
		}
	}
	


