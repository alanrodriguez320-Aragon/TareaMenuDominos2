package fesa.alan.tareamenudominos2;

public final class ApiConfig {
    public static final String BASE_URL = "https://mispizzas.com";

    private ApiConfig() {
    }

    public static String imageUrl(String folder, String imageName) {
        return BASE_URL + "/api/" + folder + "/" + imageName;
    }
}
