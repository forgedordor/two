package defpackage;

import java.util.List;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dmbn extends owd {
    private final dmbc a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dmbn(dmbc dmbcVar) {
        this.a = dmbcVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.owd
    public final /* bridge */ /* synthetic */ Object b(owe oweVar) {
        Integer num;
        Integer num2;
        Integer num3 = oweVar.b;
        if (num3 != null) {
            int iIntValue = num3.intValue();
            owb owbVarA = oweVar.a(iIntValue);
            if (owbVarA != null && (num2 = (Integer) owbVarA.c) != null) {
                return Integer.valueOf(num2.intValue() + 1);
            }
            owb owbVarA2 = oweVar.a(iIntValue);
            if (owbVarA2 != null && (num = (Integer) owbVarA2.d) != null) {
                return Integer.valueOf(num.intValue() - 1);
            }
        }
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.owd
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(ovx ovxVar, fcxy fcxyVar) throws Throwable {
        dmbm dmbmVar;
        int iIntValue;
        if (fcxyVar instanceof dmbm) {
            dmbmVar = (dmbm) fcxyVar;
            int i = dmbmVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                dmbmVar.d = i - Integer.MIN_VALUE;
            } else {
                dmbmVar = new dmbm(this, fcxyVar);
            }
        }
        Object objA = dmbmVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = dmbmVar.d;
        Integer num = null;
        try {
            if (i2 == 0) {
                fctl.b(objA);
                Integer num2 = (Integer) ovxVar.a();
                iIntValue = num2 != null ? num2.intValue() : 0;
                dmbc dmbcVar = this.a;
                dmbmVar.a = iIntValue;
                dmbmVar.d = 1;
                objA = fdin.a(((dmbi) dmbcVar).b.hE(), new dmbh((dmbi) dmbcVar, iIntValue * 20, null), dmbmVar);
                if (objA == fcylVar) {
                    return fcylVar;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                iIntValue = dmbmVar.a;
                fctl.b(objA);
            }
            dmbb dmbbVar = (dmbb) objA;
            List list = dmbbVar.a;
            Integer num3 = new Integer(iIntValue - 1);
            num3.intValue();
            if (iIntValue == 0) {
                num3 = null;
            }
            Integer num4 = new Integer(iIntValue + 1);
            num4.intValue();
            if (list.size() + dmbbVar.b.size() >= 20) {
                num = num4;
            }
            return new owb(list, num3, num);
        } catch (Exception e) {
            return new ovy(e);
        }
    }
}
