package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class ymm implements fdpm {
    final /* synthetic */ fdpm a;
    final /* synthetic */ ymr b;
    final /* synthetic */ ymx c;
    final /* synthetic */ boolean d;
    final /* synthetic */ boolean e;
    final /* synthetic */ boolean f;
    final /* synthetic */ boolean g;
    final /* synthetic */ boolean h;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ymm(fdpm fdpmVar, ymr ymrVar, ymx ymxVar, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        this.a = fdpmVar;
        this.b = ymrVar;
        this.c = ymxVar;
        this.d = z;
        this.e = z2;
        this.f = z3;
        this.g = z4;
        this.h = z5;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        yml ymlVar;
        if (fcxyVar instanceof yml) {
            ymlVar = (yml) fcxyVar;
            int i = ymlVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                ymlVar.b = i - Integer.MIN_VALUE;
            } else {
                ymlVar = new yml(this, fcxyVar);
            }
        }
        Object obj2 = ymlVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = ymlVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar = this.a;
            dkly dklyVarB = this.b.b(this.c, this.d, this.e, this.f, this.g, fcvo.a, (anlb) obj, this.h);
            ymlVar.b = 1;
            if (fdpmVar.fO(dklyVarB, ymlVar) == fcylVar) {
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
