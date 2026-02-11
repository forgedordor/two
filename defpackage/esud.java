package defpackage;

import java.net.URI;
import java.util.Collection;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class esud extends fbrv {
    public final ejxr a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public esud(ejxr ejxrVar) {
        this.a = ejxx.a(ejxrVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fbrp
    public final fbru a(URI uri, fbrn fbrnVar) {
        if (uri.getScheme().equals("lazyserver")) {
            return new esuc(this);
        }
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fbrp
    public final String b() {
        return "lazyserver";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fbrv
    public final /* synthetic */ Collection c() {
        int i = ekgb.d;
        return ekoe.a;
    }

    @Override // defpackage.fbrv
    public final void d() {
    }

    @Override // defpackage.fbrv
    public final void e() {
    }
}
