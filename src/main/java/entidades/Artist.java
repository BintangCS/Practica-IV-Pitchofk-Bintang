package entidades;

public class Artist {
    private int reviewid;
    private String artist;

    public Artist(int reviwid, String artist) {
        this.reviewid = reviwid;
        this.artist = artist;
    }

    public int getReviewid() {
        return reviewid;
    }

    public void setReviewid(int reviewid) {
        this.reviewid = reviewid;
    }

    public String getArtist() {
        return artist;
    }

    public void setArtist(String artist) {
        this.artist = artist;
    }
}
