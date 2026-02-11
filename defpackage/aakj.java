package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class aakj extends fcyz implements fdat {
    int a;
    final /* synthetic */ aako b;
    private /* synthetic */ Object c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aakj(aako aakoVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = aakoVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((aakj) c((fdpm) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:10:0x003a, code lost:
    
        if (r1.fO(r5, r4) == r0) goto L14;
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
            fdpmVar = (fdpm) this.c;
            final aako aakoVar = this.b;
            fdap fdapVar = new fdap() { // from class: aaki
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                /* JADX WARN: Removed duplicated region for block: B:12:0x002a  */
                @Override // defpackage.fdap
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final Object invoke(Object obj2) {
                    aagw aagwVar = (aagw) obj2;
                    long j = aagwVar.c;
                    boolean z = true;
                    if (j > 0) {
                        long j2 = j + 1209600000;
                        long epochMilli = aakoVar.c.f().toEpochMilli();
                        if (aagwVar.b || j2 >= epochMilli) {
                        }
                    } else if (aagwVar.b) {
                        z = false;
                    }
                    return Boolean.valueOf(z);
                }
            };
            this.c = fdpmVar;
            this.a = 1;
            obj = crrj.a(aakoVar.b, fdapVar, this);
            if (obj != fcylVar) {
            }
            return fcylVar;
        }
        if (i != 1) {
            fctl.b(obj);
            return fctx.a;
        }
        fdpmVar = (fdpm) this.c;
        fctl.b(obj);
        this.c = null;
        this.a = 2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        aakj aakjVar = new aakj(this.b, fcxyVar);
        aakjVar.c = obj;
        return aakjVar;
    }
}
