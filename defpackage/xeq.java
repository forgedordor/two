package defpackage;

import com.google.android.apps.messaging.shared.api.messaging.conversation.emergencysos.EmergencySosConversationId;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class xeq extends fcyz implements fdau {
    int a;
    /* synthetic */ Object b;
    final /* synthetic */ xfi c;
    private /* synthetic */ Object d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xeq(fcxy fcxyVar, xfi xfiVar) {
        super(3, fcxyVar);
        this.c = xfiVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdau
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2, Object obj3) {
        xeq xeqVar = new xeq((fcxy) obj3, this.c);
        xeqVar.d = (fdpm) obj;
        xeqVar.b = (Object[]) obj2;
        return xeqVar.b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0198 A[RETURN] */
    /* JADX WARN: Type inference failed for: r2v1, types: [fdpm, java.lang.Object] */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        xef xefVar;
        dpdy dpdyVar;
        boolean zA;
        boolean z;
        djdm djdmVar;
        djic djicVar;
        boolean z2;
        xes xesVar;
        xet xetVar;
        djit djitVar;
        dpdy dpdyVar2;
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        fctl.b(obj);
        if (i == 0) {
            ?? r2 = this.d;
            Object[] objArr = (Object[]) this.b;
            djdk djdkVar = (djdk) objArr[0];
            Object obj2 = objArr[1];
            obj2.getClass();
            dpzj dpzjVar = (dpzj) obj2;
            Object obj3 = objArr[2];
            obj3.getClass();
            djjn djjnVar = (djjn) obj3;
            djaj djajVar = (djaj) objArr[3];
            Object obj4 = objArr[4];
            obj4.getClass();
            ((Boolean) obj4).booleanValue();
            Object obj5 = objArr[5];
            obj5.getClass();
            boolean zBooleanValue = ((Boolean) obj5).booleanValue();
            Object obj6 = objArr[6];
            obj6.getClass();
            cljh cljhVar = (cljh) obj6;
            aoer aoerVar = (aoer) objArr[7];
            Object obj7 = objArr[8];
            obj7.getClass();
            aoff aoffVar = (aoff) obj7;
            Object obj8 = objArr[9];
            obj8.getClass();
            xfi xfiVar = this.c;
            doxc doxcVar = (doxc) obj8;
            boolean zA2 = ((aqhd) xfiVar.j.b()).a();
            if (xfiVar.n.a()) {
                if (dpzjVar instanceof dpzh) {
                    zA = dpxf.a(((dpzh) dpzjVar).b);
                } else {
                    if (dpzjVar instanceof dpzf) {
                        zA = dpxf.a(((dpzf) dpzjVar).a.a);
                    }
                    z = false;
                    dpdyVar = new dpdy(dpzjVar, xfiVar.q, xfiVar, true, zA2, z);
                    djdmVar = null;
                    if (xfiVar.h.a() && (xfiVar.g instanceof EmergencySosConversationId)) {
                        ekrw ekrwVarH = xfi.a.h();
                        ekrwVarH.X(eksq.a, "BugleComposeRow2");
                        ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/inputs/InputsUiAdapterImpl$createUiData$$inlined$combine$1$3", "invokeSuspend", 378, "InputsUiAdapterImpl.kt")).q("ComposeRowInputsUiData set to null for EmergencySosConversationId");
                        dpdyVar2 = dpdyVar;
                    } else {
                        arjw arjwVar = xfiVar.o;
                        djicVar = new djic(arjwVar.a() || (arjwVar.a() && !doxcVar.a.isEmpty()));
                        z2 = !((Boolean) ((cczi) crbf.ak.get()).e()).booleanValue() && zBooleanValue;
                        xesVar = new xes(xfiVar);
                        if (aoerVar != null || aoerVar.v()) {
                            xetVar = null;
                            Object objE = aonl.j.e();
                            objE.getClass();
                            int iIntValue = ((Number) objE).intValue();
                            djitVar = iIntValue != 0 ? iIntValue != 1 ? iIntValue != 2 ? null : djit.VOICE_BUTTON_BACKGROUND_TERTIARY_CONTAINER : djit.VOICE_BUTTON_BACKGROUND_PRIMARY : djit.VOICE_BUTTON_BACKGROUND_DEFAULT;
                            if (djitVar == null) {
                                djitVar = djit.VOICE_BUTTON_BACKGROUND_DEFAULT;
                            }
                            boolean z3 = z2;
                            dpdyVar2 = dpdyVar;
                            djdmVar = new djdm(djdkVar, djjnVar, djajVar, djicVar, z3, xetVar, new djdl(djitVar, true), xesVar, 16);
                        } else {
                            if (((aqtu) xfiVar.k.b()).a() ? aoffVar.a() : cljhVar.b()) {
                                xetVar = new xet(xfiVar);
                            }
                            Object objE2 = aonl.j.e();
                            objE2.getClass();
                            int iIntValue2 = ((Number) objE2).intValue();
                            if (iIntValue2 != 0) {
                            }
                            if (djitVar == null) {
                            }
                            boolean z32 = z2;
                            dpdyVar2 = dpdyVar;
                            djdmVar = new djdm(djdkVar, djjnVar, djajVar, djicVar, z32, xetVar, new djdl(djitVar, true), xesVar, 16);
                        }
                    }
                    xefVar = new xef(dpdyVar2, djdmVar);
                    this.a = 1;
                    if (r2.fO(xefVar, this) == fcylVar) {
                        return fcylVar;
                    }
                }
                z = zA;
                dpdyVar = new dpdy(dpzjVar, xfiVar.q, xfiVar, true, zA2, z);
                djdmVar = null;
                if (xfiVar.h.a()) {
                    arjw arjwVar2 = xfiVar.o;
                    if (arjwVar2.a()) {
                        djicVar = new djic(arjwVar2.a() || (arjwVar2.a() && !doxcVar.a.isEmpty()));
                        if (((Boolean) ((cczi) crbf.ak.get()).e()).booleanValue()) {
                            xesVar = new xes(xfiVar);
                            if (aoerVar != null) {
                                xetVar = null;
                                Object objE22 = aonl.j.e();
                                objE22.getClass();
                                int iIntValue22 = ((Number) objE22).intValue();
                                if (iIntValue22 != 0) {
                                }
                                if (djitVar == null) {
                                }
                                boolean z322 = z2;
                                dpdyVar2 = dpdyVar;
                                djdmVar = new djdm(djdkVar, djjnVar, djajVar, djicVar, z322, xetVar, new djdl(djitVar, true), xesVar, 16);
                                xefVar = new xef(dpdyVar2, djdmVar);
                                this.a = 1;
                                if (r2.fO(xefVar, this) == fcylVar) {
                                }
                            }
                        }
                    }
                }
            } else {
                z = false;
                dpdyVar = new dpdy(dpzjVar, xfiVar.q, xfiVar, true, zA2, z);
                djdmVar = null;
                if (xfiVar.h.a()) {
                }
            }
        }
        return fctx.a;
    }
}
