package defpackage;

import java.util.List;

/* compiled from: PG */
/* loaded from: classes2.dex */
final class xnf extends fcyz implements fdaw {
    int a;
    int b;
    /* synthetic */ boolean c;
    /* synthetic */ Object d;
    /* synthetic */ Object e;
    /* synthetic */ Object f;
    final /* synthetic */ xnn g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xnf(xnn xnnVar, fcxy fcxyVar) {
        super(5, fcxyVar);
        this.g = xnnVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdaw
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        xnf xnfVar = new xnf(this.g, (fcxy) obj5);
        xnfVar.c = zBooleanValue;
        xnfVar.d = (ekgb) obj2;
        xnfVar.e = (aoer) obj3;
        xnfVar.f = (vvw) obj4;
        return xnfVar.b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x011a  */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        Object obj2;
        Object obj3;
        int iIndexOf;
        Object obj4;
        Object obj5;
        int i;
        fcyl fcylVar = fcyl.a;
        int i2 = this.b;
        if (i2 == 0) {
            fctl.b(obj);
            boolean z = this.c;
            obj2 = this.d;
            obj3 = this.e;
            Object obj6 = this.f;
            if (!z) {
                ekrw ekrwVarF = xnn.a.f();
                ekrwVarF.X(eksq.a, "BugleComposeRow2");
                ((ekrd) ekrwVarF.h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/sim/SimSelectorUiAdapterImpl$createUiData$1", "invokeSuspend", 98, "SimSelectorUiAdapterImpl.kt")).q("Not showing SIM selector");
                return xnn.b;
            }
            ekgb ekgbVar = (ekgb) obj2;
            if (ekgbVar.isEmpty()) {
                ekrw ekrwVarJ = xnn.a.j();
                ekrwVarJ.X(eksq.a, "BugleComposeRow2");
                ((ekrd) ekrwVarJ.h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/sim/SimSelectorUiAdapterImpl$createUiData$1", "invokeSuspend", 103, "SimSelectorUiAdapterImpl.kt")).q("No active self identities, hiding SIM picker");
                return xnn.b;
            }
            if (obj3 == null) {
                ekrw ekrwVarJ2 = xnn.a.j();
                ekrwVarJ2.X(eksq.a, "BugleComposeRow2");
                ((ekrd) ekrwVarJ2.h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/sim/SimSelectorUiAdapterImpl$createUiData$1", "invokeSuspend", 108, "SimSelectorUiAdapterImpl.kt")).q("No active self identity selected, hiding SIM picker");
                return xnn.b;
            }
            if ((obj6 != null ? ((vvw) obj6).f : null) != null) {
                ekrw ekrwVarJ3 = xnn.a.j();
                ekrwVarJ3.X(eksq.a, "BugleComposeRow2");
                ((ekrd) ekrwVarJ3.h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/sim/SimSelectorUiAdapterImpl$createUiData$1", "invokeSuspend", 113, "SimSelectorUiAdapterImpl.kt")).q("Draft is in edit message mode, hiding SIM picker");
                return xnn.b;
            }
            int iIndexOf2 = ekgbVar.indexOf(obj3);
            if (iIndexOf2 < 0) {
                fcyh fcyhVarA = eicg.a(this.g.d);
                xnd xndVar = new xnd(null, ekgbVar);
                this.d = obj2;
                this.e = obj3;
                this.b = 1;
                obj = fdin.a(fcyhVarA, xndVar, this);
                if (obj != fcylVar) {
                    obj4 = obj2;
                    obj5 = obj3;
                }
                return fcylVar;
            }
            iIndexOf = iIndexOf2;
            if (iIndexOf >= 0) {
                throw new IllegalStateException(a.j(obj2, obj3, "Selected self identity not found in the active self identities list. selected: ", ", active: ", "."));
            }
            xnn xnnVar = this.g;
            fcyh fcyhVarA2 = eicg.a(xnnVar.d);
            xne xneVar = new xne(null, (ekgb) obj2, xnnVar);
            this.d = obj2;
            this.e = null;
            this.a = iIndexOf;
            this.b = 2;
            Object objA = fdin.a(fcyhVarA2, xneVar, this);
            if (objA != fcylVar) {
                i = iIndexOf;
                obj = objA;
                final xnn xnnVar2 = this.g;
                final List list = (List) obj;
                final ekgb ekgbVar2 = (ekgb) obj2;
                return new djfn(list, new Integer(i), new fdap() { // from class: xnc
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdap
                    public final Object invoke(Object obj7) {
                        int iIndexOf3 = list.indexOf((djex) obj7);
                        if (iIndexOf3 < 0) {
                            throw new IllegalStateException("Could not find self identity for ui SIM");
                        }
                        ekgb ekgbVar3 = ekgbVar2;
                        xnn xnnVar3 = xnnVar2;
                        aoer aoerVar = (aoer) ekgbVar3.get(iIndexOf3);
                        aoerVar.getClass();
                        xnnVar3.b(aoerVar);
                        return fctx.a;
                    }
                });
            }
            return fcylVar;
        }
        if (i2 != 1) {
            i = this.a;
            obj2 = this.d;
            fctl.b(obj);
            final xnn xnnVar22 = this.g;
            final List list2 = (List) obj;
            final ekgb ekgbVar22 = (ekgb) obj2;
            return new djfn(list2, new Integer(i), new fdap() { // from class: xnc
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdap
                public final Object invoke(Object obj7) {
                    int iIndexOf3 = list2.indexOf((djex) obj7);
                    if (iIndexOf3 < 0) {
                        throw new IllegalStateException("Could not find self identity for ui SIM");
                    }
                    ekgb ekgbVar3 = ekgbVar22;
                    xnn xnnVar3 = xnnVar22;
                    aoer aoerVar = (aoer) ekgbVar3.get(iIndexOf3);
                    aoerVar.getClass();
                    xnnVar3.b(aoerVar);
                    return fctx.a;
                }
            });
        }
        obj5 = this.e;
        obj4 = this.d;
        fctl.b(obj);
        iIndexOf = ((ekgb) obj4).indexOf((aoer) obj);
        obj3 = obj5;
        obj2 = obj4;
        if (iIndexOf >= 0) {
        }
    }
}
