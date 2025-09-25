package Task_1;

import java.util.List;

public class Gallows {
    private int mxHp;
    private int hp;
    private static final List<String> words = List.of("Server", "Java", "Python", "Readme", "Firewall", "Kotlin", "Pascal", "Ruby");
    private final String chosenWord = words.get((int)(Math.random() * 7));
    private String user_word =  "_".repeat(chosenWord.length());
    public void setUser_word(String letter){
        int index = chosenWord.indexOf(letter);
        if(index == -1){
            index = 0;
            StringBuilder sb = new StringBuilder(user_word);
            sb.setCharAt(index, letter.toUpperCase().charAt(0));
            user_word = sb.toString();
        }
        for(int i = 0; i < chosenWord.length(); i++){
            if(chosenWord.charAt(i) == letter.charAt(0)){
                StringBuilder sb = new StringBuilder(user_word);
                sb.setCharAt(i, letter.charAt(0));
                user_word = sb.toString();
            }
        }
    }
    public String getUser_word(){
        return user_word;
    }
    public Gallows() {
    }
    public void setHp(int hp) {
        this.hp = hp;
        this.mxHp = hp;
    }
    public int getHp() {
        return hp;
    }
    public void decrHp() {
        hp -= 1 ;
    }

    public String getChosenWord() {
        return chosenWord;
    }
    public boolean checkWord(char letter) {
        return chosenWord.contains(String.valueOf(letter));
    }
    public void drawGallows(int mxHp, int hp) {

            int used = mxHp - hp;
            int stage = (int) Math.round(used * 10.0 / mxHp);
            if (stage < 0) stage = 0;
            if (stage > 10) stage = 10;
            boolean rope     = stage >= 1;
            boolean head     = stage >= 2;
            boolean neck     = stage >= 3; // шея / начало туловища
            boolean torso    = stage >= 4;
            boolean armL     = stage >= 5;
            boolean armR     = stage >= 6;
            boolean legL     = stage >= 7;
            boolean legR     = stage >= 8;
            boolean deadEyes = stage >= 9; // "X" вместо головы

            StringBuilder sb = new StringBuilder(256);

            sb.append("  +---+\n");
            sb.append("  |   |\n");
            sb.append("  |   ");
            if (head) {
                sb.append(deadEyes ? 'X' : 'O');
            } else if (rope) {
                sb.append('|');
            } else {
                sb.append(' ');
            }
            sb.append('\n');

            sb.append("  |  ");
            char left = armL ? '/' : ' ';
            char body = (torso || neck) ? '|' : ' ';
            char right = armR ? '\\' : ' ';
            sb.append(left).append(body).append(right).append('\n');

            sb.append("  |  ");
            char legLeft = legL ? '/' : ' ';
            char legRight = legR ? '\\' : ' ';
            sb.append(legLeft).append(' ').append(legRight).append('\n');

            sb.append(" _|_\n");
            sb.append("|   |____\n");
            sb.append("|________|\n");
            System.out.print(sb);
    }
    public int getMxHp() {
        return mxHp;
    }
}
