package utilities;

import com.github.wnameless.json.flattener.JsonFlattener;
import com.github.wnameless.json.unflattener.JsonUnflattener;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;

import java.io.FileReader;
import java.io.IOException;
import java.util.Map;

public class JsonUtils {

    public static String getJson(String jsonName) {
        String path = "src/test/resources/testdata/" + jsonName + ".json";
        JSONParser jsonParser = new JSONParser();
        String data;
        try {
            FileReader reader = new FileReader(path);
            data = jsonParser.parse(reader).toString();
        } catch (ParseException | IOException e) {
            throw new RuntimeException(e);
        }
        return data;
    }

    public static String getJsonWithUpdatedData(String jsonName, Map<String, Object> data){
        Map<String, Object> jsonMap = JsonFlattener.flattenAsMap(getJson(jsonName));
        for(String key : data.keySet()) jsonMap.put(key,data.get(key));
        return JsonUnflattener.unflatten(jsonMap);
    }
}
