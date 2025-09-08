package View;

import java.util.ArrayList;
import java.util.Scanner;

public class GameView {

	Scanner sc = new Scanner(System.in);
	Ascii ac = new Ascii();
	
	// 난이도 선택 메소드
	public String level() {
		String level;
		while (true) {
			System.out.println("난이도를 선택해 주세요(초급/중급/상급)");
			System.out.print(">> ");
			level = sc.next();
			if (level.equals("초급") || level.equals("중급") || level.equals("상급")) {
				System.out.println(level + "을 선택하셨습니다.");
				return level;
			} else {
				System.out.println("잘못 입력하셨습니다.");
			}
		}
	}

	// 행맨 그림(아스키아트) 출력

	public void printHangMan(int hCount) {
		if (hCount == 0) {
			ac.hangman_1();
		} else if (hCount == 1) {
			ac.hangman_2();
		} else if (hCount == 2) {
			ac.hangman_3();
		} else if (hCount == 3) {
			ac.hangman_4();
		} else if (hCount == 4) {
			ac.hangman_5();
		} else if (hCount == 5) {
			ac.hangman_6();
		} 
	}

	// 현재까지의 진행 상황을 출력하는 메서드
	public void display(char[] userArray, ArrayList<Character> usedInput, int hCount) {
		printHangMan(hCount);
		System.out.println("행맨 카운트 : " + hCount);
		for (char c : userArray) {
			System.out.print(c == 0 ? "_ " : "[" + c + "] ");
		}
		System.out.println();
		System.out.println(usedInput);
	}

	// 사용자에게 문자 입력 받기
	public char userInput() {
		char input;
		while (true) {
			System.out.print("입력 : ");
			input = sc.next().charAt(0);
			System.out.println();

			// 소문자, 대문자 외에 입력했을 때 입력받지 않기
			// A~Z, a~z
			if (!String.valueOf(input).matches("[A-Za-z]")) {
				System.out.println("알파벳만 입력해주세요");
				continue;
			}

			// 소문자를 입력했을 때 대문자로 변환
			if (String.valueOf(input).matches("[a-z]")) {
				input = Character.toUpperCase(input);
				return input;
			}
		}
	}

	// 힌트 여부 입력 받기
	public boolean askHint() {
		System.out.println("힌트를 사용하시겠습니까? (Y를 입력할 시 힌트가 출력됩니다.)");
		System.out.print(">> ");
		String hintChoice = sc.next();
		return hintChoice.equalsIgnoreCase("Y");
	}

	// 정답 출력
	public void showAnswer(String answer, boolean isWin) {
		if (isWin) {
			System.out.println("축하합니다!\n정답은" + answer + " 입니다.");
		} else {
			ac.dead();
			System.out.println("정답은 " + answer + " 이었습니다.");
		}
	}

}
