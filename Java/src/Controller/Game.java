package Controller;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Random;

import Model.DAO;
import Model.DTO;
import View.GameView;

public class Game {
	GameView view = new GameView();
	DAO dao = new DAO();
	BGM bgm = new BGM();
	
	int hCount = 0; // 행맨 카운트
	int hintCount = 0; // 힌트 카운트
	ArrayList<Character> usedInput = new ArrayList<>(); // 사용한 입력 저장
	boolean equal = false; // 동일한 값이 있으면 true / 없으면 false
	char[] ansArray; // 단어의 char 배열
	char[] userArray; // 사용자가 입력한 값의 char 배열

	public void playGame() {
		// 난이도 설정 및 단어 가져오기
		String level = view.level();
		String answer = wordImport(level);
		ansArray = answer.toCharArray();
		userArray = new char[answer.length()];

		while (true) {
			// 현재 상태 출력
			view.display(userArray, usedInput, hCount);
			// 힌트 처리
			if (hCount >= 3 && hintCount == 0 && !equal) {
				System.out.printf("목숨이 %d번 남았습니다.\n", 6 - hCount);
				if (view.askHint()) {
					hintCount++;
					DTO hint = dao.hint(new DTO(answer), level);
					
//					hint = getHint(answer, level);
					if (hint != null) {
						System.out.println("힌트 : " + hint.getEx());
						bgm.chance();
					}
				} else {
					hintCount = 0;
				}
				
			}

			// 사용자 입력 처리
			char input = view.userInput();
			if (usedInput.contains(input)) {
				System.out.println("이미 입력한 값입니다.");
				continue;
			}

			// 정답 확인
			// 입력을 받을 때마다 equal을 false로 초기화
			boolean equal = checkInput(input);
			// 하나라도 동일한 값이 없다면 행맨 카운트를 추가하고 행맨 그림 그리기
			if (!equal) {
				hCount++;
				bgm.cry();
				// 단어 안에 없는 알파벳을 ArrayList에 저장
				usedInput.add(input);
			}

			
			// 게임 종료 조건 확인
			if (gameOver(answer)) {
				break;
			}
		}
	}

	// 단어 가져오기
	// 단어 가져오기
	public static String wordImport(String level) {
		DAO dao = new DAO();
		ArrayList<DTO> dtos = dao.word(level); // dtos에 DB에서 가져온 테이블을 저장
		ArrayList<String> words = new ArrayList<>(); // words에 dtos에 담긴 단어들을 저장
		for (DTO dto : dtos) {
			words.add(dto.getName());
		}
		Random random = new Random();
		return words.get(random.nextInt(words.size())); // words에 담긴 랜덤한 단어 하나를 리턴
	}

	// 단어에 사용자가 입력한 값이 있는지 비교
	// 동일한 값이 있다면 userArray[]에 값 넣기
	public boolean checkInput(char input) {
		boolean equal = false;
		for (int i = 0; i < ansArray.length; i++) {
			if (ansArray[i] == input) {
				userArray[i] = input;
				bgm.coin();
				equal = true;
			}
		}
		return equal;
	}

	// 게임 종료 확인
	public boolean gameOver(String answer) {
		// 정답을 맞췄을 때
		if (Arrays.equals(ansArray, userArray))	{
			bgm.victory();
			view.showAnswer(answer, true);
			return true;
		}

		// 실패(행맨 카운트가 6이상일 때)
		if (hCount >= 6) {
			bgm.die();
			view.showAnswer(answer, false);
			return true;
		}
		return false;
	}
	
//	// 힌트를 불러오는 메소드
//	public static DTO getHint(String answer, String level) {
//		DAO dao = new DAO();
//		DTO dto = new DTO(answer);
//		return dao.hint(dto, level);
//	}

}
