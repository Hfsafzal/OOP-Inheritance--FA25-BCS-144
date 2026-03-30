class Media {
    int fileSize;
    int duration;

    Media(int fileSize,  int duration)
	{
       this.fileSize =fileSize;
        this.duration =duration;
    }

    void play()
	{
      System.out.println("Playing");
    }

    void pause()
	{
        System.out.println("Pausing");
    }

    void stop()
	{
       System.out.println("Stopping media");
    }

    void display()
	{
        System.out.println("File Size : "+ fileSize+ " MB");
        System.out.println("Duration : "+ duration +" mins");
    }

    public String toString() 
	{
        return "Media[fileSize=" + fileSize+ ", duration="+ duration + "]";
    }
}