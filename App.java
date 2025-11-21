import java.math.BigInteger;
import com.google.gson.*;

class App {

    // Decode a number in any base (2–36) without overflow
    static BigInteger decode(String value, int base) {
        return new BigInteger(value, base);
    }

    public static void main(String[] args) {
        String json = "{\"keys\":{\"n\":4,\"k\":3},\"1\":{\"base\":\"10\",\"value\":\"4\"},\"2\":{\"base\":\"2\",\"value\":\"111\"},\"3\":{\"base\":\"10\",\"value\":\"12\"},\"6\":{\"base\":\"4\",\"value\":\"213\"}}";

        Gson gson = new Gson();
        JsonObject obj = gson.fromJson(json, JsonObject.class);

        JsonObject keys = obj.getAsJsonObject("keys");
        int n = keys.get("n").getAsInt();
        int k = keys.get("k").getAsInt();

        BigInteger sum = BigInteger.ZERO;

        for (int i = 1; i <= n; i++) {
            String key = String.valueOf(i);
            if (obj.has(key)) {
                JsonObject item = obj.getAsJsonObject(key);
                int base = Integer.parseInt(item.get("base").getAsString());
                String value = item.get("value").getAsString();

                sum = sum.add(decode(value, base));
            }
        }

        // Output final answer
        System.out.println(sum.mod(BigInteger.valueOf(k)));
    }
}
