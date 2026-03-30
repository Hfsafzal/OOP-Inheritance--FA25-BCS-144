public class Main 
{
    public static void main(String[] args)
	{
        Podcast p = new Podcast(500, 60, 320, "TAME IMPALA", "Hafsa", 10);
        p.play();
        p.pause();
        p.stop();
        System.out.println("\nINFORMATION DISPLAY-");
        p.display();
        System.out.println("\nOUTPUT");
        System.out.println(p.toString());
    }
}