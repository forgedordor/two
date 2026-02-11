package defpackage;

import java.util.Iterator;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class ont extends ouk {
    final /* synthetic */ onv a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ont(onv onvVar) {
        this.a = onvVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ouk
    public final void a(orr orrVar, orp orpVar) {
        Iterator it = this.a.j.iterator();
        while (it.hasNext()) {
            ((fdat) it.next()).a(orrVar, orpVar);
        }
    }
}
