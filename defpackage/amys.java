package defpackage;

import java.util.Set;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class amys implements amze {
    public static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/api/messaging/message/emergency/DefaultEmergencyMessageTransformer");
    public final fdjx b;
    public final ccwp c;
    public final alza d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public amys(fdjx fdjxVar, ccwp ccwpVar, alza alzaVar) {
        this.b = fdjxVar;
        this.c = ccwpVar;
        this.d = alzaVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r0v6, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.amze
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(ajlt ajltVar, fcxy fcxyVar) throws Throwable {
        amyq amyqVar;
        Object obj;
        final ajlt ajltVar2;
        amty amtyVar;
        if (fcxyVar instanceof amyq) {
            amyqVar = (amyq) fcxyVar;
            int i = amyqVar.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                amyqVar.e = i - Integer.MIN_VALUE;
            } else {
                amyqVar = new amyq(this, fcxyVar);
            }
        }
        Object obj2 = amyqVar.c;
        fcyl fcylVar = fcyl.a;
        int i2 = amyqVar.e;
        if (i2 == 0) {
            fctl.b(obj2);
            amvr amvrVarG = ajltVar.g();
            if (amvrVarG instanceof amty) {
                amty amtyVar2 = (amty) amvrVarG;
                ccwp ccwpVar = this.c;
                amgc amgcVar = (amgc) ajltVar.b();
                amyqVar.a = ajltVar;
                amyqVar.b = amvrVarG;
                amyqVar.f = amtyVar2;
                amyqVar.e = 1;
                Object objA = ccwpVar.a(amgcVar, amyqVar);
                if (objA == fcylVar) {
                    return fcylVar;
                }
                obj = amvrVarG;
                obj2 = objA;
                ajltVar2 = ajltVar;
                amtyVar = amtyVar2;
            }
            return fctx.a;
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        amtyVar = amyqVar.f;
        obj = amyqVar.b;
        Object obj3 = amyqVar.a;
        fctl.b(obj2);
        ajltVar2 = obj3;
        Set set = (Set) obj2;
        set.getClass();
        amtyVar.a = set;
        ((amty) obj).b = new fdap() { // from class: amyp
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdap
            public final Object invoke(Object obj4) {
                String str = (String) obj4;
                str.getClass();
                ajlt ajltVar3 = ajltVar2;
                amys amysVar = this.a;
                auvw.k(amysVar.b, null, null, new amyr(amysVar, str, ajltVar3, null), 3);
                return fctx.a;
            }
        };
        return fctx.a;
    }
}
