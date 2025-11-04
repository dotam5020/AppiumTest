package infrastructure.config;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ArrayNode;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.Iterator;
import java.util.Spliterators;
import java.util.stream.StreamSupport;

public class DeviceConfigReader {
    private final JsonNode root;

    public DeviceConfigReader(String path) throws IOException {
        ObjectMapper mapper = new ObjectMapper();

        // Ưu tiên đọc từ classpath (nếu path là tương đối trong resources)
        InputStream in = Thread.currentThread().getContextClassLoader().getResourceAsStream(path);
        if (in != null) {
            this.root = mapper.readTree(in);
            return;
        }

        // Fallback: đọc từ file hệ thống
        File file = new File(path);
        if (!file.exists()) {
            throw new IOException("File not found: " + path);
        }
        this.root = mapper.readTree(file);
    }

    private ArrayNode devicesArray() {
        if (root.isArray()) return (ArrayNode) root;
        JsonNode d = root.get("devices");
        if (d == null) d = root.get("device");
        if (d != null && d.isArray()) return (ArrayNode) d;

        String fields = String.join(", ",
                StreamSupport.stream(Spliterators.spliteratorUnknownSize(root.fieldNames(), 0), false).toList());
        throw new IllegalStateException("Missing 'devices' array in config. Top-level fields: [" + fields + "]");
    }

    public JsonNode getDeviceByName(String name) {
        Iterator<JsonNode> it = devicesArray().elements();
        if (name == null || name.isEmpty()) {
            if (it.hasNext()) {
                return it.next(); // device đầu tiên
            } else {
                throw new IllegalStateException("Không có device nào trong JSON!");
            }
        }

        while (it.hasNext()) {
            JsonNode dev = it.next();
            String dn = text(dev, "deviceName"); // theo JSON của bạn
            String n  = text(dev, "name");       // fallback nếu dùng 'name'
            if (equalsIgnoreCase(name, dn) || equalsIgnoreCase(name, n)) {
                return dev;
            }
        }

        // Nếu không tìm thấy → báo lỗi
        String available = StreamSupport.stream(devicesArray().spliterator(), false)
                .map(d -> text(d, "deviceName") != null ? text(d, "deviceName")
                        : (text(d, "name") != null ? text(d, "name") : "<no-name>"))
                .toList().toString();
        throw new IllegalArgumentException("Device not found: " + name + ". Available: " + available);
    }

    public JsonNode getRoot() { return root; }

    // helpers
    private static String text(JsonNode node, String field) {
        JsonNode v = node.get(field);
        return (v == null || v.isNull()) ? null : v.asText();
    }
    private static boolean equalsIgnoreCase(String a, String b) {
        return a != null && b != null && a.equalsIgnoreCase(b);
    }
}
