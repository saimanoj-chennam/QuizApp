import java.util.ArrayList;
import java.util.Scanner;

public class questionService {

    ArrayList<Question>  questions = new ArrayList<>();
    String[] SelcetedAns;

    public void loadQuestions(){
        questions.add(new Question("1","what","A","B","C","D","A"));
        questions.add(new Question("2","what","A","B","C","D","A"));
        questions.add(new Question("3","what","A","B","C","D","A"));
        questions.add(new Question("4","what","A","B","C","D","A"));
        questions.add(new Question("5","what","A","B","C","D","A"));
        SelcetedAns = new String[questions.size()];
    }




    public void diplayQuestions(){
        int i=0;
        for(Question q : questions){
            System.out.println("Question no :"+q.getQid());
            System.out.println(q.getQuestion());
            System.out.println("option no 1:"+q.getOptA());
            System.out.println("option no 2:"+q.getOptB());
            System.out.println("option no 3:"+q.getOptC());
            System.out.println("option no 4:"+q.getOptD());
            Scanner sc  = new Scanner(System.in);
            SelcetedAns[i]  = sc.nextLine();
            i++;




        }
    }

    public void displayScore(){
        int s=0;
        for(int i=0;i<questions.size();i++){
            Question qu = questions.get(i);
            String actualAns = qu.getAnswer();
            String userAns = SelcetedAns[i];

            if(actualAns.equals(userAns)){
                s++;
            }
        }
        System.out.println("your score is :"+s+"out of"+questions.size());
    }
}
