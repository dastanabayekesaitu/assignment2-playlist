# Playlist

## 1. What the program does

This project is a small music playlist program written in Java. It has three main classes: Artist, Song, and Playlist. A song belongs to one artist, and the same song can be added to different playlists. The program can play songs, add likes, change song order, remove songs, and show playlist information.

![UML class diagram](docs/classes.png)

## 2. How to run

You need Java 17 or newer and IntelliJ IDEA.

1. Open the `assignment2-playlist` folder in IntelliJ IDEA.
2. Make sure the project uses Java 17 or newer.
3. Open the project terminal.
4. Compile the files:

```bash
javac -d out src/*.java
```

5. Run the main program:

```bash
java -cp out Main
```

6. Run the tests:

```bash
java -cp out LabTests
```

All tests should pass. The program output and test output screenshots must be added to `docs/screenshots/`.

## 3. Encapsulation and relationships

The `getArtist()` method can return the artist object because the Artist class has only final fields and no setters. The object cannot be changed through this reference.

The `getSongs()` method returns a new array because an array can be changed. If the playlist returned its original array, another part of the program could replace or remove its song references. A new array protects the playlist structure.

The relationship between Playlist and Song is aggregation because a song can exist without a playlist. The same song object can also be used in more than one playlist.

## 4. Bug and AI use

One bug I checked was removing a song from the middle of a playlist. If the next songs are not shifted to the left, the playlist can contain an empty position. I fixed it by moving each following song one position to the left and setting the last used position to null.

AI use: I used AI to correct grammatical errors in the README.
