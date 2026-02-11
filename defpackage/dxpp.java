package defpackage;

import java.util.Comparator;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dxpp implements Comparator {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return fcxl.a(Integer.valueOf(((evfx) obj).hashCode()), Integer.valueOf(((evfx) obj2).hashCode()));
    }
}
