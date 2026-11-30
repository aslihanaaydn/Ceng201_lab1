/**
 * Name:        Aslıhan Aydın
 * Student ID:  230446017
 * Date:        06.10.2026
 */
public class Track {
    // prıvate part
    private String title;
    private String artist;
    private int durationSeconds;
    private boolean isExplicit;



    // default
    public Track() {
        this("Unknown Title", "Unknown Artist", 0, false);
    }

    // tıtle
    public Track(String title) {
        this(title, "Unknown Artist", 0, false);
    }

    // tıtle artıst
    public Track(String title, String artist) {
        this(title, artist, 0, false);
    }

    // all
    public Track(String title, String artist, int durationSeconds, boolean isExplicit) {
        this.title = title;
        this.artist = artist;


        if (durationSeconds < 0) {
            System.out.println("Warning: Invalid duration. Setting to 0.");
            this.durationSeconds = 0;
        } else {
            this.durationSeconds = durationSeconds;
        }

        this.isExplicit = isExplicit;
    }


    public String getTitle() {
        return title;
    }

    public String getArtist() {
        return artist;
    }

    public int getDurationSeconds() {
        return durationSeconds;
    }

    public boolean isExplicit() {
        return isExplicit;
    }


    public String getDurationFormatted() {
        int minutes = durationSeconds / 60;
        int seconds = durationSeconds % 60;
        return String.format("%d:%02d", minutes, seconds);
    }


    @Override
    public String toString() {
        return "\"" + title + "\" by " + artist + " [" + getDurationFormatted() + "]";
    }
}