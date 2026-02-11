package defpackage;

import android.net.Uri;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dncg {
    public final dndk a;
    private final dnco b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dncg(dndk dndkVar, dnco dncoVar) {
        dndkVar.getClass();
        this.a = dndkVar;
        this.b = dncoVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Object a(Uri uri, fcxy fcxyVar) {
        dncf dncfVar = new dncf(this, uri, null);
        dnco dncoVar = this.b;
        return fdin.a(dncoVar.b.hE(), new dncn(dncoVar, dncfVar, null), fcxyVar);
    }
}
