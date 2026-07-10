package com.isro.urbanheat.constants;

public final class AppConstants {

    private AppConstants() {
    }
    // API base paths
    public static final String API_BASE = "/api";
    public static final String AUTH_BASE = API_BASE + "/auth";
    public static final String USERS_BASE = API_BASE + "/users";
    public static final String CITIES_BASE = API_BASE + "/cities";
    public static final String WEATHER_BASE = API_BASE + "/weather";
    public static final String HEATMAPS_BASE = API_BASE + "/heatmaps";
    public static final String LST_BASE = API_BASE + "/lst-predictions";
    public static final String SIMULATIONS_BASE = API_BASE + "/simulations";
    public static final String CHAT_BASE = API_BASE + "/chat";
    public static final String REPORTS_BASE = API_BASE + "/reports";
    public static final String ADMIN_BASE = API_BASE + "/admin";


    //Roles
    public static final String SOURCE_ERA5 = "ERA5";
    public static final String SOURCE_CPCB = "CPCB";

    // Cache names
    public static final String CACHE_WEATHER = "weatherCache";
    public static final String CACHE_HEATMAP = "heatmapCache";
    public static final String CACHE_CHAT = "chatCache";

    //Simulation status
    public static final String STATUS_PENDING = "PENDING";
    public static final String STATUS_COMPLETED = "COMPLETED";
    public static final String STATUS_FAILED = "FAILED";

    public static final String JWT_HEADER = "Authorization";
    public static final String JWT_PREFIX = "Bearer ";


}