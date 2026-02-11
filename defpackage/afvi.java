package defpackage;

import j$.util.Optional;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class afvi extends fcyz implements fdat {
    int a;
    final /* synthetic */ String b;
    final /* synthetic */ afvn c;
    private /* synthetic */ Object d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public afvi(fcxy fcxyVar, String str, afvn afvnVar) {
        super(2, fcxyVar);
        this.b = str;
        this.c = afvnVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((afvi) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x017e A[RETURN] */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        Object objC;
        ekgb ekgbVarA;
        Object objC2;
        ekgb ekgbVar;
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        if (i == 0) {
            fctl.b(obj);
            String str = this.b;
            if (str.length() < 2) {
                ekrw ekrwVarE = afvn.a.e();
                ekrwVarE.X(eksq.a, "BugleMultiShare");
                ((ekrd) ekrwVarE.h("com/google/android/apps/messaging/multishare/suggestion/GroupSuggestionsAdapterImpl$getGroupChatInMultiShare$$inlined$withLegacyPropagatingContext$1", "invokeSuspend", 82, "GroupSuggestionsAdapterImpl.kt")).q("No query or query is too short, return empty group chat suggestion.");
                return fcvo.a;
            }
            afvn afvnVar = this.c;
            ((afxx) afvnVar.h.b()).c(15, afvnVar.j);
            fcsu fcsuVar = afvnVar.i;
            ((dzuc) fcsuVar.b()).e(afxy.h);
            ((dzuc) fcsuVar.b()).e(afxy.i);
            eiju eijuVarB = ((ajoy) afvnVar.g.b()).b().b(str);
            eijuVarB.getClass();
            this.a = 1;
            objC = fdxs.c(eijuVarB, this);
            if (objC != fcylVar) {
            }
        }
        if (i != 1) {
            if (i != 2) {
                fctl.b(obj);
                return obj;
            }
            ekgb ekgbVar2 = (ekgb) this.d;
            fctl.b(obj);
            ekgbVarA = ekgbVar2;
            objC2 = obj;
            ekgbVar = (ekgb) objC2;
            ekrw ekrwVarE2 = afvn.a.e();
            ekrwVarE2.X(eksq.a, "BugleMultiShare");
            ((ekrd) ekrwVarE2.h("com/google/android/apps/messaging/multishare/suggestion/GroupSuggestionsAdapterImpl$getGroupChatInMultiShare$$inlined$withLegacyPropagatingContext$1", "invokeSuspend", 117, "GroupSuggestionsAdapterImpl.kt")).I("Finish loading group suggestions in multishare search: Query: %s, Optional participants count: %s, Group suggestions count: %s", this.b, new Integer(ekgbVarA.size()), new Integer(ekgbVar.size()));
            if (ekgbVar.isEmpty()) {
                fcsu fcsuVar2 = this.c.i;
                dzuc dzucVar = (dzuc) fcsuVar2.b();
                dzfh dzfhVar = afxy.h;
                dzua dzuaVar = dzua.CANCEL;
                dzucVar.g(dzfhVar, null, null, dzuaVar);
                ((dzuc) fcsuVar2.b()).g(afxy.i, null, null, dzuaVar);
            }
            afvn afvnVar2 = this.c;
            ekgbVar.getClass();
            this.d = null;
            this.a = 3;
            Object objB = afvnVar2.b(ekgbVar, this);
            return objB != fcylVar ? fcylVar : objB;
        }
        fctl.b(obj);
        objC = obj;
        objC.getClass();
        Iterable iterable = (Iterable) objC;
        ArrayList arrayList = new ArrayList(fcva.p(iterable, 10));
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            arrayList.add(((ajpq) it.next()).b());
        }
        ArrayList arrayList2 = new ArrayList(fcva.p(arrayList, 10));
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            arrayList2.add(this.c.c.h((alqm) it2.next()));
        }
        ekgbVarA = ekfv.a(arrayList2);
        afvn afvnVar3 = this.c;
        int i2 = ekgb.d;
        ekgb ekgbVar3 = ekoe.a;
        ekgbVar3.getClass();
        eiju eijuVarH = afvnVar3.d.h(new akzk(ekgbVar3, ekgbVarA, Optional.of(this.b), 2, true, null, false, true, 96));
        eijuVarH.getClass();
        this.d = ekgbVarA;
        this.a = 2;
        objC2 = fdxs.c(eijuVarH, this);
        if (objC2 != fcylVar) {
            ekgbVar = (ekgb) objC2;
            ekrw ekrwVarE22 = afvn.a.e();
            ekrwVarE22.X(eksq.a, "BugleMultiShare");
            ((ekrd) ekrwVarE22.h("com/google/android/apps/messaging/multishare/suggestion/GroupSuggestionsAdapterImpl$getGroupChatInMultiShare$$inlined$withLegacyPropagatingContext$1", "invokeSuspend", 117, "GroupSuggestionsAdapterImpl.kt")).I("Finish loading group suggestions in multishare search: Query: %s, Optional participants count: %s, Group suggestions count: %s", this.b, new Integer(ekgbVarA.size()), new Integer(ekgbVar.size()));
            if (ekgbVar.isEmpty()) {
            }
            afvn afvnVar22 = this.c;
            ekgbVar.getClass();
            this.d = null;
            this.a = 3;
            Object objB2 = afvnVar22.b(ekgbVar, this);
            if (objB2 != fcylVar) {
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        afvi afviVar = new afvi(fcxyVar, this.b, this.c);
        afviVar.d = obj;
        return afviVar;
    }
}
