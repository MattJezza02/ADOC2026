package Day6;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.*;

public class Answer {

    static List<Node> vistQue = new ArrayList<>();

    public static class Node {

        int id;
        List<Integer> connections = new ArrayList<>();
        int pointADis = -1;
        int pointBDis = -1;

        public Node(int id) {
            this.id = id;
        }

        public void BFS(Boolean firstTime) {
            for (Integer con : connections) {
                if (firstTime) {
                    if (nodes.get(con).pointADis == -1) {
                        nodes.get(con).pointADis = pointADis + 1;
                        vistQue.add(nodes.get(con));
                    }
                } else {
                    if (nodes.get(con).pointBDis == -1) {
                        nodes.get(con).pointBDis = pointBDis + 1;
                        vistQue.add(nodes.get(con));
                    }
                }
            }
            vistQue.removeFirst();
        }
    }

    static HashMap<Integer, Node> nodes = new HashMap<>();
    private static final Map<Integer, Point> anchorCoordinates = Map.of(
            1, new Point(47, 30),
            2, new Point(29, 59),
            3, new Point(56, 35)
    );
    private static final int[][] transforms = {
            {1, 0, 0, 1},
            {0, -1, 1, 0},
            {-1, 0, 0, -1},
            {0, 1, -1, 0},
            {-1, 0, 0, 1},
            {1, 0, 0, -1},
            {0, 1, 1, 0},
            {0, -1, -1, 0}
    };

    public static void main(String[] args) {
        try {
            Scanner scanner = new Scanner(new File("src/Day6/Input.txt"));

            while (scanner.hasNextLine()) {
                String inputLine = scanner.nextLine();
                if (inputLine.isBlank()) {
                    continue;
                }

                List<String> line = List.of(inputLine.split("-"));
                int first = Integer.parseInt(line.getFirst());
                List<Integer> seconds = List.of(line.get(1).split(",")).stream()
                        .map(Integer::parseInt)
                        .toList();

                if (!nodes.containsKey(first)) {
                    nodes.put(first, new Node(first));
                }
                for (int id : seconds) {
                    if (!nodes.containsKey(id)) {
                        nodes.put(id, new Node(id));
                    }
                    nodes.get(first).connections.add(id);
                    nodes.get(id).connections.add(first);
                }
            }
            scanner.close();
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }

        List<Node> corners = new ArrayList<>();
        for (Node node : nodes.values()) {
            if (node.connections.size() == 2) {
                corners.add(node);
            }
        }
        if (corners.size() != 4) {
            throw new IllegalStateException("Expected four corner lights, found " + corners.size());
        }

        Node fistCorner = corners.getFirst();

        vistQue.add(fistCorner);
        fistCorner.pointADis = 0;

        while (!vistQue.isEmpty()) {
            vistQue.getFirst().BFS(true);
        }

        Node secondCorner = corners.get(1);
        for (int i = 2; i < corners.size(); i++) {
            if (corners.get(i).pointADis < secondCorner.pointADis) {
                secondCorner = corners.get(i);
            }
        }

        vistQue.add(secondCorner);
        secondCorner.pointBDis = 0;

        while (!vistQue.isEmpty()) {
            vistQue.getFirst().BFS(false);
        }

        for (Node node : nodes.values()) {
            if (node.pointADis == secondCorner.pointADis && node.pointBDis == fistCorner.pointBDis) {
                System.out.println("PartOne: " + node.id);
                break;
            }
        }

        int sideLength = secondCorner.pointADis;
        Map<Integer, Point> localCoordinates = new HashMap<>();
        for (Node node : nodes.values()) {
            int xNumerator = node.pointADis - node.pointBDis + sideLength;
            int yNumerator = node.pointADis + node.pointBDis - sideLength;
            if (xNumerator % 2 != 0 || yNumerator % 2 != 0) {
                throw new IllegalStateException("Inconsistent grid distances for light " + node.id);
            }
            localCoordinates.put(node.id, new Point(xNumerator / 2, yNumerator / 2));
        }

        Point target = orientCoordinates(localCoordinates);
        System.out.println("PartTwo: " + target.x + "," + target.y);
    }

    private static Point orientCoordinates(Map<Integer, Point> localCoordinates) {
        if (!localCoordinates.containsKey(2026)) {
            throw new IllegalStateException("Could not find light 2026");
        }

        for (int[] transform : transforms) {
            Point lightOne = transform(localCoordinates.get(1), transform);
            Point offset = new Point(
                    anchorCoordinates.get(1).x - lightOne.x,
                    anchorCoordinates.get(1).y - lightOne.y
            );

            boolean matches = true;
            for (int anchorId : anchorCoordinates.keySet()) {
                Point positioned = transform(localCoordinates.get(anchorId), transform).translate(offset);
                if (!positioned.equals(anchorCoordinates.get(anchorId))) {
                    matches = false;
                    break;
                }
            }
            if (matches) {
                return transform(localCoordinates.get(2026), transform).translate(offset);
            }
        }
        throw new IllegalStateException("Could not orient the grid using the supplied anchor lights");
    }

    private static Point transform(Point point, int[] matrix) {
        return new Point(
                matrix[0] * point.x + matrix[1] * point.y,
                matrix[2] * point.x + matrix[3] * point.y
        );
    }

    private record Point(int x, int y) {
        private Point translate(Point offset) {
            return new Point(x + offset.x, y + offset.y);
        }
    }
}
