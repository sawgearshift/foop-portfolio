// riu maiev cleis d. binan 12bobola 10/12/26
public class Binan {
    public static void main(String[] args) {
        int totalSeconds = 4000;
        
        int minutes = (totalSeconds % 3600) / 60;
        int hours = totalSeconds / 3600;
        int seconds = totalSeconds % 60;
        
        System.out.println(totalSeconds + " seconds = " + hours + " hr " + minutes + " min " + seconds + " sec ");
        
        //avg
        
        int score1 = 85;
        int score2 = 90;
        int score3 = 78;
        
        double average = (double) (score1 + score2 + score3) / 3;
        
        System.out.println("Average of 85, 90, 78 = " + average);
        
        System.out.println("Is 4000 even? " + (totalSeconds % 2 == 0));
        
    }
}