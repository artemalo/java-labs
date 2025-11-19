package sfedu.ictis.passwordGenerator;

public final class PasswordContext {
    int length = 10;
    boolean useUppercase = false;
    boolean useLowercase = true;
    boolean useDigits = false;
    boolean useSpaces = false;
    boolean useSeparators = false;
    boolean useSpecsymobl = false;

    public int getLength() {
        return length;
    }

    public void setLength(int length) {
        this.length = length;
    }

    public boolean isUseUppercase() {
        return useUppercase;
    }

    public void setUseUppercase(boolean useUppercase) {
        this.useUppercase = useUppercase;
    }

    public boolean isUseLowercase() {
        return useLowercase;
    }

    public void setUseLowercase(boolean useLowercase) {
        this.useLowercase = useLowercase;
    }

    public boolean isUseDigits() {
        return useDigits;
    }

    public void setUseDigits(boolean useDigits) {
        this.useDigits = useDigits;
    }

    public boolean isUseSpaces() {
        return useSpaces;
    }

    public void setUseSpaces(boolean useSpaces) {
        this.useSpaces = useSpaces;
    }

    public boolean isUseSeparators() {
        return useSeparators;
    }

    public void setUseSeparators(boolean useSeparators) {
        this.useSeparators = useSeparators;
    }

    public boolean isUseSpecsymobl() {
        return useSpecsymobl;
    }

    public void setUseSpecsymobl(boolean useSpecsymobl) {
        this.useSpecsymobl = useSpecsymobl;
    }
}
