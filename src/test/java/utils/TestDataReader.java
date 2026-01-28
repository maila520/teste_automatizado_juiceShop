package utils;

import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.InputStream;

public class TestDataReader {

    private static Config config;

    static {
        try {
            ObjectMapper mapper = new ObjectMapper();

            InputStream is = TestDataReader.class
                    .getClassLoader()
                    .getResourceAsStream("testdata/credencias_juiceShop.json");

            if (is == null) {
                throw new RuntimeException(
                        "Arquivo de massa de teste não encontrado em src/test/resources/testdata"
                );
            }

            config = mapper.readValue(is, Config.class);

        } catch (Exception e) {
            throw new RuntimeException("Erro ao carregar a massa de teste (JSON)", e);
        }
    }

    public static Config get() {
        return config;
    }
}
