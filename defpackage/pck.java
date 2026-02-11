package defpackage;

import java.util.ArrayList;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class pck {
    private final List c = new ArrayList();
    public final wf a = new pci(this);
    public final pcv b = new pcj(this);

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void a(pcl pclVar) {
        this.c.add(pclVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final void b() {
        for (pcl pclVar : this.c) {
            if (pclVar.k()) {
                pclVar.g();
            }
        }
    }
}
