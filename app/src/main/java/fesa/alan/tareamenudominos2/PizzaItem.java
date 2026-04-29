package fesa.alan.tareamenudominos2;

public class PizzaItem {
    private final String name;
    private final String description;
    private final String imageName;
    private final int localImageResId;

    public PizzaItem(String name, String description, String imageName, int localImageResId) {
        this.name = name;
        this.description = description;
        this.imageName = imageName;
        this.localImageResId = localImageResId;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public String getRemoteUrl() {
        return ApiConfig.imageUrl("pizzas", imageName);
    }

    public int getLocalImageResId() {
        return localImageResId;
    }
}
