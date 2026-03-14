public class Hero{
    String name;
    int level;
    int hp;
    public void attack() {
        System.out.println(this.name + " melancarkan serangan dengan angin! ⚔️");
}
 public void showProfile() {
     System.out.println("===========================");
     System.out.println("Nama Hero : " + this.name);
     System.out.println("Level     : " + this.level);
     System.out.println("Sisa HP   : " + this.hp);
     System.out.println("===========================");
    }
}