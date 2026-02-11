package defpackage;

import java.util.Comparator;

/* compiled from: PG */
/* loaded from: classes5.dex */
final class ekzk implements Comparator {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.Comparator
    public final /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        int i = ((ekzl) obj).a;
        int i2 = ((ekzl) obj2).a;
        if (i < i2) {
            return 1;
        }
        return i <= i2 ? 0 : -1;
    }
}
