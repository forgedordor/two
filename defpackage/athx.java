package defpackage;

import java.util.ArrayDeque;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class athx {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final atib a(atha athaVar, ArrayDeque arrayDeque, ArrayDeque arrayDeque2, boolean z) {
        if (z) {
            athaVar.e.a.addAll(arrayDeque2);
        }
        return new atib(athaVar, arrayDeque, z);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void b(athk athkVar, ArrayDeque arrayDeque, ArrayDeque arrayDeque2) {
        arrayDeque.add(athkVar);
        arrayDeque2.add(athkVar.a());
    }
}
