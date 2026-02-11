package defpackage;

import java.util.Locale;
import org.chromium.net.CronetException;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class asoa extends RuntimeException {
    public final CronetException a;
    public final int b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public asoa(String str, int i) {
        this(str, i, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static String a(int i) {
        return String.format(Locale.ENGLISH, "Business Info HTTP code was %d", Integer.valueOf(i));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public asoa(String str, int i, CronetException cronetException) {
        super(str);
        this.b = i;
        this.a = cronetException;
    }
}
