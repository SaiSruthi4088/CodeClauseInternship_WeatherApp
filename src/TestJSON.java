import org.json.JSONObject;

public class TestJSON {
    public static void main(String[] args) {
        JSONObject obj = new JSONObject();
        obj.put("city", "Hyderabad");
        obj.put("temp", 30);

        System.out.println(obj);
    }
}
