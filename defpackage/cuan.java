package defpackage;

import androidx.car.app.hardware.info.EnergyProfile;
import com.google.android.apps.messaging.startchat.chip.ChipData;
import j$.util.Optional;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class cuan extends fcyz implements fdat {
    int a;
    final /* synthetic */ String b;
    final /* synthetic */ cuap c;
    Object d;
    final /* synthetic */ cudx e;
    private /* synthetic */ Object f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cuan(fcxy fcxyVar, cudx cudxVar, String str, cuap cuapVar) {
        super(2, fcxyVar);
        this.e = cudxVar;
        this.b = str;
        this.c = cuapVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((cuan) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r2v40, resolved type: java.lang.Object */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0145, code lost:
    
        if (r2 != r1) goto L41;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:52:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0219  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x023d A[RETURN] */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        ekgb ekgbVarA;
        Object objC;
        ekgb ekgbVarA2;
        ekgb ekgbVar;
        String str;
        Object objC2;
        ekgb ekgbVar2;
        ekgb ekgbVar3;
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        if (i == 0) {
            fctl.b(obj);
            cudx cudxVar = this.e;
            List list = cudxVar.a;
            if (!list.isEmpty()) {
                Iterator it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    if (((ChipData) it.next()).e) {
                        if (cudxVar.e.isEmpty()) {
                            ekrw ekrwVarE = cuap.a.e();
                            ekrwVarE.X(eksq.a, "BugleContacts");
                            ((ekrd) ekrwVarE.h("com/google/android/apps/messaging/startchat/suggestion/GroupSuggestionsAdapterImpl$getGroupChatInSearch$$inlined$withLegacyPropagatingContext$1", "invokeSuspend", 97, "GroupSuggestionsAdapterImpl.kt")).q("No new contact selected in Add people screen, return empty group chat suggestion.");
                            return fcvo.a;
                        }
                    }
                }
            }
            if (list.isEmpty() && this.b.length() < 2) {
                ekrw ekrwVarE2 = cuap.a.e();
                ekrwVarE2.X(eksq.a, "BugleContacts");
                ((ekrd) ekrwVarE2.h("com/google/android/apps/messaging/startchat/suggestion/GroupSuggestionsAdapterImpl$getGroupChatInSearch$$inlined$withLegacyPropagatingContext$1", "invokeSuspend", EnergyProfile.EVCONNECTOR_TYPE_OTHER, "GroupSuggestionsAdapterImpl.kt")).q("No query or selected participant, return empty group chat suggestion.");
                return fcvo.a;
            }
            cuap cuapVar = this.c;
            ctuu ctuuVar = (ctuu) cuapVar.g.b();
            ufx ufxVar = ctuuVar.b;
            final int i2 = ctuuVar.f;
            ufxVar.b(new fdap() { // from class: uft
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdap
                public final Object invoke(Object obj2) {
                    ennk ennkVar = (ennk) obj2;
                    ennkVar.getClass();
                    emth emthVar = (emth) emti.a.createBuilder();
                    emthVar.copyOnWrite();
                    emti emtiVar = (emti) emthVar.instance;
                    emtiVar.c = i2 - 1;
                    emtiVar.b |= 1;
                    emtj emtjVar = (emtj) emtk.a.createBuilder();
                    emtjVar.copyOnWrite();
                    emtk emtkVar = (emtk) emtjVar.instance;
                    emtkVar.c = 11;
                    emtkVar.b |= 1;
                    emthVar.copyOnWrite();
                    emti emtiVar2 = (emti) emthVar.instance;
                    emtk emtkVar2 = (emtk) emtjVar.build();
                    emtkVar2.getClass();
                    evtg evtgVar = emtiVar2.d;
                    if (!evtgVar.c()) {
                        emtiVar2.d = evsn.mutableCopy(evtgVar);
                    }
                    emtiVar2.d.add(emtkVar2);
                    evsn evsnVarBuild = emthVar.build();
                    evsnVarBuild.getClass();
                    emsz emszVar = ennkVar.a;
                    emszVar.copyOnWrite();
                    emta emtaVar = (emta) emszVar.instance;
                    emta emtaVar2 = emta.a;
                    emtaVar.c = (emti) evsnVarBuild;
                    emtaVar.b = 1;
                    return fctx.a;
                }
            });
            fcsu fcsuVar = cuapVar.f;
            ((dzuc) fcsuVar.b()).e(cqjd.j);
            ((dzuc) fcsuVar.b()).e(cqjd.k);
            ArrayList arrayList = new ArrayList(fcva.p(list, 10));
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                arrayList.add(((ChipData) it2.next()).a);
            }
            ArrayList arrayList2 = new ArrayList(fcva.p(arrayList, 10));
            Iterator it3 = arrayList.iterator();
            while (it3.hasNext()) {
                arrayList2.add(cuapVar.d.h((alqm) it3.next()));
            }
            ekgbVarA = ekfv.a(arrayList2);
            ajoz ajozVarB = ((ajoy) cuapVar.e.b()).b();
            String str2 = this.b;
            if (str2.length() == 0) {
                int i3 = ekgb.d;
                ekgbVarA2 = ekoe.a;
                ekgb ekgbVar4 = ekgbVarA2;
                ekgbVar = ekgbVarA;
                cuap cuapVar2 = this.c;
                ekgbVar4.getClass();
                str = this.b;
                if (str.length() == 0) {
                    str = null;
                }
                eiju eijuVarH = cuapVar2.c.h(new akzk(ekgbVar, ekgbVar4, Optional.ofNullable(str), 2, true, null, false, true, 96));
                eijuVarH.getClass();
                this.f = ekgbVar4;
                this.d = ekgbVar;
                this.a = 2;
                objC2 = fdxs.c(eijuVarH, this);
                if (objC2 != fcylVar) {
                    ekgbVar2 = ekgbVar4;
                    ekgbVar3 = (ekgb) objC2;
                    ekrw ekrwVarE3 = cuap.a.e();
                    ekrwVarE3.X(eksq.a, "BugleContacts");
                    ((ekrd) ekrwVarE3.h("com/google/android/apps/messaging/startchat/suggestion/GroupSuggestionsAdapterImpl$getGroupChatInSearch$$inlined$withLegacyPropagatingContext$1", "invokeSuspend", 144, "GroupSuggestionsAdapterImpl.kt")).J("Finish loading group suggestions in start chat search: Query: %s, Selected participants count: %s , Optional participants count: %s, Group suggestions count: %s", this.b, new Integer(ekgbVar.size()), new Integer(ekgbVar2.size()), new Integer(ekgbVar3.size()));
                    if (ekgbVar3.isEmpty()) {
                    }
                    cuap cuapVar3 = this.c;
                    ekgbVar3.getClass();
                    this.f = null;
                    this.d = null;
                    this.a = 3;
                    Object objB = cuapVar3.b(ekgbVar3, this);
                    if (objB != fcylVar) {
                    }
                }
            }
            eiju eijuVarB = ajozVarB.b(str2);
            eijuVarB.getClass();
            this.f = ekgbVarA;
            this.a = 1;
            objC = fdxs.c(eijuVarB, this);
        } else {
            if (i != 1) {
                if (i != 2) {
                    fctl.b(obj);
                    return obj;
                }
                Object obj2 = this.d;
                ekgbVar2 = (ekgb) this.f;
                fctl.b(obj);
                ekgbVar = obj2;
                objC2 = obj;
                ekgbVar3 = (ekgb) objC2;
                ekrw ekrwVarE32 = cuap.a.e();
                ekrwVarE32.X(eksq.a, "BugleContacts");
                ((ekrd) ekrwVarE32.h("com/google/android/apps/messaging/startchat/suggestion/GroupSuggestionsAdapterImpl$getGroupChatInSearch$$inlined$withLegacyPropagatingContext$1", "invokeSuspend", 144, "GroupSuggestionsAdapterImpl.kt")).J("Finish loading group suggestions in start chat search: Query: %s, Selected participants count: %s , Optional participants count: %s, Group suggestions count: %s", this.b, new Integer(ekgbVar.size()), new Integer(ekgbVar2.size()), new Integer(ekgbVar3.size()));
                if (ekgbVar3.isEmpty()) {
                    ((dzuc) this.c.f.b()).g(cqjd.j, null, null, dzua.CANCEL);
                }
                cuap cuapVar32 = this.c;
                ekgbVar3.getClass();
                this.f = null;
                this.d = null;
                this.a = 3;
                Object objB2 = cuapVar32.b(ekgbVar3, this);
                return objB2 != fcylVar ? fcylVar : objB2;
            }
            ekgb ekgbVar5 = (ekgb) this.f;
            fctl.b(obj);
            ekgbVarA = ekgbVar5;
            objC = obj;
        }
        objC.getClass();
        Iterable iterable = (Iterable) objC;
        ArrayList arrayList3 = new ArrayList(fcva.p(iterable, 10));
        Iterator it4 = iterable.iterator();
        while (it4.hasNext()) {
            arrayList3.add(((ajpq) it4.next()).b());
        }
        ArrayList arrayList4 = new ArrayList(fcva.p(arrayList3, 10));
        Iterator it5 = arrayList3.iterator();
        while (it5.hasNext()) {
            arrayList4.add(this.c.d.h((alqm) it5.next()));
        }
        ekgbVarA2 = ekfv.a(arrayList4);
        ekgb ekgbVar42 = ekgbVarA2;
        ekgbVar = ekgbVarA;
        cuap cuapVar22 = this.c;
        ekgbVar42.getClass();
        str = this.b;
        if (str.length() == 0) {
        }
        eiju eijuVarH2 = cuapVar22.c.h(new akzk(ekgbVar, ekgbVar42, Optional.ofNullable(str), 2, true, null, false, true, 96));
        eijuVarH2.getClass();
        this.f = ekgbVar42;
        this.d = ekgbVar;
        this.a = 2;
        objC2 = fdxs.c(eijuVarH2, this);
        if (objC2 != fcylVar) {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        cuan cuanVar = new cuan(fcxyVar, this.e, this.b, this.c);
        cuanVar.f = obj;
        return cuanVar;
    }
}
