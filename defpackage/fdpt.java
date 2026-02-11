package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class fdpt implements fdpl {
    final /* synthetic */ Object[] a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fdpt(Object[] objArr) {
        this.a = objArr;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r2v4, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x004e -> B:19:0x0051). Please report as a decompilation issue!!! */
    @Override // defpackage.fdpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(fdpm fdpmVar, fcxy fcxyVar) throws Throwable {
        fdps fdpsVar;
        fdpm fdpmVar2;
        int i;
        if (fcxyVar instanceof fdps) {
            fdpsVar = (fdps) fcxyVar;
            int i2 = fdpsVar.b;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                fdpsVar.b = i2 - Integer.MIN_VALUE;
            } else {
                fdpsVar = new fdps(this, fcxyVar);
            }
        }
        Object obj = fdpsVar.a;
        fcyl fcylVar = fcyl.a;
        int i3 = fdpsVar.b;
        if (i3 == 0) {
            fctl.b(obj);
            fdpmVar2 = fdpmVar;
            i = 0;
            if (i < 0) {
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i4 = fdpsVar.f;
            i = fdpsVar.e;
            Object obj2 = fdpsVar.d;
            fctl.b(obj);
            fdpmVar2 = obj2;
            i++;
            if (i < 0) {
                Object obj3 = this.a[i];
                fdpsVar.d = fdpmVar2;
                fdpsVar.e = i;
                fdpsVar.f = 0;
                fdpsVar.b = 1;
                if (fdpmVar2.fO(obj3, fdpsVar) == fcylVar) {
                    return fcylVar;
                }
                i++;
                if (i < 0) {
                    return fctx.a;
                }
            }
        }
    }
}
