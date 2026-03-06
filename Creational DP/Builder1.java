class Computer {

    private String CPU;
    private String RAM;
    private String Storage;

    public static class Builder {

        private String CPU;
        private String RAM;
        private String Storage;

        public Builder setCPU(String CPU) {
            this.CPU = CPU;
            return this;
        }

        public Builder setRAM(String RAM) {
            this.RAM = RAM;
            return this;
        }

        public Builder setStorage(String Storage) {
            this.Storage = Storage;
            return this;
        }

        public Computer build() {
            Computer c = new Computer();
            c.CPU = this.CPU;
            c.RAM = this.RAM;
            c.Storage = this.Storage;
            return c;
        }
    }

    public void show() {
        System.out.println(CPU + " " + RAM + " " + Storage);
    }
}

public class Builder1 {
    public static void main(String[] args) {

        Computer pc = new Computer.Builder()
                .setCPU("Intel i7")
                .setRAM("16GB")
                .setStorage("1TB")
                .build();

        pc.show();
    }
}