import java.lang.foreign.Arena;
import java.lang.foreign.MemorySegment;
import java.lang.foreign.ValueLayout;

// Trying to allocate 1 GB of RAM for 5 minutes
// 1GB / 32GB DDR5 = ((1 / 32) 100) 3% - 4% increase in the windows resource monitor
public static void main(String[] args) throws InterruptedException {

    try (Arena arena = Arena.ofConfined()) {

        MemorySegment partition = arena.allocate(1024L * 1024 * 1024); //32,768

        for (long i = 0; i < partition.byteSize(); i += 4096) {
            partition.set(ValueLayout.JAVA_BYTE, i, (byte) 1);
        }

        System.out.println("Allocated 1GB");

        Thread.sleep(300000);

        System.out.println("Released 1GB");
    }
}
