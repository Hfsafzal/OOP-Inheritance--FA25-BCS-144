class Podcast extends Audio 
{
    String hostName;
    int episodeNumber;

    Podcast(int fileSize, int duration,int bitrate, String artist,String hostName, int episodeNumber) 
	{
      super(fileSize, duration, bitrate, artist);
        this.hostName= hostName;
       this.episodeNumber = episodeNumber;
    }

    void display() 
	{
        super.display();
       System.out.println("Host: "+ hostName);
        System.out.println("Episode Number: " + episodeNumber);
    }

    public String toString()
	{
        return "Podcast[" + super.toString()+", host=" + hostName +", episode=" + episodeNumber + "]";
    }
}