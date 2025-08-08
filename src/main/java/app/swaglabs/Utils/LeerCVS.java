package app.swaglabs.Utils;

import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVParser;
import org.apache.commons.csv.CSVRecord;

import java.io.FileReader;
import java.io.Reader;
import java.util.ArrayList;
import java.util.List;

public class LeerCVS {

    public static List<String[]> leerCSV(String path) {
        List<String[]> datos = new ArrayList<>();

        try (Reader reader = new FileReader(path);
             CSVParser parser = new CSVParser(reader, CSVFormat.DEFAULT.withFirstRecordAsHeader())) {

            for (CSVRecord record : parser) {
                String usuario = record.get("nombre");
                String clave = record.get("apellido");
                String zipcode = record.get("zipcode");
                datos.add(new String[]{usuario, clave,zipcode});
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        System.out.println(datos);
        return datos;
    }
}
