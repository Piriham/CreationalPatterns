import java.util.ArrayList;
import java.util.List;

class Warrior implements Cloneable {
    String name;
    String weapon;
    Integer hp;
    List<String> skills;
    // original constructor
    Warrior(String name,String weapon,Integer hp, List<String> skills) {
        this.name = name;
        this.weapon = weapon;
        this.hp = hp;
        this.skills = skills;
    }
    @Override
    public Warrior clone() {
        try {
            Warrior cloned = (Warrior) super.clone();
            // deep copy
            cloned.skills = new ArrayList<>(this.skills);
            return cloned;
        } catch(CloneNotSupportedException e) {
            return null;
        }
    }
    public void describe() {
        System.out.println("Name: "+name+", Weapon: "+weapon+", hp: "+hp+", skills: "+skills);
    }
}
public class Prototype {
    public static void main(String[] args) {
        Warrior original = new Warrior("paratrooper", "rifle", 50, new ArrayList<>(List.of("Run","Block")));

        Warrior clone1 = original.clone();
        Warrior clone2 = original.clone();

        clone1.name = "robot";
        clone1.weapon = "lasers";
        clone1.hp = 100;
        clone1.skills = List.of("Shield","Jetpack");

        clone2.name = "sniper";
        clone2.weapon = "AWM";
        clone2.hp = 75;

        original.describe();

        clone1.describe();
        
        clone2.describe();
    }
}
