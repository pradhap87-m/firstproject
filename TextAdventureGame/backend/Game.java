public class Game {
    private final Player player = new Player();
    private Room currentRoom;
    private boolean gameOver;
    private boolean winner;

    public Game() {
        createWorld();
    }

    public Player getPlayer() {
        return player;
    }

    private void createWorld() {
        Room village = new Room(
                "Village",
                "A peaceful village. A forest lies to the north."
        );

        Room forest = new Room(
                "Dark Forest",
                "Tall trees block the sunlight. You hear something moving nearby."
        );

        Room cave = new Room(
                "Goblin Cave",
                "A damp cave. Torches flicker on the walls."
        );

        Room treasure = new Room(
                "Treasure Room",
                "An ancient room with a huge golden chest in the center."
        );

        village.addExit("N", forest);

        forest.addExit("S", village);
        forest.addExit("E", cave);

        cave.addExit("W", forest);
        cave.addExit("E", treasure);

        treasure.addExit("W", cave);

        forest.setItem("Health Potion");
        cave.setMonster(new Monster("Goblin", 60, 12));
        treasure.setItem("Golden Crown");

        currentRoom = village;
    }

    public String processCommand(String rawCommand) {
        String command = rawCommand == null ? "" : rawCommand.trim().toUpperCase();

        switch (command) {
            case "N":
            case "NORTH":
                return move("N");
            case "S":
            case "SOUTH":
                return move("S");
            case "E":
            case "EAST":
                return move("E");
            case "W":
            case "WEST":
                return move("W");
            case "LOOK":
            case "L":
                return look();
            case "ATTACK":
            case "A":
            case "FIGHT":
                return attack();
            case "INVENTORY":
            case "I":
                return inventory();
            case "STATUS":
            case "STATS":
                return status();
            case "HELP":
            case "?":
                return getHelp();
            case "QUIT":
            case "EXIT":
                gameOver = true;
                winner = false;
                return "You leave the adventure.";
            default:
                return "Unknown command. Type HELP to see available commands.";
        }
    }

    private String move(String direction) {
        Monster monster = currentRoom.getMonster();

        if (monster != null && monster.isAlive()) {
            return "You cannot leave while the " + monster.getName() +
                    " is attacking you. Use ATTACK!";
        }

        Room next = currentRoom.getExit(direction);
        if (next == null) {
            return "You cannot go that way.";
        }

        currentRoom = next;
        StringBuilder result = new StringBuilder(look());

        if (currentRoom.getItem() != null) {
            String item = currentRoom.getItem();
            currentRoom.setItem(null);
            player.addItem(item);

            result.append("\n\nYou found: ").append(item).append("!");

            if ("Health Potion".equals(item)) {
                player.heal(30);
                result.append("\nYou drink the potion and recover 30 HP.");
            }

            if ("Golden Crown".equals(item)) {
                gameOver = true;
                winner = true;
                result.append("\n\nThe Golden Crown is yours!");
                result.append("\nYOU WIN!");
            }
        }

        return result.toString();
    }

    private String attack() {
        Monster monster = currentRoom.getMonster();

        if (monster == null || !monster.isAlive()) {
            return "There is no monster here.";
        }

        int playerDamage = player.getAttackPower() + random(0, 10);
        monster.takeDamage(playerDamage);

        StringBuilder result = new StringBuilder();
        result.append("You attack the ").append(monster.getName())
                .append(" for ").append(playerDamage).append(" damage.");

        if (!monster.isAlive()) {
            currentRoom.removeMonster();
            player.increaseAttack(5);
            result.append("\nThe ").append(monster.getName())
                    .append(" has been defeated!");
            result.append("\nYour attack power increased by 5.");
            return result.toString();
        }

        int monsterDamage = monster.getAttackPower() + random(0, 5);
        player.takeDamage(monsterDamage);

        result.append("\nThe ").append(monster.getName())
                .append(" hits you for ").append(monsterDamage).append(" damage.");
        result.append("\nYour HP: ").append(player.getHealth())
                .append("/").append(player.getMaxHealth());

        if (!player.isAlive()) {
            gameOver = true;
            winner = false;
            result.append("\n\nYou have been defeated!");
        }

        return result.toString();
    }

    public String look() {
        StringBuilder result = new StringBuilder();
        result.append("\n======================================");
        result.append("\nLocation: ").append(currentRoom.getName());
        result.append("\n").append(currentRoom.getDescription());

        if (currentRoom.getItem() != null) {
            result.append("\nItem: ").append(currentRoom.getItem());
        }

        Monster monster = currentRoom.getMonster();
        if (monster != null && monster.isAlive()) {
            result.append("\nMonster: ").append(monster.getName());
            result.append("\nMonster HP: ").append(monster.getHealth());
        }

        result.append("\nExits: ");
        for (String exit : currentRoom.getExits().keySet()) {
            result.append(exit).append(" ");
        }

        result.append("\nYour HP: ").append(player.getHealth())
                .append("/").append(player.getMaxHealth());
        result.append("\n======================================");

        return result.toString();
    }

    private String inventory() {
        if (player.getInventory().isEmpty()) {
            return "Inventory is empty.";
        }

        StringBuilder result = new StringBuilder("===== INVENTORY =====\n");
        for (String item : player.getInventory()) {
            result.append("- ").append(item).append("\n");
        }
        return result.toString();
    }

    private String status() {
        return "===== STATUS =====\n" +
                "Name: " + player.getName() + "\n" +
                "HP: " + player.getHealth() + "/" + player.getMaxHealth() + "\n" +
                "Attack: " + player.getAttackPower();
    }

    public String getHelp() {
        return "===== COMMANDS =====\n" +
                "N / NORTH      Move north\n" +
                "S / SOUTH      Move south\n" +
                "E / EAST       Move east\n" +
                "W / WEST       Move west\n" +
                "LOOK / L       Look around\n" +
                "ATTACK / A     Fight the monster\n" +
                "INVENTORY / I  Show inventory\n" +
                "STATUS         Show player status\n" +
                "HELP / ?       Show commands\n" +
                "QUIT           Exit game";
    }

    private int random(int min, int max) {
        return min + (int) (Math.random() * (max - min + 1));
    }

    public boolean isGameOver() {
        return gameOver;
    }

    public boolean isWinner() {
        return winner;
    }
}
