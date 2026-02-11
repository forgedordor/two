package defpackage;

import java.util.Iterator;
import java.util.Map;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class akr extends akt implements Iterator {
    final /* synthetic */ aku a;
    private akq b;
    private boolean c = true;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public akr(aku akuVar) {
        this.a = akuVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Method merged with bridge method: next()Ljava/lang/Object; */
    @Override // java.util.Iterator
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final Map.Entry next() {
        akq akqVar;
        if (this.c) {
            this.c = false;
            akqVar = this.a.b;
        } else {
            akq akqVar2 = this.b;
            akqVar = akqVar2 != null ? akqVar2.c : null;
        }
        this.b = akqVar;
        return this.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.akt
    public final void dI(akq akqVar) {
        akq akqVar2 = this.b;
        if (akqVar == akqVar2) {
            akq akqVar3 = akqVar2.d;
            this.b = akqVar3;
            this.c = akqVar3 == null;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.c) {
            return this.a.b != null;
        }
        akq akqVar = this.b;
        return (akqVar == null || akqVar.c == null) ? false : true;
    }
}
