package defpackage;

import j$.util.Optional;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class cmii implements fdpm {
    final /* synthetic */ fdpm a;
    final /* synthetic */ cmio b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cmii(fdpm fdpmVar, cmio cmioVar) {
        this.a = fdpmVar;
        this.b = cmioVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r8v14, resolved type: java.lang.Object */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0076, code lost:
    
        if (r9.fO(r8, r0) != r1) goto L30;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        cmih cmihVar;
        fdpm fdpmVar;
        evuh evuhVar;
        fdpm fdpmVar2;
        if (fcxyVar instanceof cmih) {
            cmihVar = (cmih) fcxyVar;
            int i = cmihVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                cmihVar.b = i - Integer.MIN_VALUE;
            } else {
                cmihVar = new cmih(this, fcxyVar);
            }
        }
        Object obj2 = cmihVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = cmihVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpmVar = this.a;
            evuhVar = (evuh) obj;
            cmio cmioVar = this.b;
            if (cmioVar.x()) {
                eiju eijuVarO = cmioVar.o(evuhVar != null ? Optional.of(evuhVar) : Optional.empty());
                cmihVar.c = fdpmVar;
                cmihVar.b = 1;
                Object objC = fdxs.c(eijuVarO, cmihVar);
                if (objC != fcylVar) {
                    obj2 = objC;
                    fdpmVar2 = fdpmVar;
                }
                return fcylVar;
            }
            if (evuhVar == null) {
                evuhVar = cmioVar.g;
            }
            cmihVar.c = null;
            cmihVar.b = 2;
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fctl.b(obj2);
                return fctx.a;
            }
            Object obj3 = cmihVar.c;
            fctl.b(obj2);
            fdpmVar2 = obj3;
        }
        evuh evuhVar2 = (evuh) obj2;
        fdpmVar = fdpmVar2;
        evuhVar = evuhVar2;
        cmihVar.c = null;
        cmihVar.b = 2;
    }
}
