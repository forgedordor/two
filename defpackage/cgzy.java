package defpackage;

import j$.time.Duration;
import j$.time.Instant;

/* compiled from: PG */
/* loaded from: classes8.dex */
final class cgzy extends fcyz implements fdat {
    int a;
    final /* synthetic */ chbd b;
    final /* synthetic */ chab c;
    private /* synthetic */ Object d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cgzy(chbd chbdVar, chab chabVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = chbdVar;
        this.c = chabVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((cgzy) c((fdpm) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:10:0x005e, code lost:
    
        if (r1.fO(r8, r7) == r0) goto L14;
     */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        fdpm fdpmVar;
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        if (i == 0) {
            fctl.b(obj);
            fdpmVar = (fdpm) this.d;
            chbd chbdVar = this.b;
            Instant instantF = this.c.a.f();
            instantF.getClass();
            Duration durationA = eooc.a(chbdVar.f, instantF);
            long j = fdhi.j(fdhk.g(durationA.getSeconds(), fdhl.d), fdhk.f(durationA.getNano(), fdhl.a));
            this.d = fdpmVar;
            this.a = 1;
            if (fdkj.d(j, this) != fcylVar) {
            }
            return fcylVar;
        }
        if (i != 1) {
            fctl.b(obj);
            return fctx.a;
        }
        fdpmVar = (fdpm) this.d;
        fctl.b(obj);
        chah chahVar = chah.b;
        this.d = null;
        this.a = 2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        cgzy cgzyVar = new cgzy(this.b, this.c, fcxyVar);
        cgzyVar.d = obj;
        return cgzyVar;
    }
}
