package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class eug {
    public final hum a = new hum(new euh[16]);

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:16:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0061 -> B:18:0x0063). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(ihu ihuVar, fcxy fcxyVar) throws Throwable {
        euf eufVar;
        final ihu ihuVar2;
        int i;
        Object[] objArr;
        int i2;
        if (fcxyVar instanceof euf) {
            eufVar = (euf) fcxyVar;
            int i3 = eufVar.e;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                eufVar.e = i3 - Integer.MIN_VALUE;
            } else {
                eufVar = new euf(this, fcxyVar);
            }
        }
        Object obj = eufVar.c;
        fcyl fcylVar = fcyl.a;
        int i4 = eufVar.e;
        if (i4 == 0) {
            fctl.b(obj);
            hum humVar = this.a;
            Object[] objArr2 = humVar.a;
            int i5 = humVar.b;
            ihuVar2 = ihuVar;
            i = i5;
            objArr = objArr2;
            i2 = 0;
            if (i2 < i) {
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i = eufVar.b;
            i2 = eufVar.a;
            objArr = eufVar.g;
            ihu ihuVar3 = eufVar.f;
            fctl.b(obj);
            ihuVar2 = ihuVar3;
            i2++;
            if (i2 < i) {
                euh euhVar = (euh) objArr[i2];
                fdae fdaeVar = new fdae() { // from class: eue
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdae
                    public final Object invoke() {
                        return ihuVar2;
                    }
                };
                eufVar.f = ihuVar2;
                eufVar.g = objArr;
                eufVar.a = i2;
                eufVar.b = i;
                eufVar.e = 1;
                if (jqk.a(euhVar, fdaeVar, eufVar) == fcylVar) {
                    return fcylVar;
                }
                i2++;
                if (i2 < i) {
                    return fctx.a;
                }
            }
        }
    }
}
