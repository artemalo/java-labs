package sfedu.ictis.passwordGenerator;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public final class PasswordContext {
    int length = 10;
    boolean useUppercase = false;
    boolean useLowercase = true;
    boolean useDigits = false;
    boolean useSpaces = false;
    boolean useSeparators = false;
    boolean useSpecsymobl = false;
}
