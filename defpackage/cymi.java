package defpackage;

import j$.time.Instant;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class cymi implements fdpm {
    final /* synthetic */ fdpm a;
    final /* synthetic */ cymk b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cymi(fdpm fdpmVar, cymk cymkVar) {
        this.a = fdpmVar;
        this.b = cymkVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        cymh cymhVar;
        if (fcxyVar instanceof cymh) {
            cymhVar = (cymh) fcxyVar;
            int i = cymhVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                cymhVar.b = i - Integer.MIN_VALUE;
            } else {
                cymhVar = new cymh(this, fcxyVar);
            }
        }
        Object obj2 = cymhVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = cymhVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar = this.a;
            cbmn cbmnVar = (cbmn) obj;
            String str = cbmnVar.a;
            Instant instantOfEpochMilli = Instant.ofEpochMilli(cbmnVar.b);
            instantOfEpochMilli.getClass();
            Instant instantF = this.b.a.f();
            instantF.getClass();
            cynj cynjVar = new cynj(str, instantOfEpochMilli, instantF, cbmnVar.c, cbmnVar.d);
            cymhVar.b = 1;
            if (fdpmVar.fO(cynjVar, cymhVar) == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(obj2);
        }
        return fctx.a;
    }
}
