public class Main {
    public static void main(String[] args) {

       questionService qs = new questionService();
       qs.loadQuestions();
       qs.diplayQuestions();
       qs.displayScore();
    }
}