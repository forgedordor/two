package defpackage;

import java.util.Iterator;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class dcvc {
    final /* synthetic */ dcvk a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dcvc(dcvk dcvkVar) {
        this.a = dcvkVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void a(dcvl dcvlVar) {
        dcvk dcvkVar = this.a;
        dcvkVar.a = dcvlVar;
        Iterator it = dcvkVar.c.iterator();
        while (it.hasNext()) {
            ((dcvj) it.next()).b();
        }
        dcvkVar.c.clear();
        dcvkVar.b = null;
    }
}
