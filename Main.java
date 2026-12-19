package circulararry;
public class Main {

    // Packet Class
    static class Packet {

        String packetID;
        String sourceIP;
        String destinationIP;
        String protocol;

        static int nextID = 101;

        Packet(String sourceIP, String destinationIP,
               String protocol) {

            if (!isValidIP(sourceIP) ||
                    !isValidIP(destinationIP)) {
                throw new IllegalArgumentException("Invalid IP Address");
            }

            protocol = protocol.toUpperCase();

            if (!protocol.equals("TCP") &&
                    !protocol.equals("UDP") &&
                    !protocol.equals("ICMP")) {
                throw new IllegalArgumentException("Invalid Protocol");
            }

            this.packetID = "P" + nextID++;
            this.sourceIP = sourceIP;
            this.destinationIP = destinationIP;
            this.protocol = protocol;
        }

        static boolean isValidIP(String ip) {

            String[] parts = ip.split("\\.", -1);

            if (parts.length != 4) {
                return false;
            }

            for (String part : parts) {

                if (part.isEmpty()) {
                    return false;
                }

                if (!part.matches("[0-9]+")) {
                    return false;
                }

                try {
                    int number = Integer.parseInt(part);

                    if (number < 0 || number > 255) {
                        return false;
                    }

                } catch (NumberFormatException e) {
                    return false;
                }
            }

            return true;
        }

        public String toString() {
            return packetID + " | " + sourceIP +
                    " | " + destinationIP +
                    " | " + protocol;
        }
    }

    // Circular Array Queue Class
    static class CircularQueue {

        Packet[] queue;
        int front;
        int size;
        int capacity;

        CircularQueue() {
            capacity = 4;
            queue = new Packet[capacity];
            front = 0;
            size = 0;
        }

        // Check if queue is empty
        boolean isEmpty() {
            return size == 0;
        }

        // Check if queue is full
        boolean isFull() {
            return size == capacity;
        }

        // Return queue size
        int size() {
            return size;
        }

        // Calculate rear index
        int rearIndex() {
            if (isEmpty()) {
                return -1;
            }

            return (front + size - 1) % capacity;
        }

        // Expand capacity
        void expandCapacity() {

            int newCapacity = capacity * 2;

            Packet[] newQueue = new Packet[newCapacity];

            for (int i = 0; i < size; i++) {

                newQueue[i] =
                        queue[(front + i) % capacity];
            }

            queue = newQueue;
            capacity = newCapacity;
            front = 0;

            System.out.println("Capacity expanded to: " + capacity);
        }

        // Insert new packet
        void enqueue(Packet packet) {

            if (isFull()) {
                expandCapacity();
            }

            int rear = (front + size) % capacity;

            queue[rear] = packet;

            size++;

            System.out.println("Added: " + packet.packetID);
        }

        // Remove oldest packet
        Packet dequeue() {

            if (isEmpty()) {
                System.out.println("Queue is empty. No packet to remove.");
                return null;
            }

            Packet removed = queue[front];

            queue[front] = null;

            front = (front + 1) % capacity;

            size--;

            System.out.println("Removed: " + removed.packetID);

            return removed;
        }

        // Display all packets
        void displayAll() {

            if (isEmpty()) {
                System.out.println("Queue is empty.");
                return;
            }

            System.out.println("Waiting Packets:");

            for (int i = 0; i < size; i++) {

                int index = (front + i) % capacity;

                System.out.println(queue[index]);
            }
        }
    }

    // Main Method
    public static void main(String[] args) {

        CircularQueue q = new CircularQueue();

        System.out.println("===== NETWORK PACKET QUEUE MANAGEMENT =====");

        // STEP 1
        System.out.println("\nSTEP 1: New Queue");

        System.out.println("Size: " + q.size());
        System.out.println("Empty: " + q.isEmpty());

        q.dequeue();

        // STEP 2
        System.out.println("\nSTEP 2: Enqueue P101-P104");

        q.enqueue(new Packet("192.168.1.10", "192.168.1.20", "TCP"));
        q.enqueue(new Packet("192.168.1.11", "192.168.1.21", "UDP"));
        q.enqueue(new Packet("192.168.1.12", "192.168.1.22", "ICMP"));
        q.enqueue(new Packet("192.168.1.13", "192.168.1.23", "TCP"));

        System.out.println("Size: " + q.size());
        System.out.println("Full: " + q.isFull());
        System.out.println("Capacity: " + q.capacity);

        // STEP 3
        System.out.println("\nSTEP 3: Dequeue Twice");

        q.dequeue();
        q.dequeue();

        System.out.println("Size: " + q.size());

        // STEP 4
        System.out.println("\nSTEP 4: Enqueue P105 and P106");

        q.enqueue(new Packet("192.168.1.14", "192.168.1.24", "UDP"));
        q.enqueue(new Packet("192.168.1.15", "192.168.1.25", "TCP"));

        System.out.println("Size: " + q.size());
        System.out.println("Front: " + q.front);
        System.out.println("Rear: " + q.rearIndex());

        // STEP 5
        System.out.println("\nSTEP 5: Enqueue P107");

        q.enqueue(new Packet("192.168.1.16", "192.168.1.26", "ICMP"));

        System.out.println("Capacity: " + q.capacity);
        System.out.println("Size: " + q.size());

        // STEP 6
        System.out.println("\nSTEP 6: Display All Packets");

        q.displayAll();

        System.out.println("\nDequeue All Packets:");

        while (!q.isEmpty()) {
            q.dequeue();
        }

        System.out.println("Size: " + q.size());
        System.out.println("Empty: " + q.isEmpty());

        // STEP 7
        System.out.println("\nSTEP 7: Expand Capacity Separately");

        q.expandCapacity();

        System.out.println("Capacity: " + q.capacity);
        System.out.println("Size: " + q.size());
        System.out.println("Empty: " + q.isEmpty());

        System.out.println("\n===== PROGRAM FINISHED =====");
    }
}
