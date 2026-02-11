package defpackage;

import com.google.android.apps.messaging.multishare.chip.ChipData;
import com.google.android.apps.messaging.multishare.chip.ChipId;

/* compiled from: PG */
/* loaded from: classes2.dex */
final class afrg implements fdpm {
    final /* synthetic */ afri a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public afrg(afri afriVar) {
        this.a = afriVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Method merged with bridge method: fO(Ljava/lang/Object;Lfcxy;)Ljava/lang/Object; */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r9v14 */
    /* JADX WARN: Type inference failed for: r9v7 */
    /* JADX WARN: Type inference failed for: r9v9, types: [afmy] */
    @Override // defpackage.fdpm
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(afmy afmyVar, fcxy fcxyVar) throws Throwable {
        afrf afrfVar;
        Object obj;
        Object obj2;
        ?? r9;
        if (fcxyVar instanceof afrf) {
            afrfVar = (afrf) fcxyVar;
            int i = afrfVar.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                afrfVar.e = i - Integer.MIN_VALUE;
            } else {
                afrfVar = new afrf(this, fcxyVar);
            }
        }
        Object objF = afrfVar.c;
        fcyl fcylVar = fcyl.a;
        int i2 = afrfVar.e;
        if (i2 == 0) {
            fctl.b(objF);
            if (afmyVar.a() != null) {
                ChipData chipDataA = afmyVar.a();
                chipDataA.getClass();
                ChipId chipId = chipDataA.a;
                if (chipId instanceof ChipId.Identity) {
                    afri afriVar = this.a;
                    eiju eijuVarS = afriVar.a.h(((ChipId.Identity) chipId).a).s();
                    afrfVar.a = afmyVar;
                    afrfVar.b = chipId;
                    afrfVar.e = 1;
                    Object objC = fdxs.c(eijuVarS, afrfVar);
                    if (objC != fcylVar) {
                        obj = afmyVar;
                        obj2 = chipId;
                        objF = objC;
                    }
                    return fcylVar;
                }
            }
            return fctx.a;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Object obj3 = afrfVar.a;
            fctl.b(objF);
            r9 = obj3;
            afri afriVar2 = this.a;
            ChipData chipDataA2 = r9.a();
            chipDataA2.getClass();
            afriVar2.b.c(chipDataA2);
            return fctx.a;
        }
        obj2 = afrfVar.b;
        obj = afrfVar.a;
        fctl.b(objF);
        if (objF == anvg.b) {
            afri afriVar3 = this.a;
            agec agecVar = new agec(null, fcva.b(((ChipId.Identity) obj2).a), 1);
            afrfVar.a = obj;
            afrfVar.b = null;
            afrfVar.e = 2;
            objF = afriVar3.c.f(agecVar, afrfVar);
            if (objF != fcylVar) {
                r9 = obj;
                afri afriVar22 = this.a;
                ChipData chipDataA22 = r9.a();
                chipDataA22.getClass();
                afriVar22.b.c(chipDataA22);
            }
            return fcylVar;
        }
        return fctx.a;
    }
}
