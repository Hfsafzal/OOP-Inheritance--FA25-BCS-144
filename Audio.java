class Audio extends Media 
{
    int bitrate;
    String artist;

    Audio(int fileSize, int duration, int bitrate, String artist) {
        super(fileSize, duration);
        this.bitrate=bitrate;
        this.artist=artist;
    }

    void display() 
	{
        super.display();
        System.out.println("Bitrate: " + bitrate + "kbps");
        System.out.println("Artist: " + artist);
    }

    public String toString()
	{
        return "Audio[" + super.toString() + ", bitrate=" + bitrate + ", artist=" + artist + "]";
    }
}