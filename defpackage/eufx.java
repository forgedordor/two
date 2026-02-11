package defpackage;

import java.util.Locale;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class eufx {
    public final String a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public eufx(int i, String str) {
        this.a = String.format(Locale.US, "%s_v%d", str, Integer.valueOf(i));
    }
}
