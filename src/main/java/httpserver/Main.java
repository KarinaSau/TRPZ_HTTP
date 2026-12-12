package httpserver;

import p2p.PeerNode;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        int port = args.length > 0
                ? Integer.parseInt(args[0])
                : 8080;

        if (port != 8080 && port != 8081) {
            throw new IllegalArgumentException("Use port 8080 or 8081");
        }

        int otherPort = port == 8080 ? 8081 : 8080;

        PeerNode node = new PeerNode(
                "Peer-" + port,
                port,
                List.of("127.0.0.1:" + otherPort)
        );

        Runtime.getRuntime().addShutdownHook(
                new Thread(node::stop)
        );

        node.start();
    }
}