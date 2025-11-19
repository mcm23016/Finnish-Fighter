class Player extends Entity {
    protected int berries;
    
    Player(){
        this.name = "Heikki";
        this.health = 100;
        this.attack = 10;
        this.berries = 3;
    }

    public int getHealth(){
        return this.health;
    }

    public void takeDamage(int damageTaken){
        this.health -= damageTaken;
    }

    public int dealDamage(){
        return attack;
    }

    public void setAttack(int amount){
        this.attack = amount;
    }

    public void collectBerries(int amount){
        this.berries += amount;
    }

    public void eatBerry(){
        if (this.berries > 0) {
            this.berries -= 1;
            this.health += 25;
        } else {
            System.out.println("You have no more berries.");
        }
    }

    // The following are only for encounterEntities and unused in the Player Class
    public String getStartText(){
        return "You shouldn't use this. :(";
    }
    public String getEndText(){
        return "You shouldn't use this. :(";
    }
    public void gotPunched(Player player){}
    public void playerAteBerry(Player player){}
    public void playerRan(Player player){}
    public void playerWasSilly(Player player){}

}
