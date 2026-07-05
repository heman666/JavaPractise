import java.util.Collections;
import java.util.List;

public class JukeBoxV3 {
    public static void main(String[] args) {
        JukeBoxV3.go();
    }

    public static void go(){
        List<SongV2> list = MockSongs.getSongsV2();
        System.out.println(list);

        Collections.sort(list);
        System.out.println(list);

        ArtistCompare artistCompare = new ArtistCompare();
        list.sort(artistCompare);
        System.out.println(list);
    }
}
