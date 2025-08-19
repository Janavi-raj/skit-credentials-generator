package credentialgenarator;

import java.util.HashMap;
import java.util.Map;

public enum Department {
    TECHNICAL("tech"),
    ADMIN("admin"),
    HUMAN_RESOURCE("hr"),
    LEGAL("legal");

    private final String subdomain;
    Department(String subdomain) { this.subdomain = subdomain; }
    public String subdomain() { return subdomain; }

    private static final Map<Integer, Department> byChoice = new HashMap<>();
    static {
        byChoice.put(1, TECHNICAL);
        byChoice.put(2, ADMIN);
        byChoice.put(3, HUMAN_RESOURCE);
        byChoice.put(4, LEGAL);
    }

    public static Department fromChoice(int choice) {
        return byChoice.get(choice);
    }
}

