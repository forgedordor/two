package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class bhs extends bhr {
    public final List a = new ArrayList();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public bhs(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            bhr bhrVar = (bhr) it.next();
            if (!(bhrVar instanceof bht)) {
                this.a.add(bhrVar);
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bhr
    public final void a(int i) {
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((bhr) it.next()).a(i);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bhr
    public final void b(int i, bib bibVar) {
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((bhr) it.next()).b(i, bibVar);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bhr
    public final void c(int i, bhv bhvVar) {
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((bhr) it.next()).c(i, bhvVar);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bhr
    public final void d(int i) {
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((bhr) it.next()).d(i);
        }
    }
}
