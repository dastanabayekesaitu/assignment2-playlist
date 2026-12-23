public class LabTests {
    private static int passed;
    private static int failed;

    private static void check(String name, boolean condition) {
        if (condition) {
            passed++;
            System.out.println("PASS: " + name);
        } else {
            failed++;
            System.out.println("FAIL: " + name);
        }
    }

    public static void main(String[] args) {
        Artist artist = new Artist("Aru Nova", "pop", 2018);

        check("Artist keeps a valid name", artist.getName().equals("Aru Nova"));
        check("Artist replaces a blank name", new Artist(" ", "pop", 2018)
                .getName().equals("Unknown artist"));
        check("Artist replaces an invalid year", new Artist("Test", "rock", 1899)
                .getDebutYear() == 0);
        check("Artist is active in a later year", artist.isActiveIn(2026));
        check("Artist is not active before debut", !artist.isActiveIn(2017));

        Song song = new Song("Night Drive", artist, 185);
        check("Song starts with zero plays and likes",
                song.getPlays() == 0 && song.getLikes() == 0);
        check("Song replaces a missing title",
                new Song(null, artist, 100).getTitle().equals("Untitled"));
        check("Song replaces a missing artist",
                new Song("Unknown", null, 100).getArtist().getName().equals("Unknown artist"));
        check("Song rejects an invalid duration",
                new Song("Long", artist, 4000).getSeconds() == 0);
        check("Song formats duration", song.duration().equals("3:05"));
        check("Song returns unknown duration",
                new Song("Unknown length", artist, 0).duration().equals("-:--"));

        song.play();
        check("A song can be liked after a play", song.like());
        check("A second like without another play is rejected", !song.like());
        song.play();
        check("Like rate is calculated as a double", song.likeRate() == 0.5);

        Playlist playlist = new Playlist("Test list", 3);
        Song second = new Song("Second", artist, 120);
        Song third = new Song("Third", artist, 150);

        check("Playlist adds a song", playlist.add(song));
        check("Playlist rejects the same song object", !playlist.add(song));
        check("Playlist rejects null", !playlist.add(null));
        check("Playlist adds another song", playlist.add(second));
        check("Playlist gets a valid index", playlist.get(1) == second);
        check("Playlist returns null for an invalid index", playlist.get(5) == null);
        check("Playlist moves a song up", playlist.moveUp(1) && playlist.get(0) == second);
        check("Playlist rejects moving the first song up", !playlist.moveUp(0));
        check("Playlist removes a song", playlist.remove(0) == second);
        check("Playlist shifts songs after removal", playlist.get(0) == song);
        check("Playlist returns null after an invalid removal", playlist.remove(-1) == null);
        check("Playlist clears the last used cell", playlist.getCount() == 1 && playlist.get(1) == null);

        Playlist small = new Playlist("Small", 1);
        check("Playlist rejects a song when full", small.add(song) && !small.add(second));
        check("Capacity below one becomes one", new Playlist("Low", 0).getCapacity() == 1);
        check("Capacity above 100 becomes 100", new Playlist("High", 150).getCapacity() == 100);
        check("Blank playlist name gets a default", new Playlist(" ", 2).getName().equals("New playlist"));

        Playlist copyTest = new Playlist("Copy", 3);
        copyTest.add(song);
        copyTest.add(second);
        Song[] copy = copyTest.getSongs();
        copy[0] = third;
        check("getSongs returns a separate array", copyTest.get(0) == song);
        check("getSongs returns an array with count length", copy.length == copyTest.getCount());

        Playlist empty = new Playlist("Empty", 2);
        check("mostPlayed returns null for an empty playlist", empty.mostPlayed() == null);
        check("mostPlayed returns a song", copyTest.mostPlayed() != null);
        check("totalSeconds adds song durations",
                copyTest.totalSeconds() == song.getSeconds() + second.getSeconds());

        System.out.println();
        System.out.println("Passed: " + passed);
        System.out.println("Failed: " + failed);
    }
}
