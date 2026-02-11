package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class wkd implements fdpm {
    final /* synthetic */ fdpm a;
    final /* synthetic */ wkk b;
    final /* synthetic */ vvs c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public wkd(fdpm fdpmVar, wkk wkkVar, vvs vvsVar) {
        this.a = fdpmVar;
        this.b = wkkVar;
        this.c = vvsVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        wkc wkcVar;
        fdbi fdbiVar;
        Object dilbVar;
        if (fcxyVar instanceof wkc) {
            wkcVar = (wkc) fcxyVar;
            int i = wkcVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                wkcVar.b = i - Integer.MIN_VALUE;
            } else {
                wkcVar = new wkc(this, fcxyVar);
            }
        }
        Object obj2 = wkcVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = wkcVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar = this.a;
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            wkk wkkVar = this.b;
            dogj dogjVarA = dogi.a(((vvo) this.c).b, wkkVar.d.d);
            if (dogjVarA instanceof dogg) {
                int i3 = fdcj.a;
                fdbiVar = new fdbi(dojp.class);
            } else if (dogjVarA instanceof dohm) {
                int i4 = fdcj.a;
                fdbiVar = new fdbi(dojr.class);
            } else if (dogjVarA instanceof dojm) {
                int i5 = fdcj.a;
                fdbiVar = new fdbi(doju.class);
            } else {
                int i6 = fdcj.a;
                fdbiVar = new fdbi(dlto.class);
            }
            if (fdbq.f(fdbiVar, new fdbi(dojr.class))) {
                dilbVar = new dilg();
            } else if (fdbq.f(fdbiVar, new fdbi(doju.class))) {
                dilbVar = new dilk();
            } else if (fdbq.f(fdbiVar, new fdbi(dojp.class))) {
                dilbVar = new dikn("", null, null, false, false, false, null, new diki(zBooleanValue, wkkVar.f.a()));
            } else {
                if (!fdbq.f(fdbiVar, new fdbi(dlto.class))) {
                    throw new UnsupportedOperationException(a.h(fdbiVar, "Cannot convert unresolved ", " to AttachmentUiData"));
                }
                dilbVar = new dilb();
            }
            wkcVar.b = 1;
            if (fdpmVar.fO(dilbVar, wkcVar) == fcylVar) {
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
