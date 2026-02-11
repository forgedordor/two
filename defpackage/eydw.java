package defpackage;

import j$.util.DesugarCollections;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class eydw extends evsf implements eydy {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public eydw() {
        super(eydx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eydy
    public final int a() {
        return ((eydx) this.instance).c.size();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eydy
    public final String b() {
        return ((eydx) this.instance).b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eydy
    public final List c() {
        return DesugarCollections.unmodifiableList(((eydx) this.instance).d);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r0v3, resolved type: E */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.eydy
    public final String d() {
        return (String) ((eydx) this.instance).c.get(0);
    }
}
