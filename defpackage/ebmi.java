package defpackage;

import androidx.car.app.hardware.common.CarZone;
import java.util.Hashtable;
import java.util.Locale;
import java.util.Vector;

/* compiled from: PG */
/* loaded from: classes5.dex */
public abstract class ebmi extends ebmo {
    protected static final Hashtable a = new Hashtable();
    protected static final Object b = new Object();
    protected static final Hashtable c = new Hashtable();
    protected Hashtable d;
    public ebmq e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ebmi(String str) {
        j(str);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static String b(char c2) {
        return Character.valueOf(c2).toString();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final boolean k(char c2) {
        return t(c2) || c2 == '!' || c2 == '%' || c2 == '\'' || c2 == '~' || c2 == '*' || c2 == '+' || c2 == '-' || c2 == '.' || c2 == '_' || c2 == '`';
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0073 A[FALL_THROUGH] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00a6 A[FALL_THROUGH] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ebmq a(int i) throws ebml {
        char cO;
        if (i <= 2048) {
            char c2 = (char) i;
            char cO2 = o(0);
            if (cO2 != c2) {
                throw new ebml(this.f + "\nExpecting  >>>" + c2 + "<<< got >>>" + cO2 + "<<<");
            }
            q(1);
        } else if (i == 4095) {
            if (!l()) {
                throw new ebml(String.valueOf(this.f).concat("\nID expected"));
            }
            String strF = f();
            ebmq ebmqVar = new ebmq();
            this.e = ebmqVar;
            ebmqVar.a = strF;
            ebmqVar.b = 4095;
        } else if (i == 4094) {
            try {
                cO = o(0);
            } catch (ebml unused) {
            }
            if (!t(cO) && cO != '\'' && cO != '=' && cO != '[' && cO != '*' && cO != '+' && cO != ':' && cO != ';' && cO != '?' && cO != '@') {
                switch (cO) {
                    default:
                        switch (cO) {
                            default:
                                switch (cO) {
                                    default:
                                        switch (cO) {
                                            case '{':
                                            case '|':
                                            case '}':
                                            case '~':
                                                break;
                                            default:
                                                throw new ebml(String.valueOf(this.f).concat("\nID expected"));
                                        }
                                    case ']':
                                    case '^':
                                    case '_':
                                    case CarZone.CAR_ZONE_COLUMN_PASSENGER /* 96 */:
                                        int i2 = this.g;
                                        while (r()) {
                                            char cO3 = o(0);
                                            if (t(cO3)) {
                                                q(1);
                                            } else {
                                                if (cO3 != '\'' && cO3 != '[' && cO3 != '*' && cO3 != '+' && cO3 != ':' && cO3 != ';' && cO3 != '?' && cO3 != '@') {
                                                    switch (cO3) {
                                                        default:
                                                            switch (cO3) {
                                                                default:
                                                                    switch (cO3) {
                                                                        default:
                                                                            switch (cO3) {
                                                                            }
                                                                        case ']':
                                                                        case '^':
                                                                        case '_':
                                                                        case CarZone.CAR_ZONE_COLUMN_PASSENGER /* 96 */:
                                                                            q(1);
                                                                            continue;
                                                                    }
                                                                case '-':
                                                                case '.':
                                                                case '/':
                                                                    break;
                                                            }
                                                        case '!':
                                                        case '\"':
                                                        case '#':
                                                        case '$':
                                                        case '%':
                                                            break;
                                                    }
                                                    String strSubstring = this.f.substring(i2, this.g);
                                                    ebmq ebmqVar2 = new ebmq();
                                                    this.e = ebmqVar2;
                                                    ebmqVar2.a = strSubstring;
                                                    ebmqVar2.b = 4094;
                                                    break;
                                                }
                                                q(1);
                                                continue;
                                            }
                                        }
                                        String strSubstring2 = this.f.substring(i2, this.g);
                                        ebmq ebmqVar22 = new ebmq();
                                        this.e = ebmqVar22;
                                        ebmqVar22.a = strSubstring2;
                                        ebmqVar22.b = 4094;
                                        break;
                                }
                            case '-':
                            case '.':
                            case '/':
                                break;
                        }
                    case '!':
                    case '\"':
                    case '#':
                    case '$':
                    case '%':
                        break;
                }
            }
            int i22 = this.g;
            while (r()) {
            }
            String strSubstring22 = this.f.substring(i22, this.g);
            ebmq ebmqVar222 = new ebmq();
            this.e = ebmqVar222;
            ebmqVar222.a = strSubstring22;
            ebmqVar222.b = 4094;
        } else {
            String strF2 = f();
            Integer num = (Integer) this.d.get(strF2.toUpperCase(Locale.US));
            if (num == null || num.intValue() != i) {
                throw new ebml(this.f + "\nUnexpected Token : " + strF2);
            }
            ebmq ebmqVar3 = new ebmq();
            this.e = ebmqVar3;
            ebmqVar3.a = strF2;
            ebmqVar3.b = i;
        }
        return this.e;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String c() {
        if (this.g >= this.f.length()) {
            return null;
        }
        return this.f.substring(this.g);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String d() throws ebml {
        StringBuilder sb = new StringBuilder();
        try {
            if (!Character.isDigit(o(0))) {
                throw new ebml(this.f + ": Unexpected token at " + o(0));
            }
            sb.append(o(0));
            q(1);
            while (true) {
                char cO = o(0);
                if (!Character.isDigit(cO)) {
                    return sb.toString();
                }
                sb.append(cO);
                q(1);
            }
        } catch (ebml unused) {
            return sb.toString();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String e() throws ebml {
        StringBuilder sb = new StringBuilder();
        if (o(0) != '\"') {
            return null;
        }
        q(1);
        while (true) {
            char cN = n();
            if (cN == '\"') {
                return sb.toString();
            }
            if (cN == '\\') {
                sb.append('\\');
                sb.append(n());
            } else {
                sb.append(cN);
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String f() {
        StringBuilder sb = new StringBuilder();
        while (r()) {
            try {
                char cO = o(0);
                if (!k(cO)) {
                    break;
                }
                q(1);
                sb.append(cO);
            } catch (ebml unused) {
                return sb.toString();
            }
        }
        return sb.toString();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: TODO: convert one arg to string using `String.valueOf()`, args: r4v1 */
    public final Vector g(int i) throws ebml {
        int i2 = this.g;
        Vector vector = new Vector();
        for (int i3 = 0; i3 < i; i3++) {
            ebmq ebmqVar = new ebmq();
            if (l()) {
                String strF = f();
                ebmqVar.a = strF;
                Integer num = (Integer) this.d.get(strF.toUpperCase(Locale.US));
                if (num == null || !this.d.containsKey(strF.toUpperCase(Locale.US))) {
                    ebmqVar.b = 4095;
                } else {
                    ebmqVar.b = num.intValue();
                }
            } else {
                char cN = n();
                StringBuilder sb = new StringBuilder();
                sb.append(cN);
                ebmqVar.a = sb.toString();
                if (s(cN)) {
                    ebmqVar.b = 4099;
                } else {
                    if (Character.isDigit(cN)) {
                        cN = 4098;
                    }
                    ebmqVar.b = cN;
                }
            }
            vector.addElement(ebmqVar);
        }
        this.h = this.g;
        this.g = i2;
        return vector;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void h() {
        while (true) {
            try {
                if (o(0) != ' ' && o(0) != '\t') {
                    return;
                } else {
                    q(1);
                }
            } catch (ebml unused) {
                return;
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected final void i(String str, int i) {
        Integer numValueOf = Integer.valueOf(i);
        this.d.put(str, numValueOf);
        Hashtable hashtable = a;
        if (hashtable.containsKey(numValueOf)) {
            return;
        }
        hashtable.put(numValueOf, str);
    }

    public abstract void j(String str);

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean l() {
        try {
            return k(o(0));
        } catch (ebml unused) {
            return false;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String m() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 3; i++) {
            try {
                sb.append(o(i));
            } catch (ebml unused) {
                return sb.toString();
            }
        }
        return sb.toString();
    }
}
