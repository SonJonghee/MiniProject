package View;

public class Tutorial {
	
	public void tuto(){
		//tutorial 아스키아트 넣을 수 있음 넣기
		Ascii ascii = new Ascii();
		ascii.hangman_all();
		System.out.println("""	

████████ ██    ██ ████████  ██████  ██████  ██  █████  ██      
   ██    ██    ██    ██    ██    ██ ██   ██ ██ ██   ██ ██      
   ██    ██    ██    ██    ██    ██ ██████  ██ ███████ ██      
   ██    ██    ██    ██    ██    ██ ██   ██ ██ ██   ██ ██      
   ██     ██████     ██     ██████  ██   ██ ██ ██   ██ ███████ 
   
				""");
		System.out.println("게임은 총 3개의 난이도로 되어있으며, 선택 가능합니다 !");
		System.out.println("초급은 4글자, 중급은 5글자, 상급은 6글자의 단어를 맞춰주시면 됩니다.");
		System.out.println("기회는 6번 !! 당신의 스틱맨을 교수형에 처하지 않게 도와주세요 ㅜ~ㅜ");
		System.out.println();
	}
}


