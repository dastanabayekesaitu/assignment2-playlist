public class Main {
    public static void main(String[] args) {
        Artist artistOne = new Artist("Aru Nova", "pop", 2018);
        Artist artistTwo = new Artist("The North", "rock", 2009);

        Song songOne = new Song("Night Drive", artistOne, 185);
        Song songTwo = new Song("City Lights", artistOne, 212);
        Song songThree = new Song("Open Road", artistTwo, 198);
        Song songFour = new Song("Dastan Bayekes", artistTwo, 240);

        Artist invalidArtist = new Artist(" ", null, 1800);
        Song invalidSong = new Song(null, null, -10);

        System.out.println("Artists");
        System.out.println(artistOne);
        System.out.println(artistTwo);
        System.out.println(invalidArtist);

        System.out.println();
        System.out.println("Invalid song");
        System.out.println(invalidSong);

        Playlist daily = new Playlist("Daily Mix", 5);
        Playlist favorites = new Playlist("Favorites", 5);

        daily.add(songOne);
        daily.add(songTwo);
        daily.add(songThree);
        daily.add(songFour);

        favorites.add(songOne);
        favorites.add(songThree);

        daily.playAll();
        daily.playAll();
        favorites.playAll();

        songOne.like();
        songOne.like();
        songThree.like();
        songFour.like();

        System.out.println();
        System.out.println("Shared song plays in both playlists");
        System.out.println("Daily Mix: " + daily.get(0).getPlays());
        System.out.println("Favorites: " + favorites.get(0).getPlays());

        daily.moveUp(2);
        daily.remove(3);

        System.out.println();
        System.out.println("Most played: " + daily.mostPlayed().getTitle());

        Song[] copiedSongs = daily.getSongs();
        copiedSongs[0] = null;
        System.out.println("Playlist is unchanged after editing the returned array: "
                + (daily.get(0) != null));

        System.out.println();
        daily.printReport();

        System.out.println();
        favorites.printReport();
    }
}
