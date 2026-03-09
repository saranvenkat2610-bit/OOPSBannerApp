import java.util.HashMap;
import java.util.Map;

public class OOPSBannerUC7 {
    private Map<Character, String[]> pattern = new HashMap<>();

    public OOPSBannerUC7() {
        pattern.put('O', new String[]{
            " ***",
            "* *",
            " ***"
        });
        
        pattern.put('P', new String[]{
            "****",
            "* *",
            "****"
        });
    }
}