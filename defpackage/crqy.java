package defpackage;

import java.util.Collection;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class crqy implements crra {
    final /* synthetic */ dids a;
    final /* synthetic */ dids b;
    final /* synthetic */ Collection c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public crqy(dids didsVar, dids didsVar2, Collection collection) {
        this.a = didsVar;
        this.b = didsVar2;
        this.c = collection;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.crra
    public final boolean a(String str) {
        return this.a.b(str) || this.b.b(str) || this.c.contains(str);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dids
    public final boolean b(String str) {
        return this.a.b(str);
    }
}
