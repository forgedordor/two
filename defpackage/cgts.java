package defpackage;

import j$.util.DesugarCollections;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class cgts implements fdpm {
    final /* synthetic */ fdpm a;
    final /* synthetic */ efwo b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cgts(fdpm fdpmVar, efwo efwoVar) {
        this.a = fdpmVar;
        this.b = efwoVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        cgtr cgtrVar;
        if (fcxyVar instanceof cgtr) {
            cgtrVar = (cgtr) fcxyVar;
            int i = cgtrVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                cgtrVar.b = i - Integer.MIN_VALUE;
            } else {
                cgtrVar = new cgtr(this, fcxyVar);
            }
        }
        Object obj2 = cgtrVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = cgtrVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar = this.a;
            Boolean bool = (Boolean) DesugarCollections.unmodifiableMap(((cgtd) obj).c).get(new Integer(this.b.a()));
            Boolean boolValueOf = Boolean.valueOf(bool != null ? bool.booleanValue() : false);
            cgtrVar.b = 1;
            if (fdpmVar.fO(boolValueOf, cgtrVar) == fcylVar) {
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
