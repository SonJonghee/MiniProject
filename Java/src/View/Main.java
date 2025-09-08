package View;

import java.util.Scanner;

import Controller.BGM;
import Controller.Game;

public class Main {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		Ascii ascii = new Ascii();
		
		BGM bgm = new BGM();
		
		bgm.chill();
		while(true) {
			ascii.hangman();
			System.out.println("[1] 게임 시작	[2] 튜토리얼	[3] 게임 종료");
			System.out.print(">> ");
			int input = sc.nextInt();
			// nextInt() 호출 후 남은 개행 문자를 소비하기 위해 추가로 nextLine()을 한 번 호출한 후,
			// 실제 입력을 받도록 해야 함.
			sc.nextLine();
			if (input == 1) {
				Game game = new Game();
				game.playGame();
				
				System.out.println("다시 플레이하시겠습니까? (Y/N)");
				System.out.print(">> ");
				String input2 = sc.next();
				// n이나 N을 입력하면 종료
				if (input2.equalsIgnoreCase("N")) {
					System.out.println("게임을 종료합니다");
					break;
				}
			} else if (input == 2) {
				Tutorial tuto = new Tutorial();
				tuto.tuto();
				System.out.println("확인했으면 Enter");
				String input2 = sc.nextLine();
				if (input2.isEmpty()) {
					continue;
				}
			} else if (input == 3) {
				System.out.println("게임을 종료합니다");
				break;
			}
			else {
				System.out.println("정확한 값을 입력해주세요.");
			}
		}
		
		sc.close();
	}
}