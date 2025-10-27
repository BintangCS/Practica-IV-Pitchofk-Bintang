package entidades;

public class Review {
    private int rewiewid;
    private String title;
    private String artist;
    private String url;
    private double score;
    private int best_new_music;
    private String author;
    private String author_type;
    private String pub_date;
    private int pub_weekday;
    private int pub_day;
    private int pub_month;
    private int pub_year;

    public Review(int rewiewid, String title, String artist, String url, double score, int best_new_music, String author, String author_type, String pub_date, int pub_weekday, int pub_day, int pub_month, int pub_year) {
        this.rewiewid = rewiewid;
        this.title = title;
        this.artist = artist;
        this.url = url;
        this.score = score;
        this.best_new_music = best_new_music;
        this.author = author;
        this.author_type = author_type;
        this.pub_date = pub_date;
        this.pub_weekday = pub_weekday;
        this.pub_day = pub_day;
        this.pub_month = pub_month;
        this.pub_year = pub_year;
    }

    public Review(int id, String title, String artist, double score, String pubDate, boolean bestNewMusic) {
    }

    public int getRewiewid() {
        return rewiewid;
    }

    public void setRewiewid(int rewiewid) {
        this.rewiewid = rewiewid;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getArtist() {
        return artist;
    }

    public void setArtist(String artist) {
        this.artist = artist;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public double getScore() {
        return score;
    }

    public void setScore(int score) {
        this.score = score;
    }

    public int getBest_new_music() {
        return best_new_music;
    }

    public void setBest_new_music(int best_new_music) {
        this.best_new_music = best_new_music;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public String getAuthor_type() {
        return author_type;
    }

    public void setAuthor_type(String author_type) {
        this.author_type = author_type;
    }

    public String getPub_date() {
        return pub_date;
    }

    public void setPub_date(String pub_date) {
        this.pub_date = pub_date;
    }

    public int getPub_weekday() {
        return pub_weekday;
    }

    public void setPub_weekday(int pub_weekday) {
        this.pub_weekday = pub_weekday;
    }

    public int getPub_day() {
        return pub_day;
    }

    public void setPub_day(int pub_day) {
        this.pub_day = pub_day;
    }

    public int getPub_month() {
        return pub_month;
    }

    public void setPub_month(int pub_month) {
        this.pub_month = pub_month;
    }

    public int getPub_year() {
        return pub_year;
    }

    public void setPub_year(int pub_year) {
        this.pub_year = pub_year;
    }
}
