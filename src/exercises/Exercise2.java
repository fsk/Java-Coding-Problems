package exercises;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

public class Exercise2 {

    public static void main(String[] args) {


        String abc = "Furkan";

        System.out.println(abc.charAt(2));
        //System.out.println(Integer.parseInt(String.valueOf(abc.charAt(2))));

        //Enter order is equal output order. Because this is thread safe.
        Map<String, Integer> map = new LinkedHashMap<>();
        map.put("A", 1);
        map.put("B", 2);
        map.put("C", 3);
        System.out.println(map);


        //Egerki text blocklarda """ isaretini stringin sonuna yazarsaniz new line ekler.
//        String sql = """
//             SELECT *
//             FROM users
//             WHERE id = 1""";
//
//        System.out.print(sql);

        System.out.println();

        String sql2= """ 
            UPDATE "public"."office"
            SET ("address_first", "address_second", "phone") =
              (SELECT "public"."employee"."first_name",
                      "public"."employee"."last_name", ?
               FROM "public"."employee"
               WHERE "public"."employee"."job_title" = ?
""";

        System.out.print(sql2);


        String msg = """
            furkan
            sahin
            kulaksiz
        """.indent(10);

        System.out.println(msg);


        //stripTrailing methodu sonundaki satiri siler
        String poem = """
                           I would want to establish strength; root-like,
                           anchored in the hopes of solidity.
                           Forsake the contamination of instability.
                           Prove I'm the poet of each line of prose.
                """.stripTrailing();

        System.out.println(poem);


        String sql = """
             SELECT "public"."employee"."first_name" \
             FROM "public"."employee" \
             WHERE "public"."employee"."job_title" = ?\
             """;


        System.out.println(sql);

    }
}
