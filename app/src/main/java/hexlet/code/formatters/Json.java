package hexlet.code.formatters;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import hexlet.code.DiffEntry;
import java.util.Map;

public class Json {

  private static final ObjectMapper MAPPER = new ObjectMapper();

  public static String format(Map<String, DiffEntry> diff) {
    try {
      return MAPPER.writerWithDefaultPrettyPrinter().writeValueAsString(diff);
    } catch (JsonProcessingException e) {
      throw new RuntimeException("Failed to format diff to JSON", e);
    }
  }
}
