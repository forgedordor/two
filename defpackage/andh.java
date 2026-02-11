package defpackage;

import j$.time.Instant;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class andh {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final Instant a(List list) {
        Instant instantO;
        ajlt ajltVar = (ajlt) fcva.P(list);
        if (ajltVar != null && (instantO = ajltVar.o()) != null) {
            return instantO;
        }
        Instant instant = Instant.MIN;
        instant.getClass();
        return instant;
    }
}
