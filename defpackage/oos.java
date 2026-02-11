package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class oos implements fdpm {
    final /* synthetic */ fdpm a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public oos(fdpm fdpmVar) {
        this.a = fdpmVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        oor oorVar;
        if (fcxyVar instanceof oor) {
            oorVar = (oor) fcxyVar;
            int i = oorVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                oorVar.b = i - Integer.MIN_VALUE;
            } else {
                oorVar = new oor(this, fcxyVar);
            }
        }
        Object obj2 = oorVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = oorVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar = this.a;
            final orv orvVar = (orv) obj;
            fdqt fdqtVar = new fdqt(new fdqz(new ort(orvVar, null), orvVar.b.e), new oru(orvVar, null));
            oux ouxVar = orvVar.a;
            oux ouxVar2 = new oux(fdqtVar, ouxVar.b, ouxVar.c, new fdae() { // from class: ors
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdae
                public final Object invoke() {
                    osg osgVar = (osg) fcva.P(orvVar.b.a.a.a());
                    if (osgVar == null || !(osgVar instanceof osd)) {
                        return null;
                    }
                    osd osdVar = (osd) osgVar;
                    if (osdVar.b != orr.a) {
                        return null;
                    }
                    return osdVar;
                }
            });
            oorVar.b = 1;
            if (fdpmVar.fO(ouxVar2, oorVar) == fcylVar) {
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
