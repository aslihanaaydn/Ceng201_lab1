/**
 * Name:        Aslıhan Aydın
 * Student ID:  230446017
 * Date:        06.10.2026
 */
public class PlaylistDemo {
    public static void main(String[] args) {

        System.out.println("=== Playlist Track Demo ===\n");

        // track test
        Track defaultTrack = new Track();
        System.out.println("Default Track:");
        System.out.println(defaultTrack);
        System.out.println();

        // tıtle
        Track titleOnlyTrack = new Track("Neon Lights");
        System.out.println("Title-only track:");
        System.out.println(titleOnlyTrack);
        System.out.println();

        // tıtle and artıst
        Track titleArtistTrack = new Track("Ocean Drive", "Midnight Pulse");
        System.out.println("Title + Artist Track:");
        System.out.println(titleArtistTrack);
        System.out.println();



        // all
        Track fullTrack = new Track("Raindrop Waltz", "Clara Voss", 210, false);
        System.out.println("Full Track (non-explicit):");
        System.out.println(fullTrack);
        System.out.println();


        System.out.println("Invalid Duration Test:");
        Track invalidTrack = new Track("Broken Clock", "Static Noise", -45, false);
        System.out.println(invalidTrack);
        System.out.println();



        Track getterTestTrack = new Track("Stardust", "Stellar Echo", 242, true);
        System.out.println("Getter Test:");
        System.out.printf("%-10s %s%n", "Title:", getterTestTrack.getTitle());
        System.out.printf("%-10s %s%n", "Artist:", getterTestTrack.getArtist());
        System.out.printf("%-10s %s%n", "Duration:", getterTestTrack.getDurationFormatted());
        System.out.printf("%-10s %s%n", "Explicit:", getterTestTrack.isExplicit());
    }
}