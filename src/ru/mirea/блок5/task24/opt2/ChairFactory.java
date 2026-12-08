package ru.mirea.блок5.task24.opt2;

public class ChairFactory implements AbstractChairFactory {
    private final int victorianAge;

    public ChairFactory() {
        this(120);
    }

    public ChairFactory(int victorianAge) {
        this.victorianAge = victorianAge;
    }

    @Override
    public VictorianChair createVictorianChair() {
        return new VictorianChair(victorianAge);
    }

    @Override
    public MagicChair createMagicChair() {
        return new MagicChair();
    }

    @Override
    public FunctionalChair createFunctionalChair() {
        return new FunctionalChair();
    }
}
