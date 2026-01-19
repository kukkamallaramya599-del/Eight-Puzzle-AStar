import java.util.*;

class Node {
    int[] state;
    int g, h, f;
    Node parent;

    Node(int[] state, int g, Node parent) {
        this.state = state;
        this.g = g;
        this.parent = parent;
        this.h = manhattanDistance(state);
        this.f = g + h;
    }

    static int manhattanDistance(int[] state) {
        int distance = 0;
        for (int i = 0; i < state.length; i++) {
            if (state[i] != 0) {
                int goalRow = (state[i] - 1) / 3;
                int goalCol = (state[i] - 1) % 3;
                int currRow = i / 3;
                int currCol = i % 3;
                distance += Math.abs(currRow - goalRow) + Math.abs(currCol - goalCol);
            }
        }
        return distance;
    }
}

public class EightPuzzleAStar {

    static final int[] GOAL = {1,2,3,4,5,6,7,8,0};

    static void printState(int[] state) {
        for (int i = 0; i < 9; i++) {
            System.out.print(state[i] + " ");
            if ((i + 1) % 3 == 0) System.out.println();
        }
        System.out.println();
    }

    static List<int[]> getNeighbors(int[] state) {
        List<int[]> neighbors = new ArrayList<>();
        int zeroIndex = 0;

        for (int i = 0; i < 9; i++)
            if (state[i] == 0) zeroIndex = i;

        int row = zeroIndex / 3;
        int col = zeroIndex % 3;

        int[][] moves = {{-1,0},{1,0},{0,-1},{0,1}};

        for (int[] move : moves) {
            int newRow = row + move[0];
            int newCol = col + move[1];

            if (newRow >= 0 && newRow < 3 && newCol >= 0 && newCol < 3) {
                int newIndex = newRow * 3 + newCol;
                int[] newState = state.clone();
                newState[zeroIndex] = newState[newIndex];
                newState[newIndex] = 0;
                neighbors.add(newState);
            }
        }
        return neighbors;
    }

    static boolean isGoal(int[] state) {
        return Arrays.equals(state, GOAL);
    }

    public static void main(String[] args) {

        int[] initialState = {1,2,3,4,0,6,7,5,8};

        PriorityQueue<Node> open = new PriorityQueue<>(Comparator.comparingInt(n -> n.f));
        Set<String> closed = new HashSet<>();

        open.add(new Node(initialState, 0, null));

        while (!open.isEmpty()) {
            Node current = open.poll();

            if (isGoal(current.state)) {
                System.out.println("Solution Path:");
                Stack<Node> path = new Stack<>();
                while (current != null) {
                    path.push(current);
                    current = current.parent;
                }
                while (!path.isEmpty()) {
                    Node n = path.pop();
                    printState(n.state);
                    System.out.println("g = " + n.g + ", h = " + n.h + ", f = " + n.f);
                }
                return;
            }

            closed.add(Arrays.toString(current.state));

            for (int[] neighbor : getNeighbors(current.state)) {
                if (!closed.contains(Arrays.toString(neighbor))) {
                    open.add(new Node(neighbor, current.g + 1, current));
                }
            }
        }
    }
}
