package defpackage;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class fdfl implements fdev {
    final /* synthetic */ fdev a;
    final /* synthetic */ Comparator b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fdfl(fdev fdevVar, Comparator comparator) {
        this.a = fdevVar;
        this.b = comparator;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdev
    public final Iterator a() {
        ArrayList arrayList = new ArrayList();
        fdep fdepVar = new fdep((fdeq) this.a);
        while (fdepVar.hasNext()) {
            arrayList.add(fdepVar.next());
        }
        fcva.s(arrayList, this.b);
        return arrayList.iterator();
    }
}
