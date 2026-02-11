package defpackage;

import com.google.android.gms.common.api.Scope;
import java.util.Comparator;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class dbre implements Comparator {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.Comparator
    public final /* bridge */ /* synthetic */ int compare(Object obj, Object obj2) {
        return ((Scope) obj).b.compareTo(((Scope) obj2).b);
    }
}
