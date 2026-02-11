package defpackage;

import java.util.Collection;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class didt implements dids {
    final /* synthetic */ Collection a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public didt(Collection collection) {
        this.a = collection;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dids
    public final boolean b(String str) {
        return this.a.contains(str);
    }
}
