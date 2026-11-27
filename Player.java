package PROJECTTOURJAV;


public class Player {

    // Data dilindungi menggunakan private
    private String nickname;
    private int kills;

    // Constructor
    public Player(String nickname) {
        this.nickname = nickname;
        this.kills = 0;
    }

    // Getter untuk nickname
    public String getNickname() {
        return nickname;
    }

    // Getter untuk kills
    public int getKills() {
        return kills;
    }

    // Setter untuk kills
    public boolean setKills(int kills) {
        if (kills < 0) {
            return false;
        }

        this.kills = kills;
        return true;
    }
}
