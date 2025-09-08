package Controller;

import java.io.File;

import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;

public class BGM {
	public void cry() {
		try {
			// 음악 파일 경로
			File musicPath = new File("resources\\펑효과음.wav");

			if (musicPath.exists()) {
				// 오디오 스트림 생성
				AudioInputStream audioInput = AudioSystem.getAudioInputStream(musicPath);
				Clip clip = AudioSystem.getClip();
				clip.open(audioInput);
				clip.start();
				// 음악 종료 시까지 대기
				clip.drain();
			} else {
				System.out.println("파일을 찾을 수 없습니다.");
			}
		} catch (Exception ex) {
			ex.printStackTrace();
		}

	}
	
	public void victory() {
		try {
			// 음악 파일 경로
			File musicPath = new File("resources\\정답.wav");

			if (musicPath.exists()) {
				// 오디오 스트림 생성
				AudioInputStream audioInput = AudioSystem.getAudioInputStream(musicPath);
				Clip clip = AudioSystem.getClip();
				clip.open(audioInput);
				clip.start();
				// 음악 종료 시까지 대기
				clip.drain();
			} else {
				System.out.println("파일을 찾을 수 없습니다.");
			}
		} catch (Exception ex) {
			ex.printStackTrace();
		}

	}
	
	public void die() {
		try {
			// 음악 파일 경로
			File musicPath = new File("resources\\비명소리.wav");

			if (musicPath.exists()) {
				// 오디오 스트림 생성
				AudioInputStream audioInput = AudioSystem.getAudioInputStream(musicPath);
				Clip clip = AudioSystem.getClip();
				clip.open(audioInput);
				clip.start();
				// 음악 종료 시까지 대기
				clip.drain();
			} else {
				System.out.println("파일을 찾을 수 없습니다.");
			}
		} catch (Exception ex) {
			ex.printStackTrace();
		}

	}
	
	public void chance() {
		try {
			// 음악 파일 경로
			File musicPath = new File("resources\\힌트.wav");
			if (musicPath.exists()) {

				AudioInputStream audioInput = AudioSystem.getAudioInputStream(musicPath);
				Clip clip = AudioSystem.getClip();
				clip.open(audioInput);
				clip.start();

				clip.drain();
			} else {
				System.out.println("파일을 찾을 수 없습니다.");
			}

		} catch (Exception ex) {
			ex.printStackTrace();
		}
	}
	
	public void chill() {
		try {
			// 음악 파일 경로
			File musicPath = new File("resources\\chillguy.wav");
			if (musicPath.exists()) {

				AudioInputStream audioInput = AudioSystem.getAudioInputStream(musicPath);
				Clip clip = AudioSystem.getClip();
				clip.open(audioInput);
				clip.start();

				clip.drain();
			} else {
				System.out.println("파일을 찾을 수 없습니다.");
			}

		} catch (Exception ex) {
			ex.printStackTrace();
		}
	}
	
	public void coin() {
		try {
			// 음악 파일 경로
			File musicPath = new File("resources\\슈퍼마리오동전.wav");
			if (musicPath.exists()) {

				AudioInputStream audioInput = AudioSystem.getAudioInputStream(musicPath);
				Clip clip = AudioSystem.getClip();
				clip.open(audioInput);
				clip.start();

				clip.drain();
			} else {
				System.out.println("파일을 찾을 수 없습니다.");
			}

		} catch (Exception ex) {
			ex.printStackTrace();
		}
	}
	
}
