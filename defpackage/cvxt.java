package defpackage;

import android.content.Context;
import android.text.TextUtils;
import com.google.android.apps.messaging.shared.api.messaging.Conversation;
import com.google.android.apps.messaging.shared.api.messaging.recipient.ResolvedRecipient;
import com.google.android.apps.messaging.shared.datamodel.etouffee.info.DetailsPageE2eeInfoRequest;
import com.google.android.apps.messaging.shared.datamodel.etouffee.info.E2eeInfo;
import j$.util.Optional;
import j$.util.function.Function$CC;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;

/* compiled from: PG */
/* loaded from: classes3.dex */
final class cvxt extends fcyz implements fdaw {
    int a;
    /* synthetic */ Object b;
    /* synthetic */ Object c;
    /* synthetic */ Object d;
    /* synthetic */ Object e;
    final /* synthetic */ cvxv f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cvxt(cvxv cvxvVar, fcxy fcxyVar) {
        super(5, fcxyVar);
        this.f = cvxvVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdaw
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        cvxt cvxtVar = new cvxt(this.f, (fcxy) obj5);
        cvxtVar.b = (ajlk) obj;
        cvxtVar.c = (ajlh) obj2;
        cvxtVar.d = (aoer) obj3;
        cvxtVar.e = (ekgb) obj4;
        return cvxtVar.b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:84:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11, types: [ajlh] */
    /* JADX WARN: Type inference failed for: r1v31 */
    /* JADX WARN: Type inference failed for: r2v1, types: [ajlk, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v17, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v0, types: [aoer, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v0, types: [java.lang.Iterable, java.lang.Object] */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        int i;
        Integer num;
        bwur bwurVar;
        Object objC;
        ?? r1;
        ajts ajtsVar;
        List listB;
        cvxp cvxzVar;
        fcyl fcylVar = fcyl.a;
        if (this.a != 0) {
            Object obj2 = this.c;
            ?? r2 = this.b;
            fctl.b(obj);
            objC = obj;
            i = 0;
            r1 = obj2;
            ajtsVar = r2;
        } else {
            fctl.b(obj);
            ?? r22 = this.b;
            Object obj3 = this.c;
            ?? r8 = this.d;
            ?? r9 = this.e;
            if (!(r22 instanceof ajts)) {
                ekrw ekrwVarJ = cvxv.a.j();
                ekrwVarJ.X(eksq.a, "BugleCdp");
                ((ekrd) ekrwVarJ.h("com/google/android/apps/messaging/ui/conversation/details/encryption/e2eestatus/E2eeStatusUiAdapterImpl$createUiData$1", "invokeSuspend", 86, "E2eeStatusUiAdapterImpl.kt")).q("E2eeStatus is displayed only for Bugle conversations");
                throw new IllegalStateException("kotlin.Unit");
            }
            cvxv cvxvVar = this.f;
            ajts ajtsVar2 = (ajts) r22;
            i = 0;
            if (ajtsVar2.c() != ajlj.GROUP ? !(ajtsVar2.y() || ((num = (Integer) cvxvVar.d.b()) != null && num.intValue() == 1)) : !(((bvur) cvxvVar.i.b()).h() && ajtsVar2.A() == 2)) {
                ekrw ekrwVarH = cvxv.a.h();
                ekrwVarH.X(eksq.a, "BugleCdp");
                ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/ui/conversation/details/encryption/e2eestatus/E2eeStatusUiAdapterImpl$createUiData$1", "invokeSuspend", 89, "E2eeStatusUiAdapterImpl.kt")).q("Conversation is not or has ever been encrypted");
                return null;
            }
            Conversation conversation = cvxvVar.b;
            this.b = r22;
            this.c = obj3;
            this.d = null;
            this.a = 1;
            if (r8 != 0) {
                Optional optionalO = r8.o();
                final fdap fdapVar = new fdap() { // from class: cvxr
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdap
                    public final Object invoke(Object obj4) {
                        return ((alqm) obj4).e();
                    }
                };
                if (!optionalO.flatMap(new Function() { // from class: cvxs
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    /* renamed from: andThen */
                    public final /* synthetic */ Function mo536andThen(Function function) {
                        return Function$CC.$default$andThen(this, function);
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    public final Object apply(Object obj4) {
                        return fdapVar.invoke(obj4);
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    public final /* synthetic */ Function compose(Function function) {
                        return Function$CC.$default$compose(this, function);
                    }
                }).isPresent()) {
                    ekrw ekrwVarJ2 = cvxv.a.j();
                    ekrwVarJ2.X(eksq.a, "BugleCdp");
                    ((ekrd) ekrwVarJ2.h("com/google/android/apps/messaging/ui/conversation/details/encryption/e2eestatus/E2eeStatusUiAdapterImpl", "fetchE2ee", 197, "E2eeStatusUiAdapterImpl.kt")).q("RCS identifier is missing for conversation");
                    bwurVar = null;
                } else if (r22.t()) {
                    E2eeInfo e2eeInfo = new E2eeInfo(fcva.g(bwus.c, bwus.b));
                    LinkedHashMap linkedHashMap = new LinkedHashMap(fddu.f(fcwa.a(fcva.p((Iterable) r9, 10)), 16));
                    for (Object obj4 : r9) {
                        linkedHashMap.put(obj4, e2eeInfo);
                    }
                    bwurVar = new bwur(e2eeInfo, linkedHashMap, r8);
                } else {
                    String strB = r22.d().b();
                    strB.getClass();
                    objC = fdin.b(cvxvVar.c, eicg.a(fcyi.a), fdjz.a, new cvxu(null, cvxvVar, new DetailsPageE2eeInfoRequest(strB, conversation, elyd.DETAILS_PAGE_OPEN))).c(this);
                    if (objC != fcylVar) {
                        return fcylVar;
                    }
                    r1 = obj3;
                    ajtsVar = r22;
                }
                objC = bwurVar;
                if (objC != fcylVar) {
                }
            }
        }
        bwur bwurVar2 = (bwur) objC;
        if (bwurVar2 == null) {
            return this.f.b();
        }
        ajts ajtsVar3 = ajtsVar;
        int i2 = ajtsVar3.c() == ajlj.GROUP ? 1 : i;
        if (i2 != 0) {
            bwus[] bwusVarArr = new bwus[2];
            bwusVarArr[i] = bwus.c;
            bwusVarArr[1] = bwus.b;
            listB = fcva.g(bwusVarArr);
        } else {
            listB = fcva.b(bwus.b);
        }
        fcww fcwwVar = new fcww((byte[]) null);
        Map map = bwurVar2.b;
        for (Map.Entry entry : map.entrySet()) {
            if (!((E2eeInfo) entry.getValue()).a.containsAll(listB)) {
                String strW = ((ResolvedRecipient) entry.getKey()).w();
                if (TextUtils.isEmpty(strW)) {
                    int i3 = i;
                    String strA = aqbw.a() ? cssf.a(((ResolvedRecipient) entry.getKey()).x(true)) : cssf.c(((ResolvedRecipient) entry.getKey()).x(true));
                    strA.getClass();
                    fcwwVar.add(strA);
                    i = i3;
                } else {
                    String strC = cssf.c(strW);
                    strC.getClass();
                    fcwwVar.add(i, strC);
                }
            }
        }
        ekgb ekgbVarA = ekfv.a(fcva.a(fcwwVar));
        boolean zContainsAll = bwurVar2.a.a.containsAll(listB);
        boolean z = r1.e().h;
        boolean zContains = r1.i().contains(ajna.RICH);
        if (i2 != 0) {
            Context context = (Context) ((cvxy) this.f.g.b()).a.b();
            context.getClass();
            cvxzVar = new cvxx(context, z, zContainsAll, ekgbVarA);
        } else {
            cvya cvyaVar = (cvya) this.f.h.b();
            elwp elwpVarI = ajtsVar3.I();
            aoer aoerVar = bwurVar2.c;
            fcsu fcsuVar = cvyaVar.a;
            ekgp ekgpVarE = ekfv.e(map);
            Context context2 = (Context) fcsuVar.b();
            context2.getClass();
            fcsu fcsuVar2 = cvyaVar.b;
            cvxzVar = new cvxz(context2, zContains, z, elwpVarI, ekgpVarE, aoerVar, zContainsAll, ekgbVarA);
        }
        cvxw cvxwVarA = cvxzVar.a();
        return cvxwVarA.a != null ? cvxwVarA : this.f.b();
    }
}
