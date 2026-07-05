import java.util.Comparator;

public class ArtistCompare implements Comparator<SongV2>, Comparable<SongV2> {
    @Override
    public int compare(SongV2 o1, SongV2 o2) {
        return o1.getArtist().compareTo(o2.getArtist());
    }

    @Override
    public int compareTo(SongV2 o) {
        return 0;
    }
}
