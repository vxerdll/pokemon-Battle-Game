package src;
public class pokemon {
    String name;
    String type;
    int HP;
    int attack;
    int defense;
    int energy;
    int potions = 3;
    int maxHP = HP;
    int maxEnergy = energy;
    int maxPotions = potions;
    int maxDefense = defense;
    pokemon(String name, String type, int HP, int attack, int defense,int energy){
        this.name = name;
        this.type = type;
        this.HP = HP;
        this.attack = attack;
        this.defense = defense;
        this.energy = energy;
        this.maxHP = HP;
        this.maxEnergy = energy;
        this.maxPotions = potions;
        this.maxDefense = defense;



    }
    public void getinfo(pokemon p, String playerName){
        System.out.println("Trainer: " + playerName );
        System.out.println("Pokemon: " + p.name);

        System.out.println("Type: " + p.type);
        System.out.print("\n");
        System.out.println("HP: " + p.HP+"/"+ p.maxHP);
        System.out.println("Attack: " + p.attack);
        System.out.println("Defense: " + p.defense+"/"+ p.maxDefense);
        System.out.println("Energy: " + p.energy+"/"+ p.maxEnergy);
        System.out.print("\n");
        System.out.println("potions: " + p.potions+"/"+ p.maxPotions);
        System.out.println("--------------------------------\n");

    }

    public double thetypeadvantage(pokemon p1, pokemon p2){
        if(p1.type.equals("Fire") && p2.type.equals("Grass")){
            return 1.5;
        }else if(p1.type.equals("Water") && p2.type.equals("Fire")){
            return 1.5;
        }else if(p1.type.equals("Grass") && p2.type.equals("Water")){
            return 1.5;
        }else if(p1.type.equals("Fire") && p2.type.equals("Water")){
            return 0.75;
        }else if(p1.type.equals("Water") && p2.type.equals("Grass")){
            return 0.75;
        }else if(p1.type.equals("Grass") && p2.type.equals("Fire")){
            return 0.75;
        }else{
            return 1.0;
        }

    }

    public void thetype(pokemon p1, pokemon p2){
        if(p1.type.equals("Fire") && p2.type.equals("Grass")){
            System.out.println("yes! FIRE is super effective against GRASS!");
        }else if(p1.type.equals("Water") && p2.type.equals("Fire")){
            System.out.println("yes! WATER is super effective against FIRE!");
        }else if(p1.type.equals("Grass") && p2.type.equals("Water")){
            System.out.println("yes! GRASS is super effective against WATER!");
        }else if(p1.type.equals("Fire") && p2.type.equals("Water")){
            System.out.println("no! FIRE is not very effective against WATER!");
        }else if(p1.type.equals("Water") && p2.type.equals("Grass")){
            System.out.println("no! WATER is not very effective against GRASS!");
        }else if(p1.type.equals("Grass") && p2.type.equals("Fire")){
            System.out.println("no! GRASS is not very effective against FIRE!");
        }else{
            System.out.println("No type advantage. Normal effectiveness!");
        }

    }


    public void normalAttack(pokemon p1, pokemon p2, String player1Name, String player2Name, int i, int rounds){
        int  base_damage = p1.attack - p2.defense;
        int damage = (int)(base_damage * thetypeadvantage(p1, p2));
        if(base_damage < 0 || damage < 0){
            damage = 0;
        }
        p2.HP = p2.HP - damage;
        if(p2.HP < 0){
            p2.HP = 0;
            
        }
        

        System.out.println("-----------------------------\n");
        System.out.println("          ATTACK RESULT      \n");
        System.out.println("-----------------------------\n");


        System.out.println(p1.name + "  attacks " + p2.name + "!\n");
        System.out.print("\n");
        System.out.println("NORMAL ATTACK!!\n");

        System.out.println("Base damage:" + base_damage);
        System.out.println("Type advantage: ");
        thetype(p1, p2);
        System.out.println("Final damage: " + damage); 
        System.out.println(p2.name + " received " + damage + " damage! \n");
        System.out.println(p2.name + " has " + p2.HP + " HP left!\n");
        System.out.println("-----------------------------\n");
        
    }
    public void SpecialAttack(pokemon p1, pokemon p2, String player1Name, String player2Name, int i, int rounds){
        int base_damage = (p1.attack * 2) - p2.defense;
        int damage = (int)(base_damage * thetypeadvantage(p1, p2));
        if(base_damage < 0 || damage < 0){
            damage = 0;
        }
        
        if(p1.energy < 20){
            System.out.println("-----------------------------------------\n");
            System.out.println(p1.name + " does not have enough energy to use a special attack!\n");
            System.out.println(" You need 20 energy points to use a special attack!\n");
            System.out.println("-----------------------------------------\n");
            return;
        }
        p1.energy = p1.energy - 20;
        p2.HP = p2.HP - damage;
        if(p2.HP < 0){
            p2.HP = 0;
        }
        
        System.out.println("-------------------------------------\n");
        System.out.println("          SPECIAL ATTACK RESULT      \n");
        System.out.println("-------------------------------------\n");


        System.out.println(p1.name + "  uses a special attack on " + p2.name + "!\n");
        System.out.print("\n");
        System.out.println("SPECIAL ATTACK!!\n");
        
        System.out.println(p1.name + " used 20 energy points!\n");
        
        System.out.println("Base damage:" + base_damage);
        System.out.println("Type advantage: ");
        thetype(p1, p2);
        System.out.println("Final damage: " + damage); 
        System.out.println(p2.name + " received " + damage + " damage! \n");
        System.out.println(p2.name + " has " + p2.HP + " HP left!\n");
        System.out.println(p1.name + " has " + p1.energy + " energy points left!\n");
        System.out.println("-------------------------------------\n");
    }
    
    public void usePotion(pokemon p){
        
        if(p.potions > 0){
            p.HP = p.HP + 25;

            if(p.HP > p.maxHP){
                p.HP = p.maxHP;
            }
            p.potions = p.potions - 1;
            System.out.println("-----------------------------\n");
            System.out.println("          POTION USED      \n");
            System.out.println("-----------------------------\n");
            System.out.println(p.name + " used a potion and restored 25 HP!\n");
            System.out.println(p.name + " has " + p.HP + " HP left!\n");
            System.out.println(p.name + " has " + p.potions + " potions left!\n");
        }else{
            System.out.println(p.name + " has no potions left!\n");
        }
    }
    public static void Summery(pokemon p1, pokemon p2,int i, String player1Name, String player2Name){
        System.out.println("-----------------------------\n");
        System.out.println("          ROUND " + (i+1) + " SUMMARY      \n");
        System.out.println("-----------------------------\n");
        System.out.println(player1Name + " / " + p1.name + "\n");
        System.out.println("HP: " + p1.HP + "\n");
        System.out.println("Energy: " + p1.energy + "\n");
        System.out.println("Potions: " + p1.potions + "\n");


        System.out.println(player2Name + " / " + p2.name + "\n");
        System.out.println("HP: " + p2.HP + "\n");
        System.out.println("Energy: " + p2.energy + "\n");
        System.out.println("Potions: " + p2.potions + "\n");
    }

    public static void declareWinner(pokemon p1, pokemon p2, String player1Name, String player2Name, int i, int rounds
    ){
        if(p1.HP <= 0 && p2.HP <= 0){
            System.out.println("It's a tie!");
            System.out.println("no one wins! and no one loses!\n");
            System.out.println("--------------------------------------\n");
            System.out.println("          THANK YOU FOR PLAYING!!    \n");
            System.out.println("--------------------------------------\n");
            i=rounds;
        }else if(p1.HP <= 0){
            System.out.println("-------------------------------------\n");
            System.out.println("          KO!!!     \n");
            System.out.println("------------------------------------\n");
            System.out.println(p1.name + " has been knocked out!\n");
            System.out.println("--------------------------------------\n");
            System.out.println("          Game Over     \n");
            System.out.println("--------------------------------------\n");
            System.out.println("              WINNER: "+ player2Name);
            System.out.println(" pokemon: "+ p2.name);
            System.out.println(" HP: "+ p2.HP);
            System.out.println("--------------------------------------\n");
            System.out.println("          THANK YOU FOR PLAYING!!    \n");
            System.out.println("--------------------------------------\n");
            i=rounds;
            

        }else if(p2.HP <= 0){
            System.out.println("-----------------------------\n");
            System.out.println("          KO!!!     \n");
            System.out.println("-----------------------------\n");
            System.out.println(p2.name + " has been knocked out!\n");
            System.out.println("--------------------------------------\n");
            System.out.println("          Game Over     \n");
            System.out.println("--------------------------------------\n");
            System.out.println("              WINNER: "+ player1Name);
            System.out.println(" pokemon: "+ p1.name);
            System.out.println(" HP: "+ p1.HP);
            System.out.println("--------------------------------------\n");
            System.out.println("          THANK YOU FOR PLAYING!!    \n");
            System.out.println("--------------------------------------\n");
            i=rounds;
            
        }
    }




    
}
