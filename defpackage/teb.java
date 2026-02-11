package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class teb implements fdpm {
    final /* synthetic */ fdpm a;
    final /* synthetic */ tef b;
    final /* synthetic */ tdo c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public teb(fdpm fdpmVar, tef tefVar, tdo tdoVar) {
        this.a = fdpmVar;
        this.b = tefVar;
        this.c = tdoVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        tea teaVar;
        dito ditoVar;
        dito ditnVar;
        if (fcxyVar instanceof tea) {
            teaVar = (tea) fcxyVar;
            int i = teaVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                teaVar.b = i - Integer.MIN_VALUE;
            } else {
                teaVar = new tea(this, fcxyVar);
            }
        }
        Object obj2 = teaVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = teaVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar = this.a;
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            final tef tefVar = this.b;
            final tdo tdoVar = this.c;
            tds tdsVar = tdoVar.d;
            if (tdsVar != null) {
                if (tdsVar instanceof tdq) {
                    ditnVar = new ditm(((tdq) tdsVar).a);
                } else {
                    if (!(tdsVar instanceof tdr)) {
                        throw new fctg();
                    }
                    ditnVar = new ditn();
                }
                ditoVar = ditnVar;
            } else {
                ditoVar = null;
            }
            final tdk tdkVar = tdoVar.e;
            disa disaVar = tdkVar != null ? new disa(tdkVar.a, new fdae() { // from class: tdx
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdae
                public final Object invoke() {
                    tdkVar.b.invoke();
                    tdo tdoVar2 = tdoVar;
                    if (tdoVar2.h) {
                        tefVar.b(tdoVar2);
                    }
                    return fctx.a;
                }
            }) : null;
            final tdk tdkVar2 = tdoVar.f;
            teg tegVar = new teg(new ditp(new disb(tdoVar.b, disaVar, tdkVar2 != null ? new disa(tdkVar2.a, new fdae() { // from class: tdy
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdae
                public final Object invoke() {
                    tdkVar2.b.invoke();
                    tdo tdoVar2 = tdoVar;
                    if (tdoVar2.h) {
                        tefVar.b(tdoVar2);
                    }
                    return fctx.a;
                }
            }) : null, ditoVar, tdoVar.c, tdoVar.g ? new fdae() { // from class: tdz
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdae
                public final Object invoke() {
                    tefVar.b(tdoVar);
                    return fctx.a;
                }
            } : null, 32), (!tdoVar.i || zBooleanValue) ? ditl.a : ditl.b, new ted(tefVar)), tdoVar.j);
            teaVar.b = 1;
            if (fdpmVar.fO(tegVar, teaVar) == fcylVar) {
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
