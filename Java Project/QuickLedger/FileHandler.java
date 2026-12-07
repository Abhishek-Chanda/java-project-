import java.io.*;
import java.util.*;

public class FileHandler {

    public static void save(String file, ArrayList<Transaction> list) {

        try {
            FileWriter fw = new FileWriter(file);

            for (Transaction t : list) {
                fw.write(t.id + "," + t.type + "," + t.amount + "," + t.category + "," + t.date + "," + t.note + "\n");
            }

            fw.close();

        } catch (Exception e) {}
    }

    public static ArrayList<Transaction> load(String file) {

        ArrayList<Transaction> list = new ArrayList<>();

        try {
            File f = new File(file);
            if (!f.exists()) return list;

            BufferedReader br = new BufferedReader(new FileReader(file));
            String line;

            while ((line = br.readLine()) != null) {

                String[] d = line.split(",");

                list.add(new Transaction(
                        Integer.parseInt(d[0]),
                        d[1],
                        Double.parseDouble(d[2]),
                        d[3],
                        d[4],
                        d[5]
                ));
            }

            br.close();

        } catch (Exception e) {}

        return list;
    }
}