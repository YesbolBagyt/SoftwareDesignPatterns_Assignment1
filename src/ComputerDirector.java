public class ComputerDirector {
    private ComputerBuilder builder;

    public ComputerDirector(ComputerBuilder builder) {
        this.builder = builder;
    }

    public Computer constructOfficePC() {
        return builder.setCpu("Intel i3")
                .setRam("8GB")
                .setStorage("256GB SSD")
                .setGpu("Integrated")
                .setPowerSupply("400W")
                .setCaseType("Mini Tower")
                .build();
    }

    public Computer constructServerPC() {
        return builder.setCpu("AMD EPYC")
                .setRam("64GB ECC")
                .setStorage("4TB HDD")
                .setGpu("None")
                .setPowerSupply("1000W Redundant")
                .setCaseType("Rackmount")
                .build();
    }

    public Computer constructLaptopPC() {
        return builder.setCpu("Intel i5")
                .setRam("16GB")
                .setStorage("512GB SSD")
                .setGpu("NVIDIA MX450")
                .setPowerSupply("65W Adapter")
                .setCaseType("Laptop")
                .build();
    }
}
