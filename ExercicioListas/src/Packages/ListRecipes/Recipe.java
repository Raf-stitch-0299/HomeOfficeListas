package Packages.ListRecipes;

public class Recipe {

    private String name;
    private int time;

    public Recipe(String name, int time) {
        this.name = name;
        this.time = time;
    }

    public String getName() {
        return name;
    }

    public int getTime() {
        return time;
    }
}
