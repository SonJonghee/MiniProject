import java.util.ArrayList;
import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;

import Model.DAO;
import Model.DTO;

public class temp {

	public static void main(String[] args) {

		// 행맨

		// 1. 메인 메뉴 (게임 시작, 튜토리얼 분기)
		// 2. 튜토리얼 - 게임 방법에 대해 설명
		// ---
		// 3. 게임 시작 시 난이도 설정
		// 4. 난이도 ex) 초급 - 4글자, 중급 - 5글자, 고급 - 6글자
		Scanner sc = new Scanner(System.in);

		String hintMessage = "목숨이 3번 남으셨습니다.";
		boolean ox = true;
		int hintCount = 0;
		boolean x = true; // 사용자가 난이도를 선택 했을 때 잘못 입력하면 false/ 아니라면 true
		String level = null;

		while (x) {
			System.out.println("난이도를 선택해 주세요(초급/중급/상급)");
			level = sc.next();
			switch (level) {
			case "초급":
				System.out.println(level + "을 선택하셨습니다.");
				x = false;
				break;
			case "중급":
				System.out.println(level + "을 선택하셨습니다.");
				x = false;
				break;
			case "상급":
				System.out.println(level + "을 선택하셨습니다.");
				x = false;
				break;
			default:
				System.out.println("잘못 입력하셨습니다.");
				x = true;
			}
		}

		ArrayList<Character> usedInput = null; // 이미 입력한 값을 모아놓을 거임
		int hCount = 0; // 행맨 카운트
		boolean equal = false; // 동일한 값이 있으면 true / 없으면 false
		char[] ansArray; // 단어의 char 배열
		char[] userArray; // 사용자가 입력한 값의 char 배열

		usedInput = new ArrayList<Character>();
		// 5. 난이도 선택 후 DB에서 단어 가져오기
		Random rm = new Random();
		DAO dao = new DAO();
		DTO dto = new DTO();

		ArrayList<String> randomWord = new ArrayList<String>();

		ArrayList<DTO> dto1 = new ArrayList<>();

		dto1 = dao.word(level);

		for (int i = 0; i < dto1.size(); i++) {
			randomWord.add(dto1.get(i).getName());
		}
		String answer = randomWord.get(rm.nextInt(randomWord.size()));

		// 6. 가져온 단어를 char로 변환해서 배열에 담기, 사용자에게 입력 받을 배열(userArray[])을 생성하고
		// 배열 크기를 단어 길이로 설정
		ansArray = answer.toCharArray();
		userArray = new char[answer.length()];

		while (true) {
//				System.out.println(equal);
			// 10. 행맨 카운트가 일정 이상이라면 사용자에게 힌트를 출력할 수 있게 하기
			if (hCount >= 3 && hintCount == 0 && ox == false) {
				System.out.println();
				System.out.println(hintMessage);
				hintMessage = "";
				System.out.println("힌트를 사용하시겠습니까? (Y를 입력할 시 힌트가 출력됩니다.)");
				String hintChoice = sc.next();
				if (hintChoice.equals("Y") || hintChoice.equals("y")) {
					System.out.println("힌트를 사용하셨습니다.");
					hintCount++;
					String name = answer;
					dto = new DTO(name);
					DTO dto2 = dao.hint(dto, level);
					if (dto2 != null) {
						System.out.println("힌트 : " + dto2.getEx());
					}
				} else {
					System.out.println("힌트를 사용하지 않으셨습니다.");
					hintCount = 0;
				}

			}

			// 7. 사용자에게 글자를 입력받기
			// 사용자에게 게임화면 보여주기
			System.out.println("행맨 카운트 : " + hCount);
			for (int i = 0; i < userArray.length; i++) {
				if (userArray[i] == 0) { // 초기화된 자리에는 '_' 출력
					System.out.print("_ ");
				} else {
					System.out.printf("[%c] ", userArray[i]);
				}
			}
			System.out.println();
			// 사용자가 이미 입력한 값을 보여주기
			System.out.println(usedInput);
			char input = sc.next().charAt(0);

			// 소문자, 대문자 외에 입력했을 때 입력받지 않기
			// A~Z, a~z
			if (!String.valueOf(input).matches("[A-Za-z]")) {
				System.out.println("알파벳만 입력해주세요");
				continue;
			}

			// 소문자를 입력했을 때 대문자로 변환
			if (String.valueOf(input).matches("[a-z]")) {
				input = Character.toUpperCase(input);
			}

//			if (!(65 <= input && input <= 90) && !(97 <= input && input <= 122))
//			대문자에서 32를 더하면 소문자가 되고 소문자에서 32를 빼면 대문자가 되는 것을 이용
//			input -= 32;

			// 입력한 값을 다시 입력하면 이미 사용했다고 사용자에게 알려주기
			if (usedInput.contains(input)) {
				System.out.println("이미 입력한 값임");
				ox = true;
				continue;

			}

			equal = false; // 입력을 받을 때마다 equal을 false로 초기화
			ox = true;
			// 8. 단어에 사용자가 입력한 값이 있는지 비교
			// 동일한 값이 있다면 userArray[]에 값 넣기
			for (int i = 0; i < answer.length(); i++) {
				if (ansArray[i] == input) {
					userArray[i] = input;
					equal = true;
					ox = true;
				}
			}

			// 9. 하나라도 동일한 값이 없다면 행맨 카운트를 추가하고 행맨 그림 그리기
			if (!equal) {
				hCount++;
				// 단어 안에 없는 알파벳을 ArrayList에 저장
				usedInput.add(input);
				ox = false;
			}

			// 11. 사용자가 답을 맞췄을 때는 승리 문구 출력 / 행맨 카운트가 6이라면 행맨 문구(실패) 문구 출력

			// 정답을 맞췄을 때
			if (Arrays.equals(ansArray, userArray)) {
				System.out.println("축하합니다!\n정답은 " + answer + "입니다.");
				break;
			}

			// 실패(행맨 카운트가 6이상일 때)
			if (hCount >= 6) {
				System.out.println("HANGMAN");
				break;
			}

		}
		sc.close();
	}
	
	
}