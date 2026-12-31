package src;
import java.util.Scanner;

public class Main{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("\n_------ POKEMON GAME ------_\n");
        System.out.println("     welcome to the game!!\n");
        System.out.println("     are you ready to fight?");
        System.out.println("-----------------------------");
        if (args.length == 0) {
            System.out.println("Please enter the number of rounds!");
            sc.close();
            return;
        }
        int rounds=Integer.parseInt(args[0]);
        if (rounds <= 0) {
            System.out.println("Please enter a positive number of rounds!");
            sc.close();
            return;
        }
        System.out.println("number of rounds: " + rounds);

        System.out.println("-----------------------------\n");
        System.out.println("           PLAYER 1           \n");
        System.out.println("-----------------------------\n");
        System.out.println("Enter trainer name: ");
        String player1Name = sc.nextLine();
        System.out.println("\n Hello " + player1Name + "!");
        System.out.println("\nChoose your Pokemon:\n" + 
                        "\n" + 
                        "1. Charmander (Fire)\n" + 
                        "2. Vulpix (Fire)\n" + 
                        "3. Growlithe (Fire)\n" + 
                        "4. Squirtle (Water)\n" + 
                        "5. Psyduck (Water)\n" + 
                        "6. Poliwag (Water)\n" + 
                        "7. Bulbasaur (Grass)\n" + 
                        "8. Oddish (Grass)\n" + 
                        "9. Chikorita (Grass)\n" +
                        "\n" + 
                        "Your choice:");
        int player1choice = sc.nextInt();
        sc.nextLine();

        while(player1choice < 1 || player1choice >9 )
        {
            System.out.println("-----------------------------\n");
            System.out.println("Invalid choice! Choose between 1 and 9:");
            player1choice = sc.nextInt();
            sc.nextLine();
            System.out.println("-----------------------------\n");
                
        }
            System.out.println("---------------------------------\n");
            System.out.println(" YOUR POKEMON HAS BEEN SELECTED \n");
            System.out.println("---------------------------------\n");

        pokemon player1pokemon = null;
        switch(player1choice){
            
            case 1:
                player1pokemon = new pokemon("Charmander", "Fire", 100, 20, 10, 60);
                break;
            case 2:
                player1pokemon = new pokemon("Vulpix", "Fire", 90, 18, 12, 60);
                break;
            case 3:
                player1pokemon = new pokemon("Growlithe", "Fire", 110, 22, 8, 60);
                break;
            case 4:
                player1pokemon = new pokemon("Squirtle", "Water", 120, 15, 15, 60);
                break;
            case 5:
                player1pokemon = new pokemon("Psyduck", "Water", 95, 17, 13, 60);
                break;
            case 6:
                player1pokemon = new pokemon("Poliwag", "Water", 85, 19, 11,60);
                break;
            case 7:
                player1pokemon = new pokemon("Bulbasaur", "Grass", 105, 16, 14, 60);
                break;
            case 8:
                player1pokemon = new pokemon("Oddish", "Grass", 80, 14, 16, 60);
                break;
            case 9:
                player1pokemon = new pokemon("Chikorita", "Grass", 115, 13, 17, 60);
                break;
            default:
                System.out.println("Invalid choice for Player 1.");
        }
        
        dresseur player1 = new dresseur(player1Name, player1pokemon);
        player1pokemon.getinfo(player1pokemon, player1.getName());

        
        System.out.println("-----------------------------\n");
        System.out.println("           PLAYER 2            ");
        System.out.println("-----------------------------\n");

        System.out.println("Enter trainer name: \n");
        String player2Name = sc.nextLine();
        System.out.println("Hello " + player2Name + "!");
        System.out.println("\nChoose your Pokemon:\n" + 
                        "\n" + 
                        "1. Charmander (Fire)\n" + 
                        "2. Vulpix (Fire)\n" + 
                        "3. Growlithe (Fire)\n" + 
                        "4. Squirtle (Water)\n" + 
                        "5. Psyduck (Water)\n" + 
                        "6. Poliwag (Water)\n" + 
                        "7. Bulbasaur (Grass)\n" + 
                        "8. Oddish (Grass)\n" + 
                        "9. Chikorita (Grass)\n" +
                        "\n" + 
                        "Your choice:");
        int player2choice = sc.nextInt();
        sc.nextLine(); 

        while(player2choice < 1 || player2choice >9)
        {
            System.out.println("-----------------------------\n");
            System.out.println("Invalid choice! Choose between 1 and 9:");
            player2choice = sc.nextInt();
            sc.nextLine();
            System.out.println("-----------------------------\n");
                
        }
            System.out.println("-------------------------------\n");
            System.out.println(" YOUR POKEMON HAS BEEN SELECTED\n");
            System.out.println("--------------------------------\n");
        



       
        pokemon player2pokemon = null;
      
        switch(player2choice){
            
            case 1:
                player2pokemon = new pokemon("Charmander", "Fire", 100, 20, 10, 50);
                break;
            case 2:
                player2pokemon = new pokemon("Vulpix", "Fire", 90, 18, 12, 50);
                break;
            case 3:
                player2pokemon = new pokemon("Growlithe", "Fire", 110, 22, 8, 50);
                break;
            case 4:
                player2pokemon = new pokemon("Squirtle", "Water", 120, 15, 15, 50);
                break;
            case 5:
                player2pokemon = new pokemon("Psyduck", "Water", 95, 17, 13, 50);
                break;
            case 6:
                player2pokemon = new pokemon("Poliwag", "Water", 85, 19, 11, 50);
                break;
            case 7:
                player2pokemon = new pokemon("Bulbasaur", "Grass", 105, 16, 14, 50  );
                break;
            case 8:
                player2pokemon = new pokemon("Oddish", "Grass", 80, 14, 16, 50);
                break;
            case 9:
                player2pokemon = new pokemon("Chikorita", "Grass", 115, 13, 17, 50  );
                break;
            default:
                System.out.println("Invalid choice for Player 2.");
        }
        dresseur player2 = new dresseur(player2Name, player2pokemon);
        player2pokemon.getinfo(player2pokemon, player2.getName());

        System.out.println("--------------------------------\n");
        System.out.println("    LET THE BATTLE BEGIN!       \n");
        System.out.println("--------------------------------\n");



        for (int i=0; i < rounds; i++) {
            System.out.println("\n_---------------------------_\n");
            System.out.println("\n        Round " + (i + 1) + "        \n");
            System.out.println("\n_---------------------------_\n");
            System.out.println("it's " + player1.getName() + "'s turn!\n");
            System.out.println("Choose your action:\n" + 
                            "\n" + 
                            "1. Attack\n" + 
                            "2. Use Special Attack\n"+
                            "3. Use Potion\n" + 
                            "\n" + 
                            "Your choice:");
            
        
            int action1choice = sc.nextInt();
            sc.nextLine();

            while(action1choice < 1 || action1choice > 3){
                System.out.println("-----------------------------\n");
                System.out.println("Invalid choice! Choose between 1 and 3:");
                action1choice = sc.nextInt();
                sc.nextLine();
                System.out.println("-----------------------------\n");
            }

            switch(action1choice){
                case 1:
                    
                    player1pokemon.normalAttack(player1.getPokemon(), player2.getPokemon(), player1.getName(), player2.getName(), i, rounds);
                    break;
                case 2:
                    
                    player1pokemon.SpecialAttack(player1.getPokemon(), player2.getPokemon(), player1.getName(), player2.getName(), i, rounds);
                    break;

                case 3:
                    
                    player1pokemon.usePotion(player1.getPokemon());
                    break;
                default:
                    System.out.println("Invalid choice for Player 1.");
            }

            if(player2.getPokemon().HP <= 0){
                    pokemon.declareWinner(player1.getPokemon(), player2.getPokemon(), player1.getName(), player2.getName(), i, rounds);
                    break;
            }

                System.out.println("\n_---------------------------_\n");
                System.out.println("it's " + player2.getName() + "'s turn!\n");
                System.out.println("Choose your action:\n" + 
                                "\n" + 
                                "1. Attack\n" + 
                                "2. Use Special Attack\n"+
                                "3. Use Potion\n" + 
                                "\n" + 
                                "Your choice:");
                
            
            int action2choice = sc.nextInt();
            sc.nextLine();

            while(action2choice < 1 || action2choice >3)
            {
                System.out.println("-----------------------------\n");
                System.out.println("  Invalid choice for Player 2.\n");
                System.out.println("-----------------------------\n");
                action2choice = sc.nextInt();
                sc.nextLine();

            }

            switch(action2choice){
                case 1:
                    
                    player2pokemon.normalAttack(player2.getPokemon(), player1.getPokemon(), player2.getName(), player1.getName(), i, rounds);
                    

                    break;
                case 2:
                    
                    player2pokemon.SpecialAttack(player2.getPokemon(), player1.getPokemon(), player2.getName(), player1.getName(), i, rounds);
            
                    break;
                case 3:
                    
                    player2pokemon.usePotion(player2.getPokemon());

                    
                    break;
                default:
                    System.out.println("Invalid choice for Player 2.");
            }
            if(player1.getPokemon().HP <= 0){
                        pokemon.declareWinner(player1.getPokemon(), player2.getPokemon(), player1.getName(), player2.getName(), i, rounds);
                        break;
            }
            pokemon.Summery(player1.getPokemon(), player2.getPokemon(), i, player1.getName(), player2.getName());
            
        }

        if(player1.getPokemon().HP > 0 && player2.getPokemon().HP > 0){

            System.out.println("Maximum rounds reached!");

            if(player1.getPokemon().HP > player2.getPokemon().HP){
            System.out.println("--------------------------------------\n");
            System.out.println("          Game Over     \n");
            System.out.println("--------------------------------------\n");
            System.out.println("              WINNER: "+ player1.getName());
            System.out.println(" pokemon: "+ player1.getPokemon().name);
            System.out.println(" HP: "+ player1.getPokemon().HP);
            System.out.println("--------------------------------------\n");
            System.out.println("          THANK YOU FOR PLAYING!!    \n");
            System.out.println("--------------------------------------\n");
            }
            else if(player2.getPokemon().HP > player1.getPokemon().HP){
                System.out.println("--------------------------------------\n");
                System.out.println("          Game Over     \n");
                System.out.println("--------------------------------------\n");
                System.out.println("              WINNER: "+ player2.getName());
                System.out.println(" pokemon: "+ player2.getPokemon().name);
                System.out.println(" HP: "+ player2.getPokemon().HP);
                System.out.println("--------------------------------------\n");
                System.out.println("          THANK YOU FOR PLAYING!!    \n");
                System.out.println("--------------------------------------\n");
            }
            else{
                System.out.println("It's a tie!");
                System.out.println("no one wins! and no one loses!\n");
                System.out.println("--------------------------------------\n");
                System.out.println("          THANK YOU FOR PLAYING!!    \n");
                System.out.println("--------------------------------------\n");
            }
        }
        sc.close();
    }

    
    }