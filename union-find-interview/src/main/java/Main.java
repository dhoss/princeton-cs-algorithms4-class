import java.time.OffsetDateTime;
import java.util.*;

public class Main {
  static void main(String... args) {

    Map<OffsetDateTime, List<Integer>> connections = new HashMap<>();
    Map<String, OffsetDateTime> connectionSetByDate = new HashMap<>();

    OffsetDateTime now = OffsetDateTime.now();

    Integer j = 0;
    Integer g = 1;
    Integer f = 2;
    Integer i = 3;

    connections.put(now.minusDays(1), List.of(j, g));

    connections.put(now.minusDays(2), List.of(g, f));

    connections.put(now.minusDays(3), List.of(f, i));

   // connections.put(now.minusDays(4), List.of(j, g));

   // connections.put(now.minusDays(5), List.of(g, i));

    QuickUnionUF quf = new QuickUnionUF(4);

    // create tree of connections
    for (var connection : connections.entrySet()) {
      List<Integer> value = connection.getValue();
      quf.union(value.getFirst(), value.getLast());
      connectionSetByDate.put(
          String.join(
              "",
              Arrays.stream(quf.id())
                  .mapToObj(String::valueOf)
                  .toList()),
          connection.getKey());
    }

    String allConnectedKey = "" +
        quf.root(j) +
        quf.root(g) +
        quf.root(f) +
        quf.root(i);

    System.out.println("EARLIEST CONNECTION DATE " + connectionSetByDate.get(allConnectedKey));

  }
}