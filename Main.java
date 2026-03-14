public class Main {
     public static void main(String[] args) {
         System.out.println("Game sedang loading...");

         Hero Takumi = new Hero();
              Takumi.name = "Takumi";
              Takumi.level = 10;
              Takumi.hp = 100;
              Takumi.showProfile();
              Takumi.attack();

              Weapon Blueshuriken = new Weapon();
              Blueshuriken.name = "Blue shuriken";
              Blueshuriken.damage = 160;
              Blueshuriken.showWeapon();
}
}
