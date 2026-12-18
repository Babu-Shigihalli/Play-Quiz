package QuizConsole;

import java.util.Scanner;

public class QuetionService {
	
	Quetions[] quetion = new Quetions[5];
	String select[] = new String[5];
	Scanner sc = new Scanner(System.in);
	
	public QuetionService() {
		quetion[0]= new Quetions(1,"What is the size of the byte data type in Java?","1","2","8","4","1");
        quetion[1]= new Quetions(2,"What is the size of the int  data type in Java?","1","2","8","4","4");
        quetion[2]= new Quetions(3,"What is the size of the double data type in Java?","16","2","8","4","8");
        quetion[3]= new Quetions(4,"What is the size of the char data type in Java?","1","2","8","4","2");
        quetion[4]= new Quetions(5,"What is the size of the boolean data type in Java?","1","2","8","4","1");
        
	}
	
	
	public void playQuiz() {
		
		int i=0;
		for(Quetions q: quetion) {
			
			System.out.println("Question No:"+q.getID()+") "+ q.getQuetion());
			System.out.println(q.getOpt1());
			System.out.println(q.getOpt2());
			System.out.println(q.getOpt3());
			System.out.println(q.getOpt4());
			select[i]=sc.nextLine();
			i++;
		}
		
		System.out.println();
		
		for(String s: select) {
			System.out.println(s);
		}
	
	}
	
	public void Score() {
		int score =0;
		for(int i=0; i<quetion.length;i++) {
			Quetions que = quetion[i];
			String actualAnswer= que.getAnswer();
			String userAnswer = select[i];
			if(actualAnswer.equals(userAnswer)) {
				score++;
		}	
		}
		
		System.out.println("Youer Score is: "+score);
	}

}
