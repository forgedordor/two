package defpackage;

import j$.time.Duration;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class avbc implements fdpm {
    final /* synthetic */ fdpm a;
    final /* synthetic */ Duration b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public avbc(fdpm fdpmVar, Duration duration) {
        this.b = duration;
        this.a = fdpmVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x004b, code lost:
    
        if (defpackage.eooa.a(r6, r0) == r1) goto L23;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        avbb avbbVar;
        if (fcxyVar instanceof avbb) {
            avbbVar = (avbb) fcxyVar;
            int i = avbbVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                avbbVar.b = i - Integer.MIN_VALUE;
            } else {
                avbbVar = new avbb(this, fcxyVar);
            }
        }
        Object obj2 = avbbVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = avbbVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar = this.a;
            avbbVar.b = 1;
            if (fdpmVar.fO(obj, avbbVar) != fcylVar) {
            }
            return fcylVar;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(obj2);
            return fctx.a;
        }
        fctl.b(obj2);
        Duration duration = this.b;
        avbbVar.b = 2;
    }
}
