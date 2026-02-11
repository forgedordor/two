package defpackage;

import java.util.Iterator;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class ono {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final boolean a(ojx ojxVar, int i) {
        Iterator itA = ojv.b(ojxVar).a();
        while (itA.hasNext()) {
            if (((ojx) itA.next()).c() == i) {
                return true;
            }
        }
        return false;
    }
}
