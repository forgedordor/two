package defpackage;

import androidx.car.app.hardware.common.CarZone;
import androidx.car.app.navigation.model.Maneuver;
import com.sun.jna.Function;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class fgkh {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0092, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean a(fgme fgmeVar) {
        char cA;
        if (!fgmeVar.j()) {
            return false;
        }
        if (fgmeVar.k('<')) {
            while (fgmeVar.j() && (cA = fgmeVar.a()) != '\n' && cA != '<') {
                if (cA == '>') {
                    fgmeVar.h();
                    return true;
                }
                if (cA != '\\') {
                    fgmeVar.h();
                } else {
                    fgmeVar.h();
                    if (d(fgmeVar.a())) {
                        fgmeVar.h();
                    }
                }
            }
            return false;
        }
        int i = 0;
        boolean z = true;
        while (true) {
            if (!fgmeVar.j()) {
                break;
            }
            char cA2 = fgmeVar.a();
            if (cA2 != ' ') {
                if (cA2 == '\\') {
                    fgmeVar.h();
                    if (d(fgmeVar.a())) {
                        fgmeVar.h();
                    }
                } else if (cA2 == '(') {
                    i++;
                    if (i > 32) {
                        return false;
                    }
                    fgmeVar.h();
                } else if (cA2 != ')') {
                    if (Character.isISOControl(cA2)) {
                        return !z;
                    }
                    fgmeVar.h();
                } else {
                    if (i == 0) {
                        return true;
                    }
                    fgmeVar.h();
                    i--;
                }
                z = false;
            } else if (z) {
                return false;
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static boolean b(fgme fgmeVar) {
        while (fgmeVar.j()) {
            switch (fgmeVar.a()) {
                case '[':
                    return false;
                case '\\':
                    fgmeVar.h();
                    if (!d(fgmeVar.a())) {
                        break;
                    } else {
                        fgmeVar.h();
                        break;
                    }
                case ']':
                    return true;
                default:
                    fgmeVar.h();
                    break;
            }
        }
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static boolean c(fgme fgmeVar, char c) {
        while (fgmeVar.j()) {
            char cA = fgmeVar.a();
            if (cA == '\\') {
                fgmeVar.h();
                if (d(fgmeVar.a())) {
                    fgmeVar.h();
                }
            } else {
                if (cA == c) {
                    return true;
                }
                if (c == ')' && cA == '(') {
                    return false;
                }
                fgmeVar.h();
            }
        }
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static boolean d(char c) {
        switch (c) {
            case '!':
            case '\"':
            case '#':
            case '$':
            case '%':
            case '&':
            case Maneuver.TYPE_DESTINATION /* 39 */:
            case '(':
            case ')':
            case '*':
            case '+':
            case ',':
            case '-':
            case '.':
            case '/':
                return true;
            default:
                switch (c) {
                    case ':':
                    case ';':
                    case '<':
                    case '=':
                    case '>':
                    case Function.ALT_CONVENTION /* 63 */:
                    case '@':
                        return true;
                    default:
                        switch (c) {
                            case '[':
                            case '\\':
                            case ']':
                            case '^':
                            case '_':
                            case CarZone.CAR_ZONE_COLUMN_PASSENGER /* 96 */:
                                return true;
                            default:
                                switch (c) {
                                    case '{':
                                    case '|':
                                    case '}':
                                    case '~':
                                        return true;
                                    default:
                                        return false;
                                }
                        }
                }
        }
    }
}
